# Rekursion Language Family Examples

This directory contains standalone reference examples demonstrating the **Rekursion** core language and its polyglot dialect family: **Aloha**, **Frigga**, **Loki**, **Prakrit**, **QPure**, **RCSS**, **RHTML**, **Thor**, and **Vasuki**.

---

## Language Family Subdirectories

| Dialect | Directory | Extension | Description & Examples | Run Command |
| :--- | :--- | :--- | :--- | :--- |
| **Aloha** | [`aloha/`](./aloha/) | `.al` | Rust-inspired systems dialect without lifetime friction ([`aloha_fundamentals.al`](./aloha/aloha_fundamentals.al), [`aloha_pattern_matching.al`](./aloha/aloha_pattern_matching.al)). | `rek ./aloha/aloha_fundamentals.al` |
| **Frigga** | [`frigga/`](./frigga/) | `.frigga` | Ruby/Elixir-inspired functional dialect with `define ... end`, `let ... in ... end`, and `\|>` ([`frigga_fundamentals.frigga`](./frigga/frigga_fundamentals.frigga), [`frigga_pipelines.frigga`](./frigga/frigga_pipelines.frigga)). | `rek ./frigga/frigga_fundamentals.frigga` |
| **Loki** | [`loki/`](./loki/) | `.loki` | Functional JS-like frontend dialect with `recur`, `unless`, `match`, and `mu` ([`loki_fundamentals.loki`](./loki/loki_fundamentals.loki), [`loki_tail_recursion_and_guards.loki`](./loki/loki_tail_recursion_and_guards.loki), [`loki_data_structures_and_records.loki`](./loki/loki_data_structures_and_records.loki), [`loki_godel_minimization.loki`](./loki/loki_godel_minimization.loki)). | `rek ./loki/loki_fundamentals.loki` |
| **Prakrit** | [`prakriti/`](./prakriti/) | `.prakrit` | Native Devanagari Sanskrit/Pāṇinian sūtra & śloka computation ([`prakrit_ganita.prakrit`](./prakriti/prakrit_ganita.prakrit), [`prakrit_sutra_recursion.prakrit`](./prakriti/prakrit_sutra_recursion.prakrit)). | `rek ./prakriti/prakrit_ganita.prakrit` |
| **QPure** | [`qpure/`](./qpure/) | `.qp` | Linear quantum-pure functional dialect with `Qubit`, `H`, `X`, `cnot`, and `measure` ([`qpure_bell_entanglement.qp`](./qpure/qpure_bell_entanglement.qp), [`qpure_superposition_qrng.qp`](./qpure/qpure_superposition_qrng.qp)). | `rek qpure run ./qpure/qpure_bell_entanglement.qp` |
| **RCSS** | [`rcss/`](./rcss/) | `.rcss` | MicroWeb design system stylesheets with `:root` tokens, `px`/`py`, and `&` nesting ([`rcss_design_tokens.rcss`](./rcss/rcss_design_tokens.rcss), [`rcss_spatial_cards.rcss`](./rcss/rcss_spatial_cards.rcss)). | Parsed by `lang/rcss` |
| **RHTML** | [`rhtml/`](./rhtml/) | `.rhtml` | Server-rendered reactive templates and MicroWeb spatial layouts (`<row>`, `<col>`, `<spacer>`) ([`rhtml_server_template.rhtml`](./rhtml/rhtml_server_template.rhtml), [`rhtml_spatial_layout.rhtml`](./rhtml/rhtml_spatial_layout.rhtml)). | `rek ./rhtml/rhtml_server_template.rhtml` |
| **Thor** | [`thor/`](./thor/) | `.thor` | Odin/Go-inspired data-oriented systems dialect with `record`, `where`, `recur`, and `\|>` ([`thor_fundamentals.thor`](./thor/thor_fundamentals.thor), [`thor_data_oriented.thor`](./thor/thor_data_oriented.thor)). | `rek ./thor/thor_fundamentals.thor` |
| **Vasuki** | [`vasuki/`](./vasuki/) | `.vsk` | Layout-driven dependent GADT & HoTT dialect with `Vect`, `lazy`, `recur`, and `mu` ([`vasuki_fundamentals.vsk`](./vasuki/vasuki_fundamentals.vsk), [`vasuki_dependent_and_effects.vsk`](./vasuki/vasuki_dependent_and_effects.vsk)). | `rek ./vasuki/vasuki_fundamentals.vsk` |

---

## Core & Root-Level Examples

| File | Language / Format | Description | Run Command |
| :--- | :--- | :--- | :--- |
| [`rekursion_basics.rek`](./rekursion_basics.rek) | Rekursion Core | Pure functions, Gödel bounded recursion (`recur`), named math primitives (`add`, `mul`), immutable `let`. | `rek ./rekursion_basics.rek` |
| [`rekursion_data_oriented_arrays.rek`](./rekursion_data_oriented_arrays.rek) | Rekursion Core | Data-Oriented Programming (DOP) with contiguous arrays (`array_make`, `array_get`, `array_slice`). | `rek ./rekursion_data_oriented_arrays.rek` |
| [`rekursion_types_and_pattern_matching.rek`](./rekursion_types_and_pattern_matching.rek) | Rekursion Core | PascalCase types (`record Point`, `variant Shape`), `match` and fallback `unless` with guards (`:when`). | `rek ./rekursion_types_and_pattern_matching.rek` |
| [`rekursion_godel_mu_minimization.rek`](./rekursion_godel_mu_minimization.rek) | Rekursion Core | Kurt Gödel's $\mu$-operator (unbounded minimization), `bounded_search`, `forall_bounded`, `exists_bounded`. | `rek ./rekursion_godel_mu_minimization.rek` |
| [`rekursion_procedures_and_io.rek`](./rekursion_procedures_and_io.rek) | Rekursion Core | Side-effecting `procedure` with sequential `let`, mutation optimization (`set_var`), and formatted I/O. | `rek ./rekursion_procedures_and_io.rek` |
| [`microweb_ui_pipeline.rek`](./microweb_ui_pipeline.rek) | Rekursion Core | Data-oriented UI tree pipeline: flat SoA DOM arena, tail-recursive layout solver, and HTML5 emitter. | `rek ./microweb_ui_pipeline.rek` |
| [`server_rendered_page.rhtml`](./server_rendered_page.rhtml) | RHTML | Server-side templating combining HTML, CSS variables, and embedded `<server>` recursive VM blocks. | `rek ./server_rendered_page.rhtml` |
| [`dashboard_interactive.rhtml`](./dashboard_interactive.rhtml) | RHTML | Full single-file Web Dashboard application with dark theme CSS, responsive flex layout, and VM data logic. | `rek ./dashboard_interactive.rhtml` |
| [`microweb_spatial_component.rhtml`](./microweb_spatial_component.rhtml) | RHTML | Declarative UI for Rekursion's SoA DOM engine using `<row>`, `<col>`, `<spacer>`, and box attributes. | Parsed by `lang/rhtml` |
| [`microweb_stylesheet.rcss`](./microweb_stylesheet.rcss) | RCSS | CSS Design System for Rekursion's cascade engine with CSS variables, nesting (`&`), and `px`/`py`. | Parsed by `lang/rcss` |

---

## Architectural Highlights

1. **Rekursion Core (`.rek`)**: Pure applicative S-expression kernel enforcing Kurt Gödel's primitive bounded recursion (`recur`) and unbounded minimization (`mu`), with explicit separation between pure `function` and side-effecting `procedure`.
2. **Surface Dialects**: **Aloha**, **Frigga**, **Loki**, **Prakrit**, **QPure**, **Thor**, and **Vasuki** all lower to the shared Rekursion applicative core while preserving domain-specific ergonomics (systems DOP, linear quantum types, native Devanagari sūtras, or dependent GADTs).
3. **MicroWeb (`.rhtml`, `.rcss`)**: First-class spatial primitives (`<row>`, `<col>`, `<spacer>`, `<stack>`) and design-token stylesheets compiled into contiguous Struct-of-Arrays (SoA) DOM arenas.
