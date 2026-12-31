# PaniniVM Architecture

This document describes the workspace modules, execution pipeline, major
grammatical subsystems, and implementation coverage. For an introduction to
writing and running Sanskrit programs, start with the [main README](README.md).

## Workspace modules

```text
PaniniVM Root
├── :core            Domain models, sūtras, derivation state, saṃjñā, and artha
├── :ashtadhyayi     Executable Aṣṭādhyāyī sūtra catalog
├── :dhatupatha      Ten-gaṇa Dhātupāṭha root catalog
├── :unadipatha      Declarative Uṇādipāṭha and stem analysis
├── :linganushasanam Pāṇinian gender resolution
├── :derivation      Subanta, Tiṅanta, Samāsa, Saṅkhyā, and Uṇādi derivation
├── :analysis        Sentence, Kāraka, and morphological analysis
├── :parser          ANTLR4 segmented Sanskrit parser and AST construction
├── :actions         Typed action dispatch
├── :compiler        `.pvm` to JVM bytecode compiler
├── :cli             Command-line execution and inspection
├── :aryabhatiya     Āryabhaṭīya numerical encoding and decoding
├── :bhutasamkhya    Bhūtasaṅkhyā symbolic-number decoding
├── :sankhya         Numeral generation and transformation
├── :katapayadi      Kaṭapayādi encoding and decoding
├── :ganapatha       Gaṇapāṭha nominal-list registry
├── :execution       Planning, typed runtime values, scope, and safety gates
└── :idea-plugin     IntelliJ Platform language support
```

## Language execution pipeline

```text
segmented input → vyākaraṇa AST → source rewrites → binding → operation resolution → planning → runtime
```

**Source rewrites.** Some constructions are read by rewriting their sentences into forms the language already
runs, after parsing and before binding, so both the interpreter and the compiler see the same program
(`PvmScript.parse`, in order): imports are taken out (`Imports`), measures are checked and conversions spelled out
(`Measures`), set forms with ऋते and अन्य (`SetForms`), comparatives of two (`Comparative`), compounds of procedures
and reciprocal pairs (`Composition`), prohibitions with मा (`Prohibitions`), and deferred kṛtya sentences
(`Deferral`). Each rewrite is licensed by the sūtra its file names and produces only ordinary segmented PVM.

### Non-negotiable grammatical-validity invariant

Every `.pvm` input admitted to the execution pipeline MUST be grammatical
Sanskrit under the grammatical system implemented by PaniniVM. The segmented
notation exposes derivation; it does not create a second, less grammatical
language. Parser convenience, runtime simplicity, or familiar programming
syntax is never sufficient justification for accepting an otherwise invalid
Sanskrit construction.

This invariant applies across the pipeline:

- the parser may recognize only structures for which a supported Sanskrit
  analysis exists;
- the AST must preserve the grammatical relations that license the program's
  meaning rather than attach programming meaning to punctuation or word order;
- binding and execution must derive their semantics from those relations;
- readable rendering must produce a grammatical Sanskrit utterance equivalent
  in meaning to the segmented source; and
- an unimplemented grammatical construction must be rejected as unsupported,
  not accepted through a DSL-only exception.

Language features therefore follow this order: establish the Sanskrit
expression and its derivation, encode its grammatical AST, bind its semantics,
then implement execution. Runtime semantics adapt to the licensed Sanskrit
expression, never the reverse.

The parser retains `Prakṛti + Pratyaya` structure. Analysis assigns grammatical
and semantic identities. Binding resolves Kāraka-marked participants and typed
values. Planning determines executable actions and control flow. The runtime
executes the plan while retaining semantic values, scopes, result history, and
capability approvals.

## Major grammatical subsystems

- **Aṣṭādhyāyī:** executable rules for nominal and verbal derivation,
  compounds, cases, semantic roles, and morphophonology.
- **Central saṃjñā and artha model:** typed unit, affix, phonological, stem,
  avyaya, Kāraka, conventional, dispositional, and Taddhita identities.
- **Uṇādipāṭha:** suffix assignment, etymological reverse lookup, and the
  distinction between conventional and derivable nominal stems.
- **Liṅgānuśāsanam:** sūtra-driven gender resolution for nominal, affixal,
  and compound contexts.
- **Vākya analysis:** contextual resolution of syncretic case endings through
  Kāraka and Vibhakti rules.
- **Samāsa and Sandhi:** typed compound formation and phonological derivation
  driven by registered sūtras and the Pratyāhāra engine.
- **Numerical traditions:** Sanskrit numerals, Āryabhaṭīya, Bhūtasaṅkhyā,
  and Kaṭapayādi representations.

## Runtime and tooling

- Typed `SanskritValue` values pass through pipelines without rendering and
  reparsing.
- Reusable saṃjñā-kriyā definitions support typed signatures, structured
  results, local scopes, overload selection, visibility, and memoization.
- The compiler emits native JVM `.class` bytecode from `.pvm` source.
- The CLI supports execution, tracing (`--trace`), self-tests (`--test`), readable rendering, compilation,
  canonical grantha files, derivation inspection, a language server (`--lsp`), and an interactive REPL.
- A standard library of PVM files (`execution/src/main/resources/pvm-stdlib/`) is imported like project files.
- The IDEA plugin provides file recognition, highlighting, completion,
  diagnostics, documentation, structure view, and gutter execution.

## Implementation coverage

- All 3,983 Aṣṭādhyāyī sūtras of the Kāśikā's numbering are registered (`cli --coverage`),
  across derivation,
  Sandhi, Samāsa, Kāraka, and Vibhakti scopes.
- The Uṇādipāṭha: all 748 sūtras have rules, and the 1,803 words they make are derived in a test.
- Full classical non-Vedic coverage of Aṣṭādhyāyī 2.3 Vibhakti and
  1.4 Kāraka sūtras.
- Classical nominal stem classes across three genders, pronouns, numerals, and
  consonant stems.
- Dhātupāṭha coverage across all ten verbal gaṇas.

Coverage figures describe the current implementation rather than a claim that
every domain of the complete grammatical tradition is finished.
