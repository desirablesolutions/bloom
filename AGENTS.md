# AGENTS.md — Bloom repository charter

For future agents (and humans) working in this repo.

## Non-negotiables

- **LOSS-MVC, data-first.** Screens/routes/flows are EDN descriptors in
  `resources/program/`; `bloom.runtime` interprets them against registries.
  Adding a screen or action = a DSL form + a handler, not a monolith edit.
- **No runtime `eval`.** EDN is data, never code. No `read-string` on
  untrusted input; parse via `bloom.security.edn-safe` (edamame).
- **No server, auth, sync, analytics, or telemetry** in the bootstrap.
  Local-first, offline-capable.
- **Domain namespaces never import Flutter.** Side effects live at the
  edge (`runtime/fx`, `data/` platform adapters, `lib/` Dart ports).
- **re-dash registrations inside `register!`, called from `main`.**
  Root-level registrations can be tree-shaken away by Dart.
- **No multimethod-heavy design** (ClojureDart multimethods are partial):
  protocols and plain functions. No arbitrary JVM/CLJS library imports —
  Dart packages and small ports only.
- **FSRS schedules; we don't.** Wrap `package:fsrs` in `bloom.lib.fsrs`;
  never hand-roll spaced repetition.
- **Manifest first, frames on demand.** Never eager-load every frame to
  render Home.
- **Quiz and match are views over the same item pool**, not a second
  content model.
- **`.love` specs move with code.** If a module changes, its
  `specs/bloom.<module>.love` changes in the same commit.
- **Known-good packages only:** fsrs, archive, path_provider,
  shared_preferences, crypto, google_fonts, flutter_animate, confetti.
  A new package must remove ≥100 lines or be justified in the PR.
- **No dark patterns:** no streak guilt, no loss-framed copy.

## P0 cut line

If behind: cut match polish, editor polish, P1 lazy zstd. Never cut FSRS,
pack loading, or docs. Commit per tactic: `T5: study loop with FSRS`.
