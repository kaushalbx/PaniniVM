# PVM documentation

PVM is a programming language written in segmented Sanskrit: the case endings and verbal affixes of a sentence are
the program, read by the rules of Pāṇini's grammar. Start where your question is.

| I want to… | Go to |
|---|---|
| learn the language from the start | [Learn PVM](learn/README.md): six short chapters, from a first program to a project |
| do one particular task | [How-to pages](how-to/README.md): sorting, sets, measures, failures, rules, pairs, testing, tracing, editors |
| look up a form exactly | [Language reference](reference/language/README.md), sections §1–§19 |
| understand an error | [Error codes](reference/error-codes.md), or `cli --explain CODE` |
| use the command line | [CLI reference](../cli/README.md) |
| see what ships with PVM | [Standard library](reference/standard-library.md) |
| see how a verb form is built | [Verb tables](reference/verb-tables.md): paradigms with accents and their sūtras |
| know why it works this way | [Explanation](explanation/README.md): design, naturalness, architecture |
| work on PVM itself | [Internals](internals/README.md): plans, roadmaps, audits |

Every program in *Learn PVM* and the how-to pages runs as shown, and every example in the reference parses:
`DocumentationTest` checks them, with the links, section references and error codes, on every build.

## Conventions

- Programs are written **segmented**, stem and affixes joined by `+` (`द्वि + औट्`). The readable Sanskrit is given
  beside them in parentheses (`द्वौ`).
- **§7.6.1** is a section of the language reference; the number is the same everywhere it is cited.
- Each form names the sūtra that gives it its meaning (`2.3.29`), so its reading can be checked.
- A `text` block right after a program shows what it prints. Every such block is checked by `DocumentationTest`, so
  the output shown is the output you get.
- A `pvm setup` block at the top of a reference page declares the names its examples use without declaring them
  (an unnamed list, `सूची`, comes last, since `सूची` names the most recent one). The examples are run after it.
