# Changelog

## 0.5.0-themes — 2026-12-31

### Added
- Mobile bottom nav rebuilt: fits any phone, **5 icon actions visible**,
  touch-scroll (snap) for the rest, fade edge hint. 12 actions total.
- Card/widget spacing throughout — nothing touches; entrance stagger,
  hover lift, button shine, gradient hero (reduce-motion respected).
- **Theme system in the top header bar**: 6 color palettes, 5 fonts,
  dark/light toggle, all persisted on-device.
- **Profile dropdown** in the header + new routes: `#/profile`,
  `#/stats`, `#/settings`, `#/preferences` (session size, new-card cap,
  confetti, motion — wired into the queue), `#/themes`, `#/starred`,
  `#/achievements`, `#/help`. Sitemap updated.


## 0.4.0-quizlet — 2026-12-31

### Added
- Quizlet-style **Learn mode**: prompt with selectable answer cards,
  keyboard 1–4, "I don't know yet", known/still-learning feeding FSRS.
- **Flashcards mode**: 3D flip cards, shuffle, star, know/still-learning.
- **Multi-select quiz questions** ("select ALL that belong to the frame")
  mixed into Quiz with checkbox cards and check-answers scoring.
- **Selectable cards** on deck pages: multi-select items and study only
  the selected set.
- **Deck import** (`#/import`): Quizlet export TSV + alternating-line
  paste, Anki plain-text (#-headers skipped), Brainscape/CSV, JSON, and
  Bloom EDN — paste, file picker, or drag-and-drop, with format detection
  and card-count preview. Mirrored in `bloom.services.importer`.
- **Hash routes** for every screen/mode (deep-linkable) and a **sitemap**:
  in-app `#/sitemap` plus `sitemap.xml`.


## 0.3.0-ladder — 2026-12-31

### Added
- Bloom-ladder study queue: items on the learner's next mastery rung
  (first level under 0.6) are boosted, with Bloom-gap scoring; rung shown
  in study. Mirrored in `bloom.services.study-queue/ladder-rung`.
- Quiz difficulty calibration: same-frame distractors preferred,
  warm-up/growing/stretch labels by Bloom level.
- Paste import in the editor: `term - definition` / TSV lines become items.
- Due forecast (next 7 days) on deck pages; Continue CTA on Home.
- Cache-proofing: `no-store` headers for HTML/JSON, versioned asset URLs,
  `version.json` stale-client self-check with one-time force reload, and a
  visible version badge — phones can no longer sit on an old build.


## 0.2.0-brand — 2026-12-31

### Added
- Brand system: master head-sprout mark (#4 Better Learning On Our Minds),
  five-petal rosette companion (#11), Nimbus cloud-brain campaign mark (#3),
  prism-eye developer sub-brand (#9); all 12 candidates as SVG in
  `assets/brand/candidates/`, icon set 1024→16 + favicon + Apple touch +
  monochrome fallback, `docs/brand.md`, and a live brand board at
  `preview/brand.html` (marks at large/48px/24px).
- Preview: vector logo in header (no emoji-as-logo), favicon/manifest,
  sprout progress segments in study, rosette values on About.


## 0.1.0-bootstrap — 2026-12-31

### Added
- ClojureDart + Flutter bootstrap for web, Linux, and iOS.
- LOSS-MVC topology with strict `src/bloom/*` modules.
- EDN program interpreter and component registry.
- Compressed `.bloompack` reader with manifest-first loading.
- Three seed packs: Spanish Basics, French Café, FrameNet Foundations.
- FSRS-backed study session with Again/Hard/Good/Easy.
- Quiz and match game modes.
- Create/edit deck writing local EDN.
- Bubbly mobile-first theme system.
- `specs/*.love` metaprogrammatic module specs (19 modules).
- Mermaid architecture docs, roadmap, feature matrix.
- Static web preview in `preview/` mirroring the same program/packs,
  deployed on Vercel for phone-checking.

### Changed
- Nothing; initial bootstrap.

### Fixed
- Nothing; initial bootstrap.
