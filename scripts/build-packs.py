#!/usr/bin/env python3
"""Regenerate resources/packs/*.bloompack (zip of EDN) from the EDN sources,
refreshing frame sha256s in each manifest. Manifest first, frames on demand."""
import hashlib, os, re, zipfile
ROOT = os.path.join(os.path.dirname(__file__), "..", "resources", "packs")
for deck in sorted(os.listdir(ROOT)):
    src = os.path.join(ROOT, deck)
    if not os.path.isdir(src): continue
    files = {}
    for base, _, names in os.walk(src):
        for n in names:
            rel = os.path.relpath(os.path.join(base, n), src)
            files[rel] = open(os.path.join(base, n), encoding="utf-8").read()
    manifest = files["manifest.edn"]
    for rel, content in files.items():
        if rel.startswith("frames/"):
            sha = hashlib.sha256(content.encode()).hexdigest()
            manifest = re.sub(r'(:path "%s" :sha256 ")[0-9a-f]+(")' % re.escape(rel),
                              r"\g<1>" + sha + r"\g<2>", manifest)
    files["manifest.edn"] = manifest
    open(os.path.join(src, "manifest.edn"), "w").write(manifest)
    out = os.path.join(ROOT, deck + ".bloompack")
    with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as z:
        for rel, content in sorted(files.items()): z.writestr(rel, content)
    print("built", out)
