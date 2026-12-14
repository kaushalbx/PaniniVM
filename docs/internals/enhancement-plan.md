# PaniniVM next plans

Updated: 2026-12-14.

New PVM features, in the order they should be built. Finished features are in
the [language reference](../reference/language/README.md), sūtra coverage in
[`rule-roadmap.md`](rule-roadmap.md) and [`sandhi-roadmap.md`](sandhi-roadmap.md),
design in [architecture](../explanation/architecture.md).
Remove an item from this file when it is done.

## Rules

- **Authentic grammar only.** A new construction needs a sūtra or an attested
  usage. Disputed readings are left alone.
- **Source stays segmented** (`द्वि + औट्`). Unsegmented words are not planned;
  naturalness comes from how a sentence is built.
- **No action for one example.** A construction must be useful outside the
  program that prompted it.
- **No guessing.** Ambiguity is a located error, never the nearest word.
- **One meaning.** The interpreter, compiler and editor read the same analysis.
- **Grammar decides the meaning.** A feature takes a meaning the grammar already
  gives a form (a lakāra, a sanādi affix, a case, a particle); it never gives a
  form a meaning of its own.

## Where the language stands

Done and in the guide: relative clauses (यद् … तद्, also by a key), pronouns across
sentences, free word order, genitive calls (2.3.65), coded errors with Sanskrit
messages, checks before running (including `UNCHANGING_LOOP`), optional inputs,
imports by use, the passive and bhāve (past passives recall; a future sentence is
`FUTURE_STATEMENT`), one control-flow model, one collection model, blocks,
self-tests, values inside a sentence, questions and fractions.

The weakness the plan now targets: programs still read like assembly. 317 of about
830 example commands only stored a value (2026-12-11). Most new features below
either remove such sentences or add power the language does not have at all.

## At a glance

Status checked on 2026-12-14 by `LanguageFeaturesTest` (both backends) and the full suite. Each done form is in
guide §19.

| # | Feature | Grammar | Status | Left |
|---|---|---|---|---|
| 1 | Guards inside a sentence | locative absolute, 2.3.37 | Done (§19.1), also in a `ततः` stage | – |
| 2 | Contracts | लिङ्, 3.3.161 | Done (§19.2): `PRECONDITION` at the call, `POSTCONDITION` | – |
| 3 | Deferred values | तव्यत्/अनीयर्, 3.1.96, 3.4.70 | Done (§19.3), including a procedure call with कर्तव्य; `UNREAD_DEFERRED` warns | – |
| 4 | Upasarga modifiers | 1.4.59 | Per root in the Dhātupāṭha bindings; a wrong prefix lists the root's forms; completion offers the roots taught with the typed prefixes (§15) | – |
| 5 | Particles | nipāta, 1.4.57 | एव accepted (restriction, no change); इव refused; अपि keeps its existing uses | – (an "inclusive" अपि is not one of its meanings, so it is not built) |
| 6 | Reasons for failure | हेतु, 2.3.25 | Done (§19.8): रिक्तत्वात्, अभावात्, असिद्धत्वात् | More causes as codes need them |
| 7 | Trial runs | लृङ्, 3.3.139 | Done (§19.5); printing refused; a failed trial restores the state in both backends | – |
| 8 | Repeat until unchanged | यङ्, 3.1.22 | Done (§19.6) for procedure calls with कृ | – |
| 9 | Search | सन्, 3.1.7 | Done (§19.7): first member with a quality, in one or several collections | – |
| 10 | Units | प्रमाण, 5.2.37 | Done (§19.11), in branches and loops too; conversion by declared ratios (`परि + णीञ्`); the Amarakośa's time measures | – |
| 11 | Compounds | 2.2.8, 2.2.29, 2.2.24 | Done (§19.10): tatpuruṣa chains, dvandva, bahuvrīhi names; members from other files | – |
| 12 | Addressing a part | सम्बोधन, 2.3.47 | Done (§19.9), one part or several together on the same inputs | – |

## Second round (2026-12-14)

Already in the language before this round: superlatives (5.3.55 with 2.3.41), doing an action once for each member
(8.1.4), a procedure named as the means (1.4.42) and a fixed number of repetitions (कृत्वसुच्). Checked by
`LanguageFeaturesTest` in both backends.

| # | Feature | Grammar | Status | Left |
|---|---|---|---|---|
| 13 | Sets | 2.3.29 (ऋते, अन्य, इतर with the ablative) | Done (guide §19.13): difference with ऋते or अन्य; a यद् clause may be denied with न; intersection and union were already there | – |
| 14 | Prohibitions | 3.3.175 माङि लुङ्, 6.4.74 | Done (§19.14): checked after each later sentence naming the subject, in procedures too; a breach is `PROHIBITED` | A value broken and mended within one sentence is not seen |
| 15 | Pairs | 1.3.14 कर्तरि कर्मव्यतिहारे | Done (§19.15): `वि + अति + डुकृञ् + लोट् + थास्` with a two-parameter procedure, results of any kind | – |
| 16 | Choosing between two | 5.3.57 | Done (§19.12): `अधिक/न्यून + तरप्` and `बहु/अल्प + ईयसुन्` after a dual compound; `COMPARATIVE_OF_TWO` | – |
| 17 | "While" observers | 3.2.124 with 2.3.37 | Not built: see the note below | A design that keeps one meaning per form |

| # | Tool | Status |
|---|---|---|
| T1 | Trace mode | Done: `cli --trace file.pvm` (guide §14) |
| T2 | Errors with fixes | Done: a coded error is followed by its guide section (`ErrorGuide`); mechanical fixes were already in the messages |
| T3 | Standard library | Done: `गणित` (with `वर्गयोग`) and `सूची` ship with PVM and are imported like project files, in both backends (§13) |
| T4 | Other editors | Done: `cli --lsp`, diagnostics and completion over the Language Server Protocol (§15.1) |
| T5 | Addressed parts in parallel | Decided against: the parts run on one session's state, which is not built for threads, and running them together would change no result. Kept sequential |
| T6 | Speed | Measured: 1 s to start, 2.4–4 s for the sorting examples. Most of the time is parsing and kāraka analysis; running the warnings check beside the program gave nothing, so it was left as it was. No change made |

**Note on 17.** A present participle in the locative absolute (`अङ्के वर्धमाने`, "while अङ्क grows") is a time or a
condition of the main action (2.3.37 यस्य च भावेन भावलक्षणम्). The guard of §19.1 already reads the locative absolute as a
condition that holds when the sentence runs. Reading a शतृ form as "after each step of a loop" would give the same
construction a second meaning, against the rule that grammar decides the meaning. It waits for a reading that
separates the two by form.

## Left from earlier work

- Engine: 6.4.62 for a ṇyanta (its णि is not settled); 7.4.69 दीर्घ इणः किति (ईयतुः);
  the causative passive लुङ् past the third singular.
- Passive recall in लिट् and लुङ् covers causatives only.
- The other older forms of guide §16.1, one migration and coded error each.
- Editor: codes whose fix is not mechanical (a mismatched type, an ambiguous
  overload) need a choice from the writer.

## Decided on 2026-12-14

| Feature | Decision |
|---|---|
| `Program*Construction` readings | Four are ordinary kāraka readings, one is a stated convention, one is 2.3.15; see [naturalness review](../explanation/naturalness.md) |
| Imports | `गणित + ङसिँ योजन + अम् आङ् + णीञ् + लोट् + सिप्`: the file in the ablative (1.4.24), done (guide §13) |
| Time | The Amarakośa's time measures with their ratios (guide §19.11); no clock, so runs stay repeatable |

## Before an item counts as done

1. Positive and negative tests, with the error's place checked.
2. Interpreter and compiler give the same result.
3. Examples that use it render as readable Sanskrit.
4. The language guide shows the form to write.
5. Targeted tests pass while working; the full suite passes before a commit.
