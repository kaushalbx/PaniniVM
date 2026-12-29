# PaniniVM next plans

Updated: 2026-12-24.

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

Nothing: the sixth round (below) is built, except 39 and 40, dropped on 2026-12-24 at the user's request. A new item needs a new
round of research.

One part of item 23 stays unbuilt on purpose:

- **Words joined with a chosen separator** (a comma, a space). No attested form says "join with X between", and giving
  one a new meaning is against the rules above. Joining by sandhi is built (23 below); printing a list already
  shows its members separated.

## Sixth round: research (2026-12-24)

The question was what complex programs need. About 50 small programs were run in both backends: tables, nested data,
dispatch, recursion, long loops, text, files and errors.

**Already enough.** Calling a procedure whose name a kośa holds, sorting records by a key, visiting keys with their values,
reading a cell of a list of lists, contracts, and recovering with `अन्यथा`.

**34, nested data.** Reading two levels works in separate sentences. A change has no form that reaches the outer value: the
inner one must be taken out, changed and placed back. Each genitive owns the next (राज्ञः पुरुषः, Kāśikā on 2.3.50).

**35, inputs.** `मान` with `कोश` or a schema's name is not accepted as a declaration, and a kośa given to a `सूची` or `शब्द`
input is `PROCEDURE_ARGUMENT_TYPE_MISMATCH`. Only a shared name reaches a procedure, so it cannot work on any kośa it is given.

**36, speed.** Measured on one machine. T6 (below) was decided on start-up time and the sorting examples; these are longer runs.

| Program | Interpreter | Compiled |
|---|---|---|
| a loop of 100, 200, 400 rounds | 0.46, 1.3, 2.7 s | 0.16, 0.35, 0.71 s |
| recursion 10, 20, 40 deep | 0.19, 0.55, 3.1 s | 0.02, 0.06, 0.15 s |

Loops grow evenly; interpreted recursion does not, so its cause comes first. Longer runs did not finish in the time allowed.

After the work (2026-12-24, second run in one JVM, so not to be compared with the table): the interpreter takes 0.12, 0.25 and 0.62 s
for the loops, and 0.03, 0.04 and 0.08 s for the recursions. On the same footing the longest of each took 2.6 s before. A call no longer sees the
temporary names of its callers, the word of a number is derived once, and a sentence met again keeps its analysis. Compiled code
was not changed for speed.

**39 and 40, lines of a file (dropped).** A line `राम गच्छति 25` is read and printed whole, but nothing divides it at its spaces, and `१०`
is `NOT_A_NUMBER`. With both, a table of names and numbers can be read.

**42 and 44, the forms found.** 42: "न सिध्यति" is the grammarians' own word for what does not succeed (षिधुँ संराद्धौ), with its
cause a quality in the ablative (2.3.25). 44: placing under names in one owner, the genitive said once.

**41, large numbers.** The largest was 9,223,372,036,854,775,807; a factorial passes it at 21. Now a thousand digits.

**43, constants.** Top-level sentences of the other files do not run (§13), so a value they set is not there.

Weighed and left:

| Candidate | Reason |
|---|---|
| Quoted text with spaces in the source | It would put unsegmented words in a program. Several words print on one line already, and longer messages can be read from a document |

## Fifth round: research (2026-12-24)

Small programs were run for most of these, so "today" below is mostly what PVM did. For 30 only the wording तयप् beside a list was
tried. Each sūtra was read in the Kāśikā.

**25, "or".** §9.3 joins clauses with `च` only. `वा` and `अथवा` between two clauses are syntax errors, and `वा` inside a
यद् clause is `AMBIGUOUS_COPULAR_PREDICATE`. A program must negate both clauses or write the branch twice. `वा` would stand
where `च` stands, tested left to right until one holds. A condition with both `च` and `वा` has two readings, so it is an error
unless a rule of the grammar is found that groups them.

**26, "whenever".** Doubling says "every" (व्याप्तिविशेषविषया प्रयोक्तुरिच्छा, Kāśikā on 8.1.4), and यदा यदा is attested
(Bhagavadgītā 4.7, answered there by a single तदा, so both तदा and तदा तदा should be read). It would run its action after each later sentence, and each `ततः` stage, that changes the subject and
leaves the condition true. The prohibitions (§19.14) already find those places in both backends, so their checks can carry it.
To settle: the action changing its own subject must not start the rule again without end.

**27, a whole list.** `सङ्ख्या + क्यङ्` takes one word; the lines of a document, a list of words, are refused with `NOT_A_NUMBER`,
so numbers in a file are read one by one in a loop. साति says that a thing turns into something wholly (प्रकृतिः कृत्स्नां
विकारात्मतामापद्यते), which for a list is every member. One member that is no number fails the sentence, with its place.

**28, the former value.** आढ्यचर is one who was formerly rich; अङ्कचर is what was formerly अङ्क. It is the value before the last
change; in a postcondition the whole call is that change, so a contract could say "the result is greater than what अङ्क was",
for which §19.2 gives no form. Only the loop step keeps an earlier value (`अङ्क-प्रारम्भ`).

**29, a kośa in a document.** It is written as one line, `कोश(राम: दशन्)`, and read back as that text, so a program cannot keep a table
between runs. A line for each entry, read back by a stated kind, would do; the reading form is still to be chosen.

**30, a stated size.** पञ्च अवयवा अस्य पञ्चतयम्: a whole of five parts. As an input or list type it would refuse a list of another
size before the body runs. Today only a `भवेत्` test on the count can say it.

**31, provenance.** `कुतः` in a question is refused. The history (§6.4) keeps each action's result and objects; whether it also leads from a name to its action is to be checked. The answer would be that sentence. It is what
`--trace` shows for a whole run, asked about one name from inside the program.

**32, asking the grammar.** The engine derives every case form, but a program can reach only the nominative singular (`राम + अम् कृ + णिच्`).
A program could ask for a word in a named case and number, and weigh syllables: ह्रस्वं लघु, संयोगे गुरु, दीर्घं च. That gives metre checks,
which few other languages can offer. The largest item, and the one closest to what PVM is.

**33, change of state.** Kāśikā on 5.4.50: अभूततद्भाव इति किम्? शुक्लं करोति. च्वि is said only of what was not so before, so making a thing what it already
is fails. Useful for games and simulations. Below the others, because `यदि` can test it today.

Weighed and left:

| Candidate | Grammar | Reason |
|---|---|---|
| An exclusive bound with आङ् | 1.4.89, 2.1.13 | आ covers both "up to" and "up to and including" (मर्यादा, अभिविधि), so it cannot decide the bound |
| "Do as was done to X" | वति, 5.1.115 | How much of the earlier work is meant is not said |
| Finishing within a limit | अपवर्गे तृतीया, 2.3.6 | It is said of time and distance; `कृत्वसुच्` before `यावत्` already bounds a loop (§10.2) |
| Running once only | सकृत्, 5.4.19 | It counts one doing; it does not forbid a second |
| A yes-or-no question | किम् | Printing a condition's result with `यदि` says the same |
| "Roughly equal" | गुणवचनस्य द्विर्वचनम्, 8.1.12 | Gives no tolerance, like `इव` (§19.4) |

## Fourth round: research (2026-12-23)

The reference was read section by section against two questions: which grammatical devices it does not use yet, and
what a general-purpose language offers that PVM does not. PVM already covers lists, kośas, sets, records, fractions,
measures, ranges, documents, input, randomness, procedures with overloads and domains, recursion, early return, self-tests
and contracts, deferred values, trials, prohibitions, searches, comparisons, and a formatter, prompt and editor. Of the
devices still unused, each was weighed against the rules:

| Candidate | Grammar | Program meaning | Verdict |
|---|---|---|---|
| 24, conversion | क्यङ्, 3.1.11 (with 3.1.10) | read a word as a number, and the reverse | Done (§4.2) |
| A default with वा | वा, an alternative | `X वा Y`: X if present, else Y | Not now: `अन्यथा` (§9.4, §7.15) already gives the fallback, so it would be a second way to say it |
| "Because X, do Y" | हेतु in the ablative, 2.3.23 | a checked reason: stop if X is false | Not now: the ablative of cause already narrows `अन्यथा` (§19.8, 2.3.25), and contracts and `भवेत्` (§19.2, §9.5) check conditions |
| Purpose | तुमुन्, 3.3.10 | "do A in order to B": check B afterwards | Done for a comparison said with कृ, अङ्कं दशभिः समं कर्तुम् (§19.19); any other purpose is stated, not performed |
| Having another do it | प्रयोजक, 1.4.55 | delegate an action | Against: no meaning apart from calling a procedure in a domain (§19.9) |
| Repeated action alongside | णमुल्, 3.4.22 | repeat while doing | Against: यङ् (§19.6) already repeats |
| A blessing | आशीर्लिङ्, 3.3.173 | – | Against: no program action |
| "For oneself" | ātmanepada, 1.3.72 | keep the result | Against: every command keeps its result as फल in either pada |
| A wish | सन्, 3.1.7 | state an intent | Done (§19.7.1) |
| A loop step | present participle in the locative, 2.3.37 | act in each step a value changed | Done (§19.1.1) |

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

**Editor fixes that need a choice.** Reviewed 2026-12-23. No ambiguity error has readings that are each one
grammatical change: two comparison standards, or an avyaya with several candidates, are settled only by removing
or rewording what the writer wrote, and procedure overloads cannot tie across domains (a call names its domain
or none). Left until an error appears whose choices are single endings.

## Decided against

| Item | Reason |
|---|---|
| T5, addressed parts in parallel | The parts run on one session's state, which is not built for threads, and running them together would change no result |
| T6, speed work | Reopened as item 36 for loops and recursion. Measured then: 1 s to start, 2.4–4 s for the sorting examples, mostly parsing and kāraka analysis; running the warnings check beside the program gave nothing |
| 39, digits read as numbers; 40, the words of a line | Dropped at the user's request (2026-12-24) |
| A clock | Runs stay repeatable; time is the Amarakośa's measures (§19.11) |
| An "inclusive" अपि | Not one of its meanings |
| 20, a separate zip | यथासङ्ख्यम् (1.3.10) already does it |
| The ātmanepada as "for oneself" (1.3.72) | Every command already keeps its result as फल, in either pada (योजय and योजयस्व both give पञ्च); a separate meaning would need the parasmaipada not to keep it, which would break every program |


## Left from earlier work

- Reasons for failure (§19.8): more causes as codes need them.

A larger program, the [account book](../../projects/aya-vyaya/) (2026-12-24), was written to find what the language still lacked. It
turned up, and these are now built: taking chosen members out of a list (§7.10.1), an empty list of kośas (§6.1), `अन्यथा` after a
`ततः` chain (§9.4), a cause written `X + त्व + ङसिँ` (§19.8), and a procedure that returns a value worked out in the sentence.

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
| 14 | Prohibitions | 3.3.175, 6.4.74 | §19.14; every stage of a ततः chain is checked too, in both backends (2026-12-24) |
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
| 17 | A loop step ("while") | present participle in the locative, 2.3.37 | §19.1.1 |
| – | Passive recall for every root | 3.4.69, 1.3.13 | §6.3 |
| – | Warnings for older forms | – | §16.1 |
| – | Repetition on any root | यङ्, 3.1.22 | §19.6 |
| – | A wish | सन्, 3.1.7 | §19.7.1 |
| – | Printing compared in both backends | – | `ExampleParityTest` |
| 24 | Reading a value as another kind | क्यङ्, 3.1.11 | §4.2 |
| 25 | "Or" between conditions | वा | §9.3 |
| 26 | "Whenever": a standing rule | वीप्सा, 8.1.4 | §9.2.1 |
| 27 | A whole list as another kind | साति, 5.4.52 | §4.2.1 |
| 28 | The former value of a name | चरट्, 5.3.53 | §19.16 |
| 29 | A kośa kept in a document | – | §8.2 |
| 30 | Lists of a stated size | तयप्, 5.2.42 | §7.19 |
| 31 | "Where did this come from?" | किम् + तसिल्, 5.3.7 | §19.17 |
| 32 | Case forms, syllables and mātrās | 1.4.10–12, 1.4.14 | §4.3 |
| 33 | A change that must be a change | च्वि, 5.4.50 | §19.18 |
| 34 | Nested data, read and changed at any depth | षष्ठी शेषे, 2.3.50 | §7.10.3 |
| 35 | Kośas and records as a procedure's inputs | – | §11.2.2 |
| 36 | Speed of loops and recursion | – | below |
| 37 | The largest or smallest of one field | 2.3.41, 5.3.55 | §7.10.3 |
| 38 | Removing a key from a kośa | 1.4.24 | §7.10.3 |
| 41 | Whole numbers up to a thousand digits | – | §7.16 |
| 42 | A program's own errors | षिधुँ with the cause in the ablative, 2.3.25 | §19.8 |
| 43 | Values shared between files | 1.4.24 | §13 |
| 44 | Several results by name | षष्ठी शेषे, 2.3.50 | §11.2.2, §7.10.3 |

## Before an item counts as done

1. Positive and negative tests, with the error's place checked.
2. Interpreter and compiler give the same result.
3. Examples that use it render as readable Sanskrit.
4. The language guide shows the form to write.
5. Targeted tests pass while working; the full suite passes before a commit.
