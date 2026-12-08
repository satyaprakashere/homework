# संवाद (Samvāda) — Slint TypeScript Chat App Architecture Plan

## Overview
**संवाद** is a local-first, zero-telemetry desktop chat application built with the **Slint** declarative UI framework (`slint-ui`) and **TypeScript** running on **Bun**.

## Cognitive Architecture (सांख्य एवं वेदान्त Model)
The codebase is organized into explicit, single-purpose modules:

1. **अहङ्कार / तुरीय (`src/main.ts`)**:
   - Application lifecycle, Slint native window initialization (`slint.loadFile`), and event loop supervision (`slint.runEventLoop`).
2. **चित्त (`src/memory_store.ts`)**:
   - Associative memory substrate managing `slint.ArrayModel` instances for conversation channels and message histories per channel.
3. **बुद्धि (`src/reason_engine.ts`)**:
   - Deterministic validation and contextual reply generation (non-empty message checks, length bounds, and channel-aware responses).
4. **मनस् (`src/event_router.ts`)**:
   - Sensory-motor event router binding Slint UI callbacks (`send_message`, `select_channel`, `clear_channel`) to state updates and reactive model mutations.
5. **बाह्यकरण (`ui/chat_window.slint`)**:
   - Declarative Slint UI with a sidebar channel list, header bar, scrollable message history with distinct incoming/outgoing bubbles, and a message composer supporting both button click and `Enter` key submission.

## Verification Plan
- `bun run typecheck` (`tsc --noEmit`) for strict TypeScript verification.
- `bun test` for unit testing `ReasonEngine`, `MemoryStore`, and `slint.loadFile` UI compilation.
