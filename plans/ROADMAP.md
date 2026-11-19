# Homework Polyglot Research Laboratory Roadmap

> **Location:** [`projects/homework/plans/ROADMAP.md`](file:///Users/prakash/Documents/Repositories/projects/homework/plans/ROADMAP.md)  
> **Repository:** [`git@codeberg.org:freezingbatman/projects.git`](file:///Users/prakash/Documents/Repositories/projects)  
> **Public Mirror:** [`git@github.com:satyaprakashere/homework.git`](https://github.com/satyaprakashere/homework)  
> **Subsystem:** [`projects/homework/`](file:///Users/prakash/Documents/Repositories/projects/homework)

---

## ⚡ 1. Now (Committed / Active Execution)

| Feature ID | Initiative | Plan Link | Status | Target |
| :--- | :--- | :--- | :--- | :--- |
| `FEAT-HW-PUBLIC-AUDIT` | **Public Mirror Audit & Sanitization**: Complete automated audit gating proprietary secrets, validating 35+ language builds, and mirroring to GitHub. | [`public_release_audit.md`](public_release_audit.md) | **Active** | Q4 2026 |
| `FEAT-HW-GOOSE-DOOM` | **Goose Pure Go Doom Engine**: Pure Go implementation of the Doom rendering engine with zero CGO dependencies. | [`README.md`](../README.md) | **Active** | Q4 2026 |
| `FEAT-HW-JYOTISHI` | **Jyotishi Astronomical Computations**: High-precision Pañcāṅga planetary ephemeris and tithi calculator in Odin and Haskell. | [`README.md`](../README.md) | **Active** | Q4 2026 |

---

## ⏳ 2. Next (Scoped & Queued)

| Feature ID | Initiative | Plan Link | Status | Target |
| :--- | :--- | :--- | :--- | :--- |
| `FEAT-HW-WEBGPU-SHADERS` | **WebGPU Compute Shader Suite**: WGSL compute kernels for matrix multiplication, cellular automata, and parallel raymarching. | [`README.md`](../README.md) | **Next** | Q1 2027 |
| `FEAT-HW-LEAN-AGDA` | **Formal Proof Library (Lean 4 & Agda)**: Mechanized formal verification of Okasaki persistent data structures and algebra. | [`README.md`](../README.md) | **Next** | Q1 2027 |
| `FEAT-HW-ELECTRIC` | **Electric Clojure Fullstack**: Hyper-reactive client/server differential dataflow prototype. | [`clojure/electric/plans/electric_fullstack_app.md`](clojure/electric/plans/electric_fullstack_app.md) | **Next** | Q1 2027 |

---

## 🏁 3. Verification & Operational Commands

- **Run Polyglot Build Suite**: `go run homework/build.go`
- **Sync to GitHub Public Mirror**: `go run scripts/mirror.go -project homework`
- **Audit Invariants**: `go run scripts/audit.go`
