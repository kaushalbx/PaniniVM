# PaniniVM next plans

Updated: 2026-12-10.

Open PVM work, in the order it should be done. Finished features are in
[`pvm-language-guide.md`](pvm-language-guide.md), sūtra coverage in
[`rule-roadmap.md`](rule-roadmap.md) and [`sandhi-roadmap.md`](sandhi-roadmap.md),
design in [`panini-vm-architecture.md`](panini-vm-architecture.md).
Remove an item from this file when it is done.

## Rules

- **Authentic grammar only.** A new construction needs a sūtra or an attested
  usage. Disputed readings are left alone.
- **No action for one example.** A construction must be useful outside the
  program that prompted it.
- **No guessing.** Ambiguity is a located error, never the nearest word.
- **One meaning.** The interpreter, compiler and editor read the same analysis.

## At a glance

Status checked on 2026-12-10 by running small programs.

| # | Work | Status | Size | Needs first |
|---|---|---|---|---|
| 1 | Relative clauses (यद् … तद्) | Done for lists | – | – |
| 2 | Pronouns beyond the previous sentence | Done; a name without known gender still cannot be taken up | – | – |
| 3 | Word order | Done | – | – |
| 4 | Genitive procedure calls (2.3.65) | Done | – | – |
| 5 | Warnings outside the editor | Done | – | – |
| 6 | Coded errors instead of generic ones | Done | – | – |
| 7 | Checks before running | Done for types that are certain | Medium | – |
| 8 | Optional inputs, time, imports | Not started (imports: automatic loading only) | Medium | see below |
| 9 | Passive and bhāve | Done but for 6.4.62 | Small | – |
| 10 | One control-flow model | Done | – | – |
| 11 | One collection model | Partly (members and failures done) | Medium | – |

Source stays segmented (`द्वि + औट्`): unsegmented words are not planned.
Naturalness comes from how a sentence is built.

## Next

### 1. Relative clauses

Done (guide §7.6.1): `यद्` selects members of a list and `तद्` takes them up, in
both backends, in any number, with joined tests and in branches. Left: a `यद्` clause
that does not name a list.

### 2. Pronouns beyond the previous sentence

Done (guide §17.2): when the preceding sentence has no antecedent, the earlier ones
are considered together. One agreeing name is taken up; several are an error.

### 3. Word order

- Done: a declared domain is recognised wherever it stands in a call.
- Done already: a history ordinal qualifies the फल it agrees with, wherever it stands.
- Done: one agreement rule (case, number, gender) decides which noun a qualifier goes with.

### 4. Genitive procedure calls

Done (guide §11.3).

### 5. Warnings outside the editor

Done (guide §14).

### 6. Coded errors

Done: wrong declarations (procedure headers, parameters, schemas, domains) fail with
a code and a Sanskrit message, and never throw at the host. Most of the remaining
`require` sites check the engine itself and stay.

- Done: the common run-time errors have Sanskrit messages with the English in brackets.
  So do syntax errors, which now fail with a code and never throw at the host.
  Host errors (missing files, documents and input) are coded too (guide §8, §16).
- Done: a name read before it is set is a warning. Other unknown words stand for
  themselves by design (1.1.68), so they are not errors.

## Then

### 7. Checks before running

- Done: a procedure that declares a result but may not produce one.
- Done: a condition that repeats an earlier one in its chain.
- Done: a branch or pipeline stage whose result cannot fit what follows, and a returned
  literal of the wrong type. Where the type is not certain nothing is said.

### 8. More functions

- **Time.** Left out for now, by decision.
- **Optional inputs.** How a declaration states a default is not chosen.
- **Imports.** Files in the entry's folder load automatically. How a file names
  another, and reports a cycle, is not chosen.

## Later

### 9. Passive and bhāve

- Done: finite passive sentences, passive procedure calls and the bhāve stops, with
  their forms derived by 3.1.67 (guide §6.3).
- Done: विधिलिङ्, which commands as लोट् does (3.3.161), active or passive.
- Done: the ārdhadhātuka lakāras and लुङ् (3.1.66, 6.4.104); which vikaraṇas a sanādi stem takes.
- Left: the चिण्वद्भाव of 6.4.62 (causative लुङ्, optional कारिष्यते) and the passive benedictive.

### 10. One control-flow model

Done: every executor reads how a piece ended from one type (`Completion`), and a host that answers
a permission request where it stands lets the procedures and loops around it go on. A request
returned to the host instead still resumes only its own sentence.

### 11. One collection model

Done: one reading of what may be visited (guide §7.2) and of what can fail (§7.15). Left: one typed
form for grouping, sorting and partition. Retire an older form (guide §16.1) once no example uses it.

### Editor

Done: completing a procedure's inputs and record fields; a quick fix for `SANADI_VIKARANA`. Left: quick
fixes for the other error codes.

## Direction (2026-12-11)

Programs read like assembly: 317 of about 830 example commands only stored a value (2026-12-11).

Done: values inside a sentence (guide §7.16), blocks (§9.1.1), pairing in order and taking apart (§7.16), self-tests (§9.5),
defaults and procedures as inputs (§11.2.2), and start-up (`heap_sort` from 16 to about 4 seconds: a program now loads only
the files of its folder that it may call).


## Needs a decision

| Feature | Undecided |
|---|---|
| Taking a record apart | How several fields are named at once |
| Procedures as values | How one is passed without being called |
| `Program*Construction` readings | Which are sound Sanskrit; see [naturalness review](PVM_NATURALNESS.md) |

## Before an item counts as done

1. Positive and negative tests, with the error's place checked.
2. Interpreter and compiler give the same result.
3. Examples that use it render as readable Sanskrit.
4. The language guide shows the form to write.
5. Targeted tests pass while working; the full suite passes before a commit.
