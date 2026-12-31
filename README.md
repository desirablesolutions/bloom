# Bloom 🌸

A Quizlet-style, mobile-first, bubbly learning app whose real product thesis
is **FrameNet + Bloom's taxonomy as an ontology** — frames and frame
elements on one axis, Remember→Create on the other — interpreted through a
small EDN DSL and a local-first runtime.

**Stack:** Flutter + ClojureDart (web, Linux desktop, iOS simulator),
re-dash state/events/effects, FSRS scheduling, `archive` compressed packs,
edamame EDN parsing. No server, no auth, no sync, no telemetry. EDN is
data, never code.

> Screenshot/GIF: see the live web preview (link in the repo description /
> Vercel deployment). The preview in `preview/` is a faithful static mirror
> of the same EDN program and seed packs, for instant phone-checking; the
> Flutter app is the product.

## Quickstart

```bash
# 0. Pin verified SHAs in deps.edn (ClojureDart + edamame cljd port), then:
clj -M:cljd init          # first time only
./scripts/bb packs        # regenerate .bloompack files from EDN sources
./scripts/bb init         # clojure -M:cljd deps
./scripts/bb compile      # ClojureDart -> Dart
flutter pub get
./scripts/bb web          # flutter build web --release
./scripts/bb linux        # flutter build linux --release
./scripts/bb ios          # flutter build ios --release --no-codesign
./scripts/bb test
```

Drop the Nunito/Baloo2 TTFs into `assets/fonts/` before building
(see `assets/fonts/README.md`).

## P0 features

- Home with bottom nav and deck cards (progress rings, due counts)
- Deck detail with frame chips, Start study / Quiz / Match
- Study session: prompt → reveal → Again/Hard/Good/Easy → FSRS next due
- Quiz: 4-choice multiple choice generated from the same item pool
- Match: pair frame elements with lexical units
- Create/edit deck: minimal form, writes local EDN
- Seed packs loaded from compressed `.bloompack` (manifest-first, lazy frames)
- Local learner state persisted per deck
- Cute rounded theme: pastel, 28px radii, pill buttons, Nunito/Baloo

Seed decks: **Spanish Basics**, **French Café**, and
**FrameNet Foundations** (the ontology teaching itself).

## Layout

Strict topology under `src/bloom/` (runtime, screens, ui, layouts, routes,
pages, hooks, actions, events, schema, data, controllers, services, lib,
utils, types, security, components, assets). One `.love` spec per module
in [`specs/`](specs/). Architecture, with Mermaid diagrams:
[`docs/architecture.md`](docs/architecture.md). Agent charter:
[`AGENTS.md`](AGENTS.md). Brand system: [`docs/brand.md`](docs/brand.md) (master mark: head-sprout — *Better Learning On Our Minds*).
