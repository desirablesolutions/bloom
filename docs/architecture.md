# Bloom architecture

Bloom is a Quizlet-style, mobile-first learning app whose real thesis is
**FrameNet + Bloom's taxonomy as an ontology**, interpreted through a small
EDN DSL and a local-first runtime. No server, no auth, no sync, no
analytics, no telemetry in the bootstrap. EDN is data, never code.

## LOSS-MVC

| Letter | Meaning | Code home |
|---|---|---|
| L | Language: the Bloom EDN DSL is the source of truth | `resources/program/`, `resources/packs/` |
| O | Ontology: frames, frame elements, Bloom levels, learner state | `schema/`, `data/`, `types/` |
| S | Spec-first: `.love` + EDN schemas describe every module | `specs/`, `schema/` |
| S | Service-oriented: pure domain services, effects at the boundary | `services/`, `controllers/` |
| M | Model: deck graph + learner knowledge state | `data/`, `schema/` |
| V | View: screens, pages, layouts, components, UI kit | `screens/`, `pages/`, `layouts/`, `components/`, `ui/` |
| C | Controller: events, actions, orchestration | `events/`, `actions/`, `controllers/` |

A screen, route, flow, quiz, or study program is an EDN map.
`bloom.runtime.interpreter` resolves it against `bloom.runtime.registry`.
Adding a screen or action means adding a DSL form and a handler — not
editing a monolith. Domain namespaces never import Flutter; side effects
live at the edge (`runtime/fx`, `data/` adapters). Every re-dash
registration happens inside `register!`, called from `main`, because Dart
tree shaking can drop root-level registrations. No multimethod-heavy
design: protocols and plain functions. ClojureDart has no production REPL
yet; lean on Flutter hot reload.

## Topology

```mermaid
flowchart TB
  subgraph Code["src/bloom"]
    Routes --> Screens
    Screens --> Pages
    Pages --> Layouts
    Pages --> Components
    Layouts --> UI
    Components --> UI
    Pages --> Hooks
    Hooks --> Events
    Events --> Controllers
    Controllers --> Services
    Services --> Data
    Data --> Schema
    Schema --> Types
    Services --> Lib
    Data --> Security
    Utils --> Lib
  end
  Specs["specs/*.love"] -. validates .-> Code
  Program["resources/program/*.edn"] -. interpreted by .-> Controllers
  Pack["packs/*.bloompack"] -. read by .-> Data
```

## Runtime sequence

```mermaid
sequenceDiagram
  participant UI as Screen/Component
  participant RD as re-dash
  participant C as Controller
  participant S as Service
  participant D as Data/Pack
  participant FS as FSRS
  participant DB as Local Store
  UI->>RD: dispatch [:event/study-grade item-id grade]
  RD->>C: event + coeffects
  C->>S: grade-item!
  S->>FS: reviewCard(card, rating)
  FS-->>S: updated card + review log
  S->>DB: persist learner state
  S-->>C: {:db :effects}
  C-->>RD: new app-db
  RD-->>UI: subscription re-render
```

## Study session state machine

```mermaid
stateDiagram-v2
  [*] --> Idle
  Idle --> Loading: start
  Loading --> Prompt: queue ready
  Prompt --> Revealed: reveal
  Revealed --> Grading: grade
  Grading --> Prompt: next item
  Grading --> Complete: queue empty
  Complete --> Idle: exit
```

## Build pipeline

```mermaid
flowchart LR
  EDN[program/pack EDN] --> CLJD[clj -M:cljd compile]
  CLJD --> DART[generated Dart]
  DART --> PUB[flutter pub get]
  PUB --> WEB[flutter build web]
  PUB --> LINUX[flutter build linux]
  PUB --> IOS[flutter build ios]
```

## Data flow

program EDN → interpreter (validate, route table) → screen descriptor →
component registry → widget → re-dash event → controller → service
(FSRS / queue / quiz / match) → data (pack reader, learner store) →
effect descriptions → `runtime/fx` performs them → new app-db →
subscription re-render.

Packs: manifest first, frame files on demand. The `archive` library reads
the archive directory without decoding entry data; entries decompress
only when read. Learner state persists as an EDN string in
`shared_preferences` for P0.
