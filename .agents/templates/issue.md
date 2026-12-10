---
name: Issue Template
about: Bounded, verifiable issue for agent implementation in K5KEditor
title: '[Agent] <imperative verb + precise result>'
labels: agent-work
assignees: ''
---

Issue — Controlled English Template (K5KEditor)

## 1. Objective

Write one imperative sentence. State the functional or technical result. Use the user or system point of view.

> Example: `Allow SysexManager to start in offline mode with NullReceiver when no external MIDI device is detected.`

## 2. Context

### 2.1 Functional Context

State why this change is required. State the user scenario it serves (for example: offline `.KA1` patch editing, real-time SysEx transmission to Kawai K5000S, or UI editing). State the business rule it must respect.

### 2.2 Technical Context — Verified References

List current behavior and preserved conventions. Each line names a module path and a symbol.

```text
- `<Module/src/.../File.java>:<symbol>` — <current observable behavior>
- `<Module/src/.../File.java>:<symbol>` — <preserved convention, GoF pattern, or invariant>
```

- Reference: `<ADR, analysis, or linked issue>` — or `None`

## 3. Scope

### 3.1 Authorized Files

```text
- `<exact path, e.g. XCSound/src/xc/sound/midi/sysexmanager/SysexManager.java>` — <expected change and justification>
```

### 3.2 Read-Only Files

- `<exact path, e.g. K5KEditor/src/k5keditor/io/Ka1SyxLoader.java>` — <element to verify, no change allowed>

### 3.3 Explicit Exclusions

- <Excluded related evolution (e.g. Combi mode implementation, Swing Look & Feel overhaul)>
- <Excluded refactoring, renaming, or cleanup (e.g. moving `*/src` to `src/main/java`)>
- <Excluded `pom.xml` dependency change, public API change, or CI change>

## 4. Decisions

State imposed design choices. Number each decision `D1`, `D2`. State each non-regression rule `R1`, `R2`.

- **D1** — `<choice>`
- **D2** — `<pattern, naming convention, or structure to reproduce (e.g. Composite, Visitor, Decorator, Null Object, final parameters)>`
- **D3** — `<binary format invariant (.KA1 / .syx / .k5k), SysEx byte contract, or compatibility requirement>`
- **D4** — `<preferred behavior for non-nominal case (e.g. missing MIDI interface, missing k5keditor.properties, invalid file)>`

### Non-Regression Rules

- **R1** — `<what must not regress (e.g. loading 974-byte init.KA1 via Ka1SyxLoader)>`
- **R2** — `<what must stay preserved (e.g. existing SysEx message layout in K5KSysexMessage)>`

> Do not propose alternatives. Apply these decisions as written.

## 5. Public Contract

State what the change offers. Do not describe internal algorithms.

### 5.1 Exposed Elements

| Element | Nature | Observable Effect |
| --- | --- | --- |
| `<Class, Interface, Enum, or Method>` | `<class \| interface \| enum \| method>` | `<what the caller obtains>` |

### 5.2 Preconditions, Postconditions, Errors

Always state the three.

- **Preconditions**: `<what the caller guarantees>`
- **Postconditions**: `<what the caller obtains after the call>`
- **Errors**: `<checked/unchecked exceptions or failure behavior, and under which condition>`

## 6. Expected Scenarios

Write scenarios before writing tests. Use Gherkin syntax.

```gherkin
# Language: en
Feature: <What the component enables>
  As a <actor (e.g. K5000S user, offline patch editor)>
  I want <capability>
  So that <benefit>

  Scenario: <observable intention>
    Given <observable initial state>
     When <one observable action>
     Then <observable result>
```

Rules:

- One `When`. If you write `and`, split into two scenarios.
- One `Then`. No internal state names.
- A `Then` without `Given` is incomplete.

## 7. Implementation Instructions

Write each instruction as one numbered step. Use imperative verbs only.

1. In `<Module/src/.../File.java>`, modify `<class | method | field>` to `<precise logical change>`.
2. In `<Module/src/.../File.java>`, add or adapt `<symbol>` so that `<expected behavior>`.
3. In `<Module/src/.../File.java>`, preserve `<contract, binary layout, GPLv2 header, or existing behavior>`.
4. In `<test path>`, add or adapt JUnit tests covering `<named scenarios>` without requiring physical MIDI hardware.
5. Execute only the validation commands listed in the validation plan.
6. Document in the pull request any required deviation from this issue.

## 8. Acceptance Criteria

Check each observable result. Do not check internal structure.

- [ ] `<Observable result of the nominal scenario>`
- [ ] `<Observable result of a second business scenario>`
- [ ] `<Expected behavior for error, missing MIDI device, missing file, or invalid input>`
- [ ] `<Limit case or non-regression explicitly defined>`
- [ ] `<Binary format (.KA1/.syx/.k5k), SysEx contract, or compatibility preserved>`
- [ ] `No file outside "Authorized Files" is modified.`

## 9. Tests to Add or Adapt

- [ ] `<test class>:<test method>` — `<nominal scenario and expected assertion>`
- [ ] `<test class>:<test method>` — `<limit case, error, or regression and expected assertion>`
- [ ] `<Swing UI or hardware MIDI test required>` — or `Not required: <justification>`
- [ ] `<Test fixture (e.g. sample .KA1/.syx file or NullReceiver mock)>` — or `None`

## 10. Validation Plan

List only commands verified in the repository. State the expected result for each.

- [ ] `mvn clean compile` — `BUILD SUCCESS with 0 compilation errors`
- [ ] `mvn clean package` — `BUILD SUCCESS and target/k5keditor-0.77.2.jar generated`
- [ ] `<Additional test command, e.g. mvn test>` — `<expected result or Not configured in repository>`
- [ ] `<Static analysis, lint, or format applicable>` — or `Not configured in repository`

> Do not invent commands. If a command is not verified, state it explicitly rather than assume it.

## 11. Human Validation — Final

### 11.1 Preconditions

- Environment: `<OS version / JDK version / Maven version / MIDI interface or offline mode>`
- Test data: `<k5keditor.properties, data/init.KA1, or specific .KA1/.syx patch>`
- Expected proof: `<screenshot, console log, generated .KA1/.k5k file, or none>`

### 11.2 Acceptance Scenarios

- [ ] **Nominal** — `<precise user action>` → `<expected result>`
- [ ] **Limit 1** — `<condition and action (e.g. no MIDI hardware connected)>` → `<expected result>`
- [ ] **Limit 2** — `<condition and action>` → `<expected result>`
- [ ] **Non-Regression** — `<existing feature to verify>` → `<expected result>`

### 11.3 Delivery Decision

- [ ] Accepted
- [ ] Accepted with documented debt: `<reference>`
- [ ] Rejected: `<anomaly or unsatisfied criterion>`

## 12. Risks and Guards

State the level for each category. State the concrete risk. State the imposed guard.

- **Data / Binary Formats (`.KA1`, `.syx`, `.k5k`, `.wav`)**
  - Level: `<none | low | medium | high>`
  - Concrete risk: `<risk or None>`
  - Imposed guard: `<byte-level round-trip test, fixture, or invariant>`
- **MIDI / SysEx Hardware Protocol**
  - Level: `<none | low | medium | high>`
  - Concrete risk: `<risk or None>`
  - Imposed guard: `<SysEx frame assertion, packet throttling check, or NullReceiver test>`
- **Concurrency / Async (`Midi Sender` thread, Swing EDT)**
  - Level: `<none | low | medium | high>`
  - Concrete risk: `<risk or None>`
  - Imposed guard: `<thread-safety rule, volatile/synchronization, or test>`
- **Contract / Compatibility (Java version, `k5keditor.properties`, `user.dir`)**
  - Level: `<none | low | medium | high>`
  - Concrete risk: `<risk or None>`
  - Imposed guard: `<default fallback, compatibility test, or version check>`
- **UI / UX (Swing & `XCWidget`)**
  - Level: `<none | low | medium | high>`
  - Concrete risk: `<risk or None>`
  - Imposed guard: `<manual scenario or headless check>`

## 13. ADR

**ADR required:** `<No | Yes — create ADR-<identifier> before implementation | Yes — respect ADR-<identifier>>`

An ADR is required if the issue modifies a module boundary (`K5KEditor`, `XCSound`, `XCWidget`, `XCMath`, `XCLogger`), a binary file format, the SysEx protocol, concurrency/threading, `pom.xml` dependencies, or a structuring business rule.

## 14. Non-Negotiable Constraints

- Modify no file outside "Authorized Files".
- Do not add, remove, or update any dependency in `pom.xml`.
- Do not move legacy source directories (`*/src`) unless explicitly authorized in this issue.
- Do not perform opportunistic refactoring.
- Do not expand the scope to fix adjacent legacy defects.
- Preserve GPLv2 headers and `final` conventions observed in reference files.
- Produce a minimal diff compatible with all acceptance criteria.

## 15. Stop Conditions

Stop implementation and ask for clarification. Do not modify additional files.

- A path, symbol, contract, or behavior described here is missing or materially different from the repository.
- An acceptance criterion requires a decision not settled in "Decisions".
- The solution requires a file outside scope, a new Maven dependency, a directory restructuring, or an unauthorized public API change.
- Existing tests or architecture constraints contradict the instruction.
- The estimated change exceeds 200 lines, touches more than 5 files, or mixes multiple modules without explicit separation.

## 16. Execution Traceability

- Model / tool: `<fill after execution>`
- Iteration count: `<fill after execution>`
- Escalation or fallback: `<No | Yes — reason>`
- Deviation from plan to patch: `<None | description and justification>`
- Intentionally created debt: `<None | issue or ADR reference>`

## 17. Estimated Size

**Size:** `<S: under 50 lines | M: 50–200 lines>`

> An issue of size `L` (over 200 lines, more than 5 files, or a cross-module refactoring) must be split before implementation.
