# java-ts-mixed-test

Test repository for **TP-6721**: Mixed Java + TypeScript repo where Java is the **secondary** language.

## Purpose

Reproduces the bug where `coverage_delta` completes with 0 result rows because `jacoco` was never planned when Java is not the primary language.

## Structure

| Path | Language | Role |
|---|---|---|
| `package.json` (root) | TypeScript | **Primary** language |
| `src/` | TypeScript | TS source + tests |
| `java/` | Java | **Secondary** language |
| `java/pom.xml` | Java/Maven | With JaCoCo plugin |
| `java/src/main/` | Java | Java source |
| `java/src/test/` | Java | Java tests |

## Expected (after fix PR #1280)

- `jacoco` is planned even though Java is secondary
- `coverage_delta` has at least 1 result row
- `def_use` is not skipped with `STUB_NO_JACOCO_FOUND`

<!-- dummy commit 2026-12-15 to re-run the scan -->
