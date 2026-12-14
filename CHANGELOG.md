# Changelog

Changes to the PVM language and its tools, newest first. Each entry names the forms a program can now write; the
[language reference](docs/reference/language/README.md) gives each one exactly.

## Unreleased

- **Documentation** rearranged by purpose: [Learn PVM](docs/learn/README.md), [how-to pages](docs/how-to/README.md),
  the [language reference](docs/reference/language/README.md) split into pages by section, the
  [error codes](docs/reference/error-codes.md), [explanation](docs/explanation/README.md) and
  [internals](docs/internals/README.md). `DocumentationTest` runs every tutorial and how-to program and checks its
  shown output, parses every reference example and runs the 21 that show their output, and checks links, section references and error codes.
- A measure conversion (§19.11) or a pairs sentence (§19.15) may go on with `ततः`; before, each had to stand alone.
- `cli --explain CODE` prints an error code's meaning and section; error messages name it.

## 2026-12-14

- Sets with ऋते and अन्य (§19.13); `न` may deny a `यद्` clause.
- Prohibitions with मा and लुङ्, checked after each sentence and in procedures; `PROHIBITED` (§19.14).
- Every pair of members with `वि + अति` (§19.15); the comparative of two with `तरप्` and `ईयसुन्` (§19.12).
- `cli --trace`, `cli --lsp`, and the standard library files `गणित` and `सूची` (§13).
- Imports (`… + ङसिँ … आङ् + णीञ्`), measure conversion and the Amarakośa's time measures (§19.11).
- Compounds of procedures: tatpuruṣa chains, dvandva, bahuvrīhi names (§19.10); deferred procedure calls (§19.3);
  addressing several parts (§19.9); search over several collections (§19.7); a failed trial restores the state in
  the compiler too (§19.5).

## 2026-12-12 to 2026-12-13

- Blocks, self-tests with `भवेत्` and `cli --test`, value phrases, natural updates, ranges as lists, questions,
  fractions, divisibility, paired placing and kośa questions; in-memory sessions.

## Earlier

See `git log` for the history before 2026-12-12: documents, substring search, compiled input, liṭ and āśīrliṅ,
aorists, negative numbers, kośas, sorting by key, procedure callbacks and the algorithm examples.
