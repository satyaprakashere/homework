# Odin Systems Programming Laboratory (`homework/odin`)

A systems programming laboratory investigating high-performance algorithms, custom allocators, asynchronous event loops, timescale cognitive hierarchies, and tail-call optimization in the **Odin** programming language.

---

## 🔬 Directory Overview & Key Prototyping Modules

| File / Subdirectory | Scope & Computational Focus | Key Technologies |
| :--- | :--- | :--- |
| **`async.odin`** | Non-blocking asynchronous event loop & `#must_tail` frame loops | `core:nbio`, `base:runtime`, `#must_tail` |
| **`async.thor`** | Thor functional dialect translation of asynchronous event loops | Functional syntax, `#must_tail`, `core:nbio` |
| **`robotics.odin`** | Multi-timescale cognitive control engine (Sensation $\to$ Mind $\to$ Intellect $\to$ Memory $\to$ Consciousness) | `core:thread`, `core:time`, multi-rate loops |
| **`schemes-g.odin`** | Micro-evaluator and data structures for dynamic symbolic schemes | Custom allocators, recursive schemas |
| **`1brc.odin`** | 1 Billion Row Challenge parser benchmark | Memory-mapped I/O, custom hash tables, SIMD |
| **`gpu/`** | Native GPU shaders and graphics pipeline prototypes | Metal / Vulkan / WebGPU bindings |
| **`datastructure/`** | Persistent collections, trees, and custom queues | Cache-conscious data structures |
| **`nbio.odin`** | Low-level non-blocking I/O multiplexer benchmarks | `core:nbio`, async I/O drivers |

---

## ⚡ Cognitive Architecture Mapping (सांख्य एवं वेदान्त)

In alignment with the monorepo's universal body-mind cognitive directive:
- **`robotics.odin`** implements a 5-tier timescale hierarchy modeled directly upon **सांख्य** and **वेदान्त**:
  - **Level 0: Physical Sensation (1ms)** $\to$ **ज्ञानेन्द्रिय** (Raw sensory stream & jitter noise)
  - **Level 1: Lower Mind Reflex (10ms)** $\to$ **मनस्** (Filtered vector synthesis & motor actuation)
  - **Level 2: Intellect Decision (100ms)** $\to$ **बुद्धि** (Deterministic decision logic & path choice)
  - **Level 3: Memory Persistence (1s)** $\to$ **चित्त** (State snapshot serialization & log records)
  - **Level 4: Root Consciousness (10s)** $\to$ **तुरीय / पुरुष** (Global bias harmonization & synchronization)

---

## 🛠️ Verification & Building

Run or verify individual scripts directly with the Odin toolchain:

```bash
# Verify async event loop
odin check async.odin -file

# Verify robotics multi-timescale hierarchy
odin check robotics.odin -file

# Run schemes evaluator
odin run schemes-g.odin -file
```
