# Bloom specs (L.O.V.E.)

One `.love` metaprogrammatic spec per topological module, **outside** the
code tree. They describe the code; they do not compile it.

- `:props` — declarative intent and defaults
- `:schema` — formal verification shape
- `:data` — provenance: where the module's data comes from
- `@Namespace[...]` / `[#module ...]` mirror `src/bloom/` topology
- `@::rules:always` / `@::rules:never` are the module's contract

**Rule:** if a code module changes, its matching `.love` file changes in the
same commit. Spec coverage includes views, components, and jobs.
