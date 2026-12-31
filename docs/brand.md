# Bloom brand system — v0.2.0

Twelve candidate directions were scored on Cute / Scalable / Distinct /
On-message / Extensible (see `preview/brand.html` for the board with every
mark at large, 48px, and 24px; sources in `assets/brand/candidates/`).

## Adopted system

| Role | Direction | Mark | Where |
|---|---|---|---|
| **Master** | #4 Better Learning On Our Minds (23/25) | head-sprout: mint squircle, coral profile, peach leaf | app icon, header, favicon |
| Companion | #11 Balance · Love · Openness · Ownership · Mastery (22/25) | five-petal rosette | onboarding, About |
| Campaign / kids | #3 Blissful Learning On Our Minds (23/25) | Nimbus the cloud-brain | launch, kids mode |
| Developer | #9 Brilliant Learning Oracle Ontology Mind | prism-eye in hexagonal lattice | README, specs/, CLI |

The sprout is the pervasive progress motif: it grows one segment per
graded card in study, and session-end is the only confetti moment.

## Assets

- `assets/brand/bloom-master-head-sprout.svg` — master icon (vector source)
- `assets/brand/bloom-mark.svg` — mark alone, no container
- `assets/brand/bloom-master-mono.svg` — monochrome fallback
- `assets/brand/bloom-wordmark-lockup.svg` — mark + wordmark + expansion
- `assets/brand/icons/icon-{1024,512,192,180,48,24,16}.png`
- `assets/brand/candidates/*.svg` — all twelve directions
- Preview: `preview/favicon.ico`, `preview/icons/`, `preview/manifest.webmanifest`

## Universal rules

1. Container: squircle, 24% corner radius. Never a hard square or circle.
2. Palette: 1 primary pastel + 1 secondary + 1 accent + ink; ≤4 colors/icon.
3. Stroke: 2–3px at 1024px, scaling to 1px at 48px, never below 1px.
4. Type in logo only for single-shape marks; otherwise wordmark sits beside.
5. One signature motion per mark; no idle animation over 400ms.
6. Sizes: 1024/512/192/48/24/16 + favicon + Apple touch + adaptive Android.
7. Contrast at 24px on `#FFF7FB` and `#3D2C3E`; monochrome fallback exists.
8. No emoji as logo. Emoji are decoration; the mark is vector.
9. Mascot optional, mark mandatory (only #3/#6 need a character).
10. Sub-brand lockup: master mark + one-line expansion, left-aligned, 1:1.
    The expansion may change; the mark may not.

Avoid as master: #5 (too technical), #7 (journey, not graph),
#12 (too competitive) — all fine as sub-brands/themes.
