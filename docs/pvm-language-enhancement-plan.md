# PaniniVM next plans

Updated: 2026-12-14.

New PVM features, in the order they should be built. Finished features are in
[`pvm-language-guide.md`](pvm-language-guide.md), sūtra coverage in
[`rule-roadmap.md`](rule-roadmap.md) and [`sandhi-roadmap.md`](sandhi-roadmap.md),
design in [`panini-vm-architecture.md`](panini-vm-architecture.md).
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
| `Program*Construction` readings | Four are ordinary kāraka readings, one is a stated convention, one is 2.3.15; see [naturalness review](PVM_NATURALNESS.md) |
| Imports | `गणित + ङसिँ योजन + अम् आङ् + णीञ् + लोट् + सिप्`: the file in the ablative (1.4.24), done (guide §13) |
| Time | The Amarakośa's time measures with their ratios (guide §19.11); no clock, so runs stay repeatable |

## Before an item counts as done

1. Positive and negative tests, with the error's place checked.
2. Interpreter and compiler give the same result.
3. Examples that use it render as readable Sanskrit.
4. The language guide shows the form to write.
5. Targeted tests pass while working; the full suite passes before a commit.
