# PaniniVM next plans

Updated: 2026-12-14.

New PVM features, in the order they should be built. Finished features are in
the [language reference](../reference/language/README.md), sūtra coverage in
[`rule-roadmap.md`](rule-roadmap.md) and [`sandhi-roadmap.md`](sandhi-roadmap.md),
design in [architecture](../explanation/architecture.md).
Move an item to "Done" when it is finished.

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

Done and in the reference: relative clauses, pronouns across sentences, free word
order, genitive calls (2.3.65), coded errors with Sanskrit messages, checks before
running, optional inputs, imports, the passive and bhāve, blocks, self-tests,
questions, fractions, recursion, superlatives (5.3.55), an action once for each
member (8.1.4), a procedure as the means (1.4.42), fixed repetition (कृत्वसुच्),
and the two rounds of §19 listed under "Done" below.

The third round (2026-12-14) compared the reference with the grammar and with general-purpose languages. It added
dividing a list (धा and शस्), lists of lists, a prompt and a formatter, and found that two of its six items were
already in the language.

## Next to build

Nothing from the third round is left. One part of item 23 stays unbuilt on purpose:

- **Words joined with a chosen separator** (a comma, a space). No attested form says "join with X between", and giving
  one a new meaning is against the rules above. Joining by sandhi is built (23 below); printing a list already
  shows its members separated.

## Third round: what happened

| # | Feature | Result |
|---|---|---|
| 18 | Groups of a size | Done (§7.18): `द्वि + शस् + सुँ` (5.4.43), with the sūtra in the engine so it renders द्विशः, त्रिशः, पञ्चशः |
| 19 | A number of parts | Done (§7.18): `त्रि + धा` (5.3.42). It had been read as a repetition count, so `सूचीं त्रिधा विभज` ran three times; धा now divides and only कृत्वसुच् and सुच् count |
| 20 | Two lists side by side | Already there: यथासङ्ख्यम् (1.3.10) visits two lists member by member (§17) and places them in order (§7); unequal lengths are an error |
| 21 | Lists of lists | Done with 18 and 19: a divided list is counted, indexed and visited like any list, in both backends |
| T7 | Interactive prompt | Done (§14): `cli` or `cli --repl`. The old prompt took one line and failed on a procedure; the new one waits for `॥` or `इति` and keeps earlier entries |
| T8 | Formatter | Done (§14): `cli --format`, with `--check` for CI. Of 113 example files, 4 differ, by trailing spaces only |
| 22 | A range used as a list | Done (§8.1): the list operations read a declared range as its numbers, in both backends; printing and storing keep the range. The forms that visit members already did (`membersOf`) |
| 23 | Joining text | Done in part (§7): `पदानि सन्धेहि`, a list of words joined by sandhi as coordinated words already were (1.4.109). A chosen separator is not built: see above |
| T9 | Documentation website | Configured: `mkdocs.yml` and `.github/workflows/docs.yml`. Every menu page exists and all 170 links between pages resolve; the site itself was not built here (Python is not installed). Publishing needs Pages turned on |

## Parked

**14, prohibitions within one sentence.** A value broken and mended within one
sentence is not seen. Reviewed 2026-12-14 and left: the grammar is clear (मा … भूत्,
never to come about), but catching it needs a check at every placement inside a
`ततः` chain. The interpreter reads a name from its record of actions, so that means
a hook where each action is recorded that runs a condition mid-sentence, and the
same in the compiled runtime; too large and risky for a chain that breaks and
mends one value. Reviewed again 2026-12-23: checking each stage is the reading मा भूत् asks for, but the checks are
sentences written between whole sentences, and splitting a ततः chain changes how each stage takes its input.

**17, "while" observers.** Done (§19.1.1). The form separates the two readings: the guard of §19.1 is an
adjective of comparison in the locative, while `अङ्के वर्धमाने` is a present participle, a verbal form. In a loop
it marks one step (वृध्, ह्रस्); outside a loop it is `WHILE_OUTSIDE_LOOP`.

**Editor fixes that need a choice.** Reviewed 2026-12-23. No ambiguity error has readings that are each one
grammatical change: two comparison standards, or an avyaya with several candidates, are settled only by removing
or rewording what the writer wrote, and procedure overloads cannot tie across domains (a call names its domain
or none). Left until an error appears whose choices are single endings.

## Decided against

| Item | Reason |
|---|---|
| T5, addressed parts in parallel | The parts run on one session's state, which is not built for threads, and running them together would change no result |
| T6, speed work | Measured: 1 s to start, 2.4–4 s for the sorting examples, mostly parsing and kāraka analysis; running the warnings check beside the program gave nothing |
| A clock | Runs stay repeatable; time is the Amarakośa's measures (§19.11) |
| An "inclusive" अपि | Not one of its meanings |
| 20, a separate zip | यथासङ्ख्यम् (1.3.10) already does it |


## Left from earlier work

- Engine: 6.4.62 for a ṇyanta (its णि is not settled); 7.4.69 दीर्घ इणः किति (ईयतुः);
  the causative passive लुङ् past the third singular.
- The older forms of §16.1, one migration and coded warning each. Done for keeping a result (`OLDER_KEPT_RESULT`, with the 22 examples
  migrated), ordering actions, slicing, the last member and ṣaṣṭhī labels, read from the parsed cases. Membership in the older
  frame, joining with सृज् and the bare ल्युट् declaration no longer run, so they are listed as retired (§16.2).
- Editor: codes whose fix is not mechanical (a mismatched type, an ambiguous
  overload) need a choice from the writer.
- Reasons for failure (§19.8): more causes as codes need them.

## Done

Checked on 2026-12-14 by `LanguageFeaturesTest` (both backends) and the full suite.

| # | Feature | Grammar | Where |
|---|---|---|---|
| 1 | Guards inside a sentence | locative absolute, 2.3.37 | §19.1 |
| 2 | Contracts | लिङ्, 3.3.161 | §19.2 |
| 3 | Deferred values | तव्यत्/अनीयर्, 3.1.96, 3.4.70 | §19.3 |
| 4 | Upasarga modifiers | 1.4.59 | §15 |
| 5 | Particles | nipāta, 1.4.57 | §19.4 |
| 6 | Reasons for failure | हेतु, 2.3.25 | §19.8 |
| 7 | Trial runs | लृङ्, 3.3.139 | §19.5 |
| 8 | Repeat until unchanged | यङ्, 3.1.22 | §19.6 |
| 9 | Search | सन्, 3.1.7 | §19.7 |
| 10 | Measures | प्रमाण, 5.2.37 | §19.11 |
| 11 | Compounds | 2.2.8, 2.2.29, 2.2.24 | §19.10 |
| 12 | Addressing a part | सम्बोधन, 2.3.47 | §19.9 |
| 13 | Sets | 2.3.29 | §19.13 |
| 14 | Prohibitions | 3.3.175, 6.4.74 | §19.14 (one gap parked) |
| 15 | Pairs | 1.3.14 | §19.15 |
| 16 | Choosing between two | 5.3.57 | §19.12 |
| 18 | Groups of a size | शस्, 5.4.43 | §7.18 |
| 19 | A number of parts | धा, 5.3.42 | §7.18 |
| 21 | Lists of lists | – | §7.18 |
| 22 | A range used as a list | – | §8.1 |
| 23 | Words joined by sandhi | 1.4.109 | §7 |
| T1 | Trace mode | – | §14 |
| T2 | Errors with fixes | – | `ErrorGuide` |
| T3 | Standard library | – | §13 |
| T4 | Other editors | – | §15.1 |
| T7 | Interactive prompt | – | §14 |
| T8 | Formatter | – | §14 |
| – | Imports | 1.4.24 | §13 |

## Before an item counts as done

1. Positive and negative tests, with the error's place checked.
2. Interpreter and compiler give the same result.
3. Examples that use it render as readable Sanskrit.
4. The language guide shows the form to write.
5. Targeted tests pass while working; the full suite passes before a commit.
