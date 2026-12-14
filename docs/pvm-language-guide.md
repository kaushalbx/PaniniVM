# Writing Programs in PaniniVM `.pvm` Files

This guide teaches the `.pvm` language: segmented Sanskrit sentences whose case
and verbal affixes are the program. It starts with single sentences and builds
up to input, conditionals, loops, typed kriyās, structured results and
multi-file projects. Everything here is implemented; planned work is in
[`PaniniVM next plans`](pvm-language-enhancement-plan.md).

## Guide map

- §§1–5: source format, grammatical roles, values, actions
- §§6–7: lists, result flow, assignment, collection operations
- §§8–10: input, conditions, repetition, loops
- §§11–13: reusable kriyās, structured values, projects
- §§14–16: command line, editor support, errors, compatibility forms
- §§17–18: collection iteration, worked algorithms, the complete example
- §19: guards, contracts, deferred values, particles, failure causes, trials, repetition, search, addressing, compounds, measures, choosing between two, sets, prohibitions and pairs

## 1. What a `.pvm` file contains

A `.pvm` file is UTF-8 text. Declinable and conjugated words are written as
segments joined by `+`:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
```

This supplies two accusative operands and commands addition.

Three principles hold throughout:

- **Morphology is meaning.** Case and verbal affixes carry executable meaning;
  a `.pvm` file is not free-form surface Sanskrit.
- **Values are typed.** Numbers, text, truth values, collections, ordinals and
  records never become equal because they render alike. Ordinals are one-based
  positions and stay distinct from cardinals.
- **Nothing is guessed.** An ending with several analyses stays a set of
  candidates until the action resolves it. An invalid or ambiguous relation is
  an error, never a choice by word order.

## 2. Basic formatting

### 2.1 Segments

Put `+` between a prakṛti and each pratyaya, with spaces around it (this also
sharpens editor diagnostics):

```pvm
दशन् + शस्
मुद्र् + णिच् + लोट् + सिप्
```

Write the root or its upadeśa before verbal suffixes, never an inflected verb or
a derived noun: `स्था + णिच् + लोट् + सिप्`, not `तिष्ठति + लोट् + सिप्` or
`स्थानम् + लोट् + सिप्`. Write required upasargas, sanādi affixes and vikaraṇas
explicitly; incompatible morphology is rejected, not replaced. Write an upasarga
in its upadeśa, so `आङ्`, not `आ`: `उद् + आङ् + हृ + ल्युट्` renders उदाहरणम्,
the ङ् dropping as an it (1.3.3, 1.3.9). Several upasargas may precede one root. Rendering limits
are listed in [`sandhi-modeling-gaps.md`](sandhi-modeling-gaps.md).

### 2.2 Sentence terminators

`।` ends a sentence. `॥` ends the last sentence of a kriyā body:

```pvm
दशन् + शस् मुद्र् + णिच् + लोट् + सिप् ।

दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
सन्देश + अम् मुद्र् + णिच् + लोट् + सिप् ॥
```

No danda goes before `यदि`, `ततः`, `तर्हि` or `अन्यथा` when they continue the
same expression:

```pvm
यदि फल + सुँ रहस्य + टा सम + सुँ असँ + लट् + तिप् तर्हि जय + अम् मुद्र् + लोट् + सिप् ।
```

### 2.3 Comments

Lines beginning with `#` are comments, written in English by convention:

```pvm
# Print the computed result.
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

### 2.4 Alternative forms

Several goals have more than one grammatical route. Choose the clearest one;
none relaxes case or agreement.

| Goal | Concise form | Explicit or reusable form |
|---|---|---|
| Use the preceding result | A prior action (`क्त्वा`/`ल्यप्`) or `ततः` | `फल` as the next action's object |
| Use an older result | `फल` qualified by `पूर्व` or an ordinal | Store it under a name |
| Print a preceding result | An objectless display after a prior action or `ततः` | `फल + अम्` written out |
| Supply procedure arguments | Positionally, in declaration order | Locative slot followed by its accusative value |
| Feed a procedure from a pipeline | The prior result fills one missing parameter | All arguments written at the call |
| Read a collection member | Genitive whole with an agreeing ordinal object | Ablative source with a locative position |
| Build a collection | `… सूची अस्ति` declaration | `सम् + ग्रहँ` action |

Both of these print the sum, one as a pipeline and one through discourse history:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।

द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

Each section shows the preferred form first. Older forms that remain accepted
are listed in §16.1.

## 3. Grammatical roles

A case ending is not a positional argument number. PaniniVM analyses each
nominal's possible **vibhakti** and **vacana**, then relates it to the action as
a **kāraka** or another relation, using the dhātu, prayoga, the action's
expected participants and the rest of the sentence.

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
```

`द्वि + औट्` (accusative dual) and `त्रि + शस्` (accusative plural) are both
कर्मन् of the addition. Their order does not make them "argument 1" and
"argument 2".

### 3.1 Vibhakti and vacana

The 21 सुप् slots accepted in source. Endings such as `भ्याम्`, `भ्यस्` and `ओस्`
belong to several cases; all candidates are kept until the grammar resolves them.

| Vibhakti | Sg. | Du. | Pl. | Typical use |
|---|---|---|---|---|
| prathamā | `सुँ` | `औ` | `जस्` | subject, declared name, predicate, result |
| dvitīyā | `अम्` | `औट्` | `शस्` | कर्मन् or other action input |
| tṛtīyā | `टा` | `भ्याम्` | `भिस्` | करण, agent in the relevant prayoga, procedure as means |
| caturthī | `ङे` | `भ्याम्` | `भ्यस्` | सम्प्रदान, recipient |
| pañcamī | `ङसिँ` | `भ्याम्` | `भ्यस्` | अपादान, source, lower bound |
| ṣaṣṭhī | `ङस्` | `ओस्` | `आम्` | सम्बन्ध: owner, domain, whole, qualifier |
| saptamī | `ङि` | `ओस्` | `सुप्` | अधिकरण, destination, position, named parameter slot |

These are common uses, not substitutions. Ṣaṣṭhī expresses सम्बन्ध, not a
kāraka, and a locative is not always an index; each construction narrows what
its participants may mean.

### 3.2 Kāraka relations

Actions distinguish कर्तृ, कर्मन्, करण, सम्प्रदान, अपादान and अधिकरण, assigned from
grammatical evidence and checked against the action's typed requirements.
Kriyā domains and collection wholes use सम्बन्ध; declarations and copular
sentences have their own nominal relations.

For an ambiguous ending, PaniniVM considers the whole participant assignment.
Exactly one satisfying assignment is used; several are an ambiguity error; an
unsupported participant is a source-located error. Surface forms come from the
Subanta engine, which is why source keeps the segmented upadeśa.

## 4. Values and types

A value's type never comes from its spelling.

| Category | Runtime values | Kriyā type noun |
|---|---|---|
| number | integers and rationals | `सङ्ख्या` |
| text | words | `शब्द` |
| collection | ordered lists and temporary coordinated groups | `सूची` |
| structured value | fields of a declared schema | the schema's own name |
| ordinal | positive one-based positions | `पूरण` (5.2.48 तस्य पूरणे डट्) |
| range | inclusive numeric interval | `सीमा` |
| truth | `सत्यम्`, `असत्यम्` | not declarable |
| absence | `लोप` | not declarable |

Integers and rationals both satisfy `सङ्ख्या`; a range does not, and an ordinal
never becomes a cardinal. Truth has no type noun: `परिणामः सत्यम् अस्ति` says the
result *is true*, not that it is a truth value. `सूची` is a persistent list; coordinated operands may
form a temporary `गण` group that collection operations accept. A literal word
does not become a reference because it matches a declared name.

### 4.1 Numerals

Use numeral stems directly:

```pvm
एक + अम्
द्वि + औट्
पञ्चन् + शस्
दशन् + शस्
```

- **Number agreement.** `एक` takes singular endings, `द्वि` dual, and three to
  nineteen plural. Higher quantities may be singular (`विंशति + अम्` →
  `विंशतिम्`, `त्रिंशत् + अम्` → `त्रिंशतम्`) or plural. A stored number is one
  value and is not checked this way.
- **Gender.** Before a counted noun of the same case and number, a numeral takes
  that noun's gender (`द्वौ` masculine, `द्वे` feminine or neuter). Standing alone
  it is neuter. Lexical genders are kept: विंशति and त्रिंशत् feminine, शत neuter.
- **Compounds.** Write units before their ten: `एक + दशन् + जस्` (11),
  `षष् + दशन् + शस्` (16), `पञ्चन् + विंशति + अम्` (25). The engine derives
  द्वादश and अष्टादश (6.3.47), त्रयोदश (6.3.48) and षोडश (vārttika on 6.3.109).
  A one-word compound such as `त्रयोदशन् + शस्` is refused, with `त्रि + दशन्` as
  the fix.
- **ऊन and अधिक.** `एक + ऊन + विंशति + अम्` is 19 (`एकोनविंशतिम्`);
  `द्वि + विंशति + अधिक + शत + अम्` is 122.
- **The written head rules.** The ending's number follows the grammatical head:
  `एक + दशन्` is plural, `एक + ऊन + विंशति` singular. A stored number keeps its
  written stem, so `एक + ऊन + विंशति` prints एकोनविंशति, not नवदशन्.
- **Negative numbers (ऋण).** A negative quantity is a debt, ऋण, as Brahmagupta
  names it beside धन. Write it as a compound before a cardinal:
  `ऋण-त्रि + जस्` is −3 (rendered ऋणत्रीणि), `ऋण-एक + सुँ` is −1 (ऋणैकम्). The
  compound takes its last member's number and gender, so `ऋण-द्वि` is dual.
  Results below zero print with the same prefix: `द्वि + औट् पञ्चन् + शस् च वि + युज् + णिच्`
  gives ऋण-त्रीणि. Debts add, subtract, compare and sort like any number in both
  backends. Multiplication and division follow Brahmagupta's rules: a debt times a
  debt is a credit (धन), and a debt times a credit is a debt. Division keeps the
  whole quotient toward zero, and a remainder (`शिष्`) takes the dividend's sign:
  ऋण-सप्तन् divided by द्वि gives ऋण-त्रीणि with remainder ऋण-एकम्. A debt is never a
  list position, because positions count from एक. See [`max_subarray.pvm`](../examples/algorithms/max_subarray.pvm).

## 5. Actions, results and output

### 5.1 Invoke an action

An imperative uses `लोट् + सिप्`, with `णिच्` for causatives:

```pvm
# Print a value.
पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ।

# Multiply.
त्रि + शस् द्वि + औट् च गुण + णिच् + लोट् + सिप् ।

# Is three greater than two?
त्रि + शस् द्वि + औट् च विद् + लोट् + थास् ।
```

Bare `विद्` over coordinated numbers is greater-than and returns typed `सत्य`;
other comparisons are in §9.

### 5.2 The latest result

Unqualified `फल` is the latest action result:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

Results stay typed: a sum is still a number for the next action. Display is the
exception: its result is the rendered `शब्द`. A condition is judged, not
performed, so inside its branch `फल` is still the result of the action before it. Earlier or action-specific results
are selected with the history forms in §6.4.

### 5.3 Quote a command

`इति` makes the preceding command data to print, not an action to run:

```pvm
सङ्ख्या + अम् ऊहँ + लोट् + थास् इति मुद्र् + णिच् + लोट् + सिप् ।
```

## 6. Lists and result flow

### 6.1 Declaring a list

Quote the members in the nominative before `इति`, then say `सूची अस्ति`:

```pvm
एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।
```

`एकः द्वौ त्रयः इति सूची अस्ति` stores `[1, 2, 3]` under `सूची`, in written order
and keeping duplicates; one member still makes a list. The verb must be singular
`अस्ति`. Use `सम् + ग्रहँ` when gathering is itself the action.

**Member types.** A genitive plural type noun constrains the members:

```pvm
एक + सुँ द्वि + औ त्रि + जस् चतुर् + जस् इति
सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।

राम + सुँ सीता + सुँ इति शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।
```

The constraint belongs to the list value. List-preserving operations keep it;
an incompatible insertion or concatenation fails; mapping derives a numeric or
text constraint when every result fits it. Duplicate or conflicting qualifiers
are errors. With a type and no members, the list is empty:

```pvm
रिक्तक्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।
```

An empty list without a type is rejected, since its constraint cannot be inferred.

**Naming.** Give the list a name with `नाम` after `इति`:

```pvm
एक + सुँ द्वि + औ त्रि + जस् इति क्रम + सुँ नाम
सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।
```

What stands before `इति` is always the members; the name comes only from `नाम`
(the avyaya, not `नामन्`), as one nominative singular nominal. The latest
declared list is also reachable as `सूची`; a later declaration moves `सूची` and
leaves earlier names in place.

**Ordinal members.** Put the list in the genitive and let the ordinal agree with
the accusative member noun, `मूल्य` (value), `सदस्य` (member) or `सङ्ख्या`
(number):

```pvm
क्रम + ङस् प्रथम + अम् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
क्रम + ङस् द्वि + तीय + अम् सदस्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
क्रम + ङस् द्वि + तीय + टाप् + अम् सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

The ordinal qualifies the noun and agrees with it in gender, so feminine
`सङ्ख्या` takes `द्वितीयाम्` (`द्वि + तीय + टाप्`), and neuter `मूल्य` refuses
`प्रथमा`. Word order is free (`मूल्य + अम् क्रम + ङस् प्रथम + अम् …` selects the
same member); several ordinals are ambiguous and rejected. Inside this frame the
ordinal is a selector even if a value of that name exists; elsewhere an ordinal
word can name a value. Cardinals and truth words always keep their literal values.

### 6.2 Pipelines with ततः

`ततः` feeds a stage's typed result into the next stage's missing कर्मन्:

```pvm
त्रि + शस् द्वि + औट् च गुण + णिच् + लोट् + सिप्
ततः द्वि + औट् च गुण + णिच् + लोट् + सिप्
ततः मुद्र् + लोट् + सिप् ।
```

A stage that writes `फल` or any other object takes no second, implicit copy;
this includes a display verb with its own object, and an absolutive clause with
its own object (`ततः पङ्क्तिं प्रतिवर्त्य विलोमे स्थापय`). An open coordination
(`ततः द्वे च योजयित्वा …`) still takes the result. Assignment after `ततः` places
the result directly:

```pvm
पूर्व + अम् वर्तमान + अम् च युज् + णिच् + लोट् + सिप्
ततः उत्तर + ङे दा + लोट् + सिप् ।
```

Procedures form a pipeline the same way: each procedure's domain in ṣaṣṭhī, the
action noun in tṛtīyā as the means, `ततः` for the order:

```pvm
पञ्चन् + शस् द्वि + औट् च
गणित + ङस् गण + ल्युट् + टा
ततः गणित + ङस् वि + युज् + णिच् + ल्युट् + टा
डुकृञ् + उ + लोट् + सिप् ।
```

(`पञ्च द्वे च गणितस्य गणनेन ततः गणितस्य वियोजनेन कुरु`.)

### 6.3 Prior actions: क्त्वा and ल्यप्

An earlier action with the same agent can precede the main command:

```pvm
एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`एकं द्वे च योजयित्वा फलं मुद्रय`.) Each action owns the operands before its
verb, and prior actions run in written order. A prior action fills an omitted
participant of the next action only in these two cases:

- **Display.** An objectless `मुद्र्` prints the preceding result:
  `चिञ् + क्त्वा मुद्र् + णिच् + लोट् + सिप्` is "having chosen, print it".
- **Placing.** `स्था + णिच्` with a locative and no object places the preceding
  result. This is the usual way to keep a computed value:

```pvm
सङ्ख्या + अम् एक + अम् च युज् + णिच् + क्त्वा रहस्य + ङि स्था + णिच् + लोट् + सिप् ।
```

(`सङ्ख्याम् एकं च योजयित्वा रहस्ये स्थापय`.) A written object always wins, and no
other verb gains an operand from क्त्वा. A procedure call may be the main
command; its prior actions run first and supply no implicit argument.

**ल्यप्.** A prefixed prior action takes ल्यप्:

```pvm
द्वि + औट् एक + अम् च वि + युज् + णिच् + ल्यप्
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

Before ल्यप् a causative keeps its णि as अय् after a light syllable (6.4.56
ल्यपि लघुपूर्वात्) and otherwise loses it (6.4.51 णेरनिटि):

| Source | Form |
|---|---|
| `प्र + णम् + णिच् + ल्यप्` | प्रणमय्य |
| `वि + गण् + णिच् + ल्यप्` | विगणय्य |
| `वि + युज् + णिच् + ल्यप्` | वियोज्य |

For गण्, the अ removed by 6.4.48 still counts toward the light syllable: that
deletion and ल्यप् have different causes, so 6.4.22 does not hide one from the
other. Unprefixed `ग्रहँ + क्त्वा` is गृहीत्वा (6.1.16, 7.2.37).

**Passive main verb.** क्त्वा needs one agent for both actions (3.4.21
समानकर्तृकयोः पूर्वकाले), not one voice, so the main verb may be passive. Its
nominative is then the patient, and an omitted patient is the prior result:

```pvm
एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा मुद्र् + यक् + लोट् + त ।
चतुर् + शस् त्रि + शस् च युज् + णिच् + क्त्वा राशि + ङि स्था + णिच् + यक् + लोट् + त ।
```

(`एकं द्वे च योजयित्वा मुद्र्यताम्`; `… योजयित्वा राशौ स्थाप्यताम्`.) A written
patient is kept. An instrumental agent stands after the prior actions. Different
explicit agents are rejected.

**Passive sentences.** Any sentence may be put in the passive (कर्मणि) with `यक्`
(3.1.67) and an ātmanepada ending (1.3.13). What is acted on stands in the
nominative, and the verb agrees with it:

```pvm
द्वि + औ त्रि + जस् च युज् + णिच् + यक् + लोट् + झ ।
द्वि + औ गणन + टा डुकृञ् + यक् + लोट् + आताम् ।
```

(`द्वे त्रीणि च योज्यन्ताम्`; `द्वे गणनेन क्रियेताम्`, a procedure call; also
`द्वयोः गणनः क्रियताम्`.) The impersonal (भावे) `वि + रमुँ + यक् + लोट् + त`
(विरम्यताम्) stops the script and `स्था + यक् + लोट् + त` (स्थीयताम्) a loop. Passive
forms are derived in लट्, लोट्, लङ् and विधिलिङ् with `यक्`, and without it in लिट्, लुट्,
लृट्, लृङ् and लुङ् (चक्रे, कर्ता, करिष्यते, अकरिष्यत, अकारि), and in the benedictive, which is ārdhadhātuka
(3.4.116: दासीष्ट, कृषीष्ट). A vowel-final root, and हन्, ग्रह् and दृश्, may also take the चिण् treatment of 6.4.62 before
स्य, सिच्, सीयुट् and तास् (कारिष्यते, घानिष्यते, कारिता, अकारिषाताम्, कारिषीष्ट); the ordinary form is the one a
program gets, and `--certify` lists the others. The लुङ् of a causative
beyond its third singular is refused.

**Passive recall.** A past sentence recalls an action already done (see [`past_recall.pvm`](../examples/control_flow/past_recall.pvm)), and so may a passive one. लिट् and लुङ् take no `यक्` (3.1.67 is for the
sārvadhātuka), so a causative there with an ātmanepada ending, a nominative and no accusative is read as passive (3.4.69 लः
कर्मणि, 1.3.13): `द्वि + औ त्रि + जस् च युज् + णिच् + लिट् + झ ।` (द्वे त्रीणि च योजयाञ्चक्रिरे) recalls the sum of two and three. With
`भू` and `अस्` the passive perfect is ātmanepada too (योजयाम्बभूविरे, योजयामासिरे).

**No future sentences.** Only लोट् and लिङ् command (3.3.161–162). A sentence in लुट्, लृट् or लृङ् states what will be and
runs nothing, so it is the error `FUTURE_STATEMENT`.

**Commands in विधिलिङ्.** लिङ् commands an action as लोट् does (3.3.161
विधिनिमन्त्रणामन्त्रणाधीष्टसम्प्रश्नप्रार्थनेषु लिङ्, 3.3.162 लोट् च), in the active or the passive:

```pvm
एक + अम् द्वि + औट् च युज् + णिच् + लिङ् + तिप् ।
एक + सुँ द्वि + औ च युज् + णिच् + यक् + लिङ् + आताम् ।
```

(`एकं द्वे च योजयेत्`; `एकं द्वे च योज्येयाताम्`.) The stops `विरम` and `तिष्ठ` stay in लोट्.

### 6.4 Selecting earlier results

A kṛdanta genitive names the action whose result is wanted:

- `युज् + ल्युट् + ङस् फल + अम्` is the latest addition's result;
- with `पूर्व + अम्`, the one before it;
- with an ordinal, that occurrence in chronological order.

The qualifier agrees with `फल` in case and number and may stand on either side:

```text
प्रथम + अम् युज् + ल्युट् + ङस् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
युज् + ल्युट् + ङस् फल + अम् प्रथम + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

An unqualified action noun matches its root family. Upasargas and sanādi
affixes make it exact: `युज् + णिच् + ल्युट् + ङस् फल + अम्` is the latest
causative addition, and `वि + युज् + णिच् + ल्युट्` keeps both. Ordering applies
after this filtering. A missing result is an error. Inside a procedure, an
ordinal on `फल` is still a history selector, not a parameter.

`कर्मन्` instead of `फल` selects the remembered action's objects, not its result:

```pvm
एक + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
युज् + ल्युट् + ङस् कर्मन् + अम् सूची + ङे दा + लोट् + सिप् ।
सूची + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

This stores the two inputs. Remembered objects combine with written ones in
written order (here `1 + 2 + 9 = 12`):

```pvm
एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।
युज् + ल्युट् + ङस् कर्मन् + अम् नवन् + शस् च युज् + णिच् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।
```

A missing action or participant relation is an error, and numeric actions
reject collection-valued participants.

## 7. Assignment and collection operations

Causative `स्था` with a locative stores a value. Later sentences read it by name:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + क्त्वा रहस्य + ङि स्था + णिच् + लोट् + सिप् ।
रहस्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

Name a value only when several sentences need it; otherwise use `फल`, `ततः` or a
prior action.

**Reserved words.** A cardinal such as `शत` cannot name a stored value
(`RESERVED_NUMERAL_NAME`). An operator word (`मूल`, `पद`, `परिधि`, `क्षेत्रफल`,
`वर्ग`, `घन`) is a number only with its operand; alone it is an ordinary name.

**Compound names.** Join the members with `-`: `पूर्व-सङ्ख्या + ङि` renders
पूर्वसङ्ख्यायाम्. The compound takes its last member's gender (2.4.26
परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः), as the Liṅgānuśāsana assigns it. A one-word name is
a single undeclared stem, whose ending never makes it feminine, so `पूर्व-सङ्ख्या`
and `पूर्वसङ्ख्या` are different names.

#### 7.0.1 Letting a name be a value

`स्थापय` says a thing is put somewhere. Where nothing is being put anywhere, say what the name is, or how it changes:

| Write | Read |
|---|---|
| `अङ्क + सुँ पञ्चन् + जस् भू + लोट् + तिप्` | अङ्कः पञ्च भवतु (also `असँ + लोट् + तिप्`, अस्तु) |
| `अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप्` | अङ्कम् एकेन वर्धय |
| `अङ्क + ङसिँ एक + अम् अप + णीञ् + लोट् + सिप्` | अङ्कात् एकम् अपनय |

`भवतु` sets and `भवेत्` tests (§9.5). The name comes first, unless the other word is a numeral. Often no name is needed:
`फल` is the last result, `ततः` hands it on, and a value phrase (§7.16) is worked out where it stands.

### 7.1 Membership

The member is nominative and the collection locative ("two is in the list"):

```pvm
यदि द्वि + औ सूची + ङि असँ + लट् + तस्
    तर्हि सत्य + अम् सदस्यता + ङि स्था + णिच् + लोट् + सिप्
    अन्यथा असत्य + अम् सदस्यता + ङि स्था + णिच् + लोट् + सिप् ।
```

A standalone existential is an assertion; put it under `यदि` or `यावत्` to branch
on it.

### 7.2 Quantified predicates

A genitive collection, a quantifier and a nominative member name test every
member. The member name is local to the predicate.

```pvm
# any: some member is greater than two
सूची + ङस् कश्चित् सदस्य + सुँ द्वि + भ्याम् अधिक + सुँ असँ + लट् + तिप् ।

# all: every member is greater than zero
सूची + ङस् एकैकः सदस्य + सुँ शून्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् ।
```

Both short-circuit. On an empty collection `कश्चित्` is `असत्यम्` and `एकैकः`
is `सत्यम्`. Like every form that visits members (§7.6.1, §7.13, §17), this one takes a
list, a `गण` group, or a kośa, whose members are its keys; the predicate must yield typed
`सत्य`. Use locative membership for one known value, a quantifier for a
condition, and distributive `प्रति` (§17) when each member needs an action. See
`examples/collections/quantified_predicates.pvm`.

### 7.3 Grouping by key

`वि + भजँ` with an accusative source and a unary key operation in the instrumental:

```pvm
सूची + अम् यु + टा वि + भजँ + लोट् + सिप् ।
```

With evenness `यु`, `[1, 2, 3, 4, 2]` gives `[1, 3]` then `[2, 4, 2]`: classes
in first-seen key order, members in source order. The result is a list of `वर्ग`
records with `कुञ्जी` (the typed key) and `सदस्यसूची` (its members, keeping the
source constraint). The key must be unary and succeed for every member; the
first failure reports its position. See `examples/collections/group_by.pvm`.

When the members are kośas or records (§7.10.2) and no operation has the name, the instrumental is a key they
all hold, as in sorting (§7.5): `वस्तु + अम् मूल्य + टा वि + भजँ + लोट् + सिप्` (`वस्तूनि मूल्येन विभज`) makes one
class for each price. A key some member lacks is an error naming that member.

### 7.4 Distinct members

`वि + शिषॢँ` keeps the first member of each typed-equality class:

```pvm
सूची + अम् वि + शिषॢँ + लोट् + सिप् ।
```

`[1, 2, 1, 3, 2]` gives `[1, 2, 3]`. The number `2` and the word `"2"` are
different. See `examples/collections/distinct.pvm`.

### 7.5 Sorting

`अनु + क्रमुँ + णिच्` sorts ascending and `प्रति + क्रमुँ + णिच्` descending:

```pvm
सूची + अम् अनु + क्रमुँ + णिच् + लोट् + सिप् ।
सूची + अम् प्रति + क्रमुँ + णिच् + लोट् + सिप् ।
```

The sort is stable and keeps duplicates and the member type. Members must all be
of one comparable kind: cardinals, ordinals, rationals, words or truth values.
Mixed or structured members are rejected. Rationals compare exactly.

To sort by another rule, name the means in the instrumental (1.4.42 साधकतमं
करणम्): `सूची + अम् बृहत्तर + टा अनु + क्रमुँ + णिच् + लोट् + सिप्`
(`सूचीं बृहत्तरेण अनुक्रमय`). The means is an operation or procedure taking two
members and answering, as a truth value, whether the first comes first. The sort
is a stable merge sort over members of any kind; a non-truth answer is an error
naming both members. See `examples/collections/order_by_procedure.pvm`.

When the members are kośas or records (§7.10.2), the instrumental may instead name
a key they all hold: `वस्तु + अम् मूल्य + टा अनु + क्रमुँ + णिच् + लोट् + सिप्`
(`वस्तूनि मूल्येन अनुक्रमय`, "arrange the things by price") orders them by their
values under मूल्य, ascending and stably, as a plain sort orders those values. A
registered procedure of that name takes precedence; a key some member lacks is
an error. Coordinated instrumentals are keys in order, each later one breaking
the ties of those before it: `वस्तु + अम् मूल्य + टा भार + टा च अनु + क्रमुँ + णिच्
+ लोट् + सिप्` (`वस्तूनि मूल्येन भारेण च अनुक्रमय`, by price, then by weight).

With `प्रति` in place of `अनु`, the order by a procedure or by keys is reversed
(`वस्तूनि मूल्येन प्रतिक्रमय`, dearest first). The reverse order is stable too:
members the procedure or keys do not separate keep their written order. See
`examples/collections/kosha_collection.pvm`.

**Reversal.** `प्रति + वृताँ + णिच्` ("turn back") returns the members in reverse
order and keeps the member type: `सूची + अम् प्रति + वृताँ + णिच् + लोट् + सिप्`
(`सूचीं प्रतिवर्तय`).

### 7.6 Map, filter, partition, fold

```pvm
# map: double every member
सूची + अम् एधँ + टा सम् + यु + लोट् + सिप् ।

# filter: keep members for which यु (evenness) is true
सूची + अम् यु + टा वि + वृजीँ + लोट् + थास् ।

# partition: both sides
सूची + अम् यु + टा प्रति + वि + भजँ + लोट् + सिप् ।
```

Partition returns one `द्विविभाग` record with `सत्यसूची` and `असत्यसूची`. Partition, too, may name a key the
members hold instead of an operation; its values must be truth values. Filter
and partition keep the source constraint; map infers a numeric or text
constraint when every result fits it. All accept lists and groups, reject a lone
scalar, and report the position where the callback failed. The loop names
`loop_element`, `loop_index` and `loop_result` do not leak.

**Procedure callbacks.** The callback may be a declared procedure, named in the
instrumental (`सूची + अम् लघु + टा वि + वृजीँ + लोट् + थास्`). Each member is
its parameter, and each call follows §11.5: it reads its caller's values, such as
a bound set before the action, and keeps what it assigns. A Dhātupāṭha operation
of the same name is preferred.

A fold (`सम् + क्षिपँ`) takes a two-parameter procedure, with the seed in the
dative. Each step passes the accumulator and then the member:

```pvm
योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
सञ्चित + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
सदस्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
सञ्चित + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ॥
सूची + अम् योग + टा शून्य + ङे सम् + क्षिपँ + लोट् + सिप् ।
```

A procedure with the wrong parameter count is an error naming both counts. Map,
filter, partition and grouping pass one member; a fold passes two.

Reading a field of the result (`विभाग + मतुप् + ङस् सत्यसूची + अम् ग्रहँ + श्ना +
लोट् + सिप्`) is itself a ग्रहण, so a later `ग्रहँ + ल्युट् + ङस् फल` is that
field's value. See `examples/collections/sort_and_partition.pvm`.

### 7.6.1 Selecting with यद् … तद्

A `यद्` clause says which members of a list are meant, and `तद्` in the main
clause takes them up:

```pvm
# print those in the list that are greater than five
सूची + ङि यद् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।
```

(`सूच्यां ये पञ्चभ्यः अधिकाः सन्ति तान् मुद्रय`.)

- **The list** stands in the locative or genitive singular, before or after `यद्`
  (2.3.41 यतश्च निर्धारणम्). A kośa may stand there too: the clause then selects the keys whose
  values fit (`मूल्यकोशे ये पञ्चभ्यः अधिकाः सन्ति तान् मुद्रय` prints the keys priced above five). A clause that
  names no collection has nothing to select from and is an error.
- **Plural** `यद् + जस् … असँ + लट् + झि … तद्` gives a list, empty if no member fits.
- **Singular** `यद् + सुँ … असँ + लट् + तिप् … तद्` gives the one member that fits; none
  or several is an error.
- **Agreement.** `तद्` takes the number and gender of its `यद्`, and whatever case its
  own clause needs.
- **Dual** `यद् + औ … असँ + लट् + तस् … तद् + औट्` gives the list of the two that fit.
- **Doubled** `यद् + सुँ यद् + सुँ … असँ + लट् + तिप् … तद् + अम् तद् + अम्` (यः यः … तं तम्) runs the main
  clause once for each member that fits, in turn (8.1.4 नित्यवीप्सयोः). Both pronouns are doubled, in the
  singular. It is a loop: `तिष्ठ` leaves it, and if no member fits nothing runs.
- **By a key.** A genitive `यद्` owns the subject of its clause, and the test is said of the value each member holds
  under that key: `वस्तु + ङि यद् + ङस् मूल्य + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप् तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।`
  (`वस्तुषु यस्य मूल्यं त्रिभिः समम् अस्ति तं मुद्रय`) prints the thing priced three. The verb agrees with the key word;
  a member without the key is an error.
- **Several tests** are joined by `च` after the first verb: `… असँ + लट् + झि च … असँ + लट् + झि तद् …`.
- The clause is made of comparisons of the §9 kind, and may stand in a branch. See
  [`relative_clause.pvm`](../examples/collections/relative_clause.pvm).

### 7.7 Concatenation

Coordinate the collections as accusatives of causative `सम् + युज्`:

```pvm
पूर्वसूची + अम् उत्तरसूची + अम् च सम् + युज् + णिच् + लोट् + सिप् ।
```

`सम्` gives the sense "join together", and the values decide what is joined:
lists are concatenated and numbers added (`द्वे त्रीन् च संयोजय` is 5), in both
backends. A list with a number is neither and fails with `NO_MATCHING_OPERATION`;
bare `युज्` only adds. At least two collections are required, and a scalar is not
wrapped. Member constraints are checked even for
empty lists. Every reference must resolve; an empty list is valid, a missing
name is not.

### 7.8 Counting

```pvm
सूची + अम् गण् + णिच् + लोट् + सिप् ।
```

(`सूचीं गणय`, "count the list".)

### 7.9 Slicing

A genitive whole, an ablative start and a `पर्यन्तम्` end, all inclusive and
one-based:

```pvm
सूची + ङस् द्वि + तीय + ङसिँ त्रि + तीय + शस् परि + अन्त + अम्
    अंश + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

(`सूच्याः द्वितीयात् तृतीयपर्यन्तम् अंशं गृहाण`.)

- **Bounds** may be named numbers (`आरम्भ + ङसिँ अन्तक्रम + शस् परि + अन्त +
  अम्`) or compound names (`उत्तर-आरम्भ + ङसिँ`, rendered उत्तरारम्भात् and, as an
  end, उत्तरारम्भपर्यन्तम्).
- **Bad bounds.** Unjoined non-numeral stems (`वाम + दक्षिण + ङसिँ`) fail with
  `UNKNOWN_RANGE_BOUNDARY`, and the offered fix joins them. Each bound must
  resolve to exactly one number.
- **Clipping.** A start below one or an end past the length is clipped, and an
  empty or reversed result is an empty list. Bounds outside the signed 32-bit
  range are an error.
- **Source.** It must be one collection; a scalar is an error.

### 7.10 Indexed retrieval

An ablative source and a locative position:

```pvm
सूची + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

Positions start at one. A named number (`क्रमाङ्क + ङि`) may replace the ordinal.
Unlike slicing, an out-of-range position is an error, not clipped. See
[`ordinal_index.pvm`](../examples/collections/ordinal_index.pvm).

#### 7.10.1 Indexed updates

These return a new list and never change the source. The list is genitive, the
position locative and any value accusative:

```pvm
# Replace position two.
क्रम + ङस् द्वि + तीय + ङि नवन् + शस्
स्था + णिच् + लोट् + सिप् ।

# Insert before position two.
क्रम + ङस् द्वि + तीय + ङि नवन् + शस्
नि + क्षिप् + लोट् + सिप् ।

# Remove position two.
क्रम + ङस् द्वि + तीय + ङि सदस्य + अम्
निस् + हृ + लोट् + सिप् ।

# Exchange positions one and three.
क्रम + ङस् प्रथम + ङि त्रि + तीय + ङि च
वि + नि + मे + लोट् + थास् ।
```

Replacement, removal and exchange accept `1..length`. Insertion accepts
`1..length + 1`, so it works on an empty list. Cardinal and ordinal positions are
both accepted, and member constraints are enforced. Exchange (`विनिमय`) takes
exactly two positions; equal positions return a copy. Store the new list under a
name to keep it.

`निस् + हृ` with an accusative list removes the last member. It returns a
`सूचीनिष्कासपरिणाम` record with `शेषसूची` and `निष्कासितमूल्य`:

```pvm
क्रम + अम् निस् + हृ + लोट् + सिप् ।
निष्कासन + मतुप् + ङस् शेषसूची + अम् ग्रहँ + श्ना + लोट् + सिप् ।
निष्कासन + मतुप् + ङस् निष्कासितमूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

An empty list fails. See
[`persistent_updates.pvm`](../examples/collections/persistent_updates.pvm).

#### 7.10.2 Kośas: values under word keys

A kośa keeps values under word keys, in the order the keys were first placed. The
bare noun `कोश` is an empty kośa, so it cannot name a stored value. A key stands
where a position stands in a list, so the frames of §7.10 and §7.10.1 serve:

```pvm
# Place values: the kośa genitive, the key locative, the value accusative.
कोश + ङस् राम + ङि दशन् + शस् स्था + णिच् + लोट् + सिप्
    ततः फल + ङस् लता + ङि पञ्चन् + शस् स्था + णिच् + क्त्वा मूल्य-कोश + ङि स्था + णिच् + लोट् + सिप् ।

# Take a value: the kośa ablative, the key locative.
मूल्य-कोश + ङसिँ लता + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

(`कोशस्य रामे दश स्थापय …`, `मूल्यकोशात् लतायां मूल्यं गृहाण`.) A key that names a
stored value is looked up by that value; any other word is the key itself. Placing
under an existing key replaces its value and returns a new kośa. A missing key is
an error that lists the keys present. A record held as a value, such as a
`वर्ग` class from grouping (§7.3), is read the same way, and so is a `मतुप्` record (§12.1): `गुण + मतुप् + ङसिँ परिमाण + ङि मूल्य + अम् ग्रहँ …` takes its परिमाण field, and the field may be named by a value. See [`kosha.pvm`](../examples/collections/kosha.pvm).

A kośa holds its keys, so the collection forms read it by key:

```pvm
मूल्यकोश + अम् गण् + णिच् + लोट् + सिप् ।                              # its number of entries (§7.8)
यदि लता + सुँ मूल्यकोश + ङि असँ + लट् + तिप् तर्हि …                       # is लता a key? (§7.1)
मूल्यकोश + ङस् पद + अम् प्रति पद + अम् मुद्र् + णिच् + लोट् + सिप् ।        # each key, in placing order (§17)
```

Inside the loop a value is read by its key: `मूल्यकोश + ङसिँ पद + ङि मूल्य + अम् ग्रहँ …`.

### 7.11 Taking out a member

```pvm
सूची + ङस् अन्तिम + अम् उद् + हृ + लोट् + सिप् ।
सूची + ङस् द्वि + तीय + अम् उद् + हृ + लोट् + सिप् ।
```

`अन्तिमम्` reads the last member and an ordinal the member at that place, without
changing the list. One selector is allowed, and an empty list or missing place is
an error. It renders `सूच्याः अन्तिमम् उद्धर`, with
the ह् → ध् assimilation of
[8.4.62](https://sanskritlibrary.org/grammatical/data/A.8.4.62.html), while the
source stays `उद् + हृ`.

### 7.12 Position of an item

The collection is the locative search domain, the item genitive and `स्थान` the
accusative result:

```pvm
सूची + ङि लक्ष्य + ङस् स्थान + अम् अनु + इष् + लोट् + सिप् ।
```

(`सूच्यां लक्ष्यस्य स्थानमन्विच्छ`.) The result is the first one-based position,
by typed equality. A missing item is an error.

### 7.12.1 Varṇas of a word

The word is the apādāna the varṇas are taken from (1.4.24 ध्रुवमपायेऽपादानम्),
and `वर्ण` is the karman:

```pvm
सीता + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ।
```

(`सीतायाः वर्णान् गृहाण`.) It returns a list of words, one per varṇa in order, with each consonant written
alone: `[स्, ई, त्, आ]`. A named word gives the varṇas of its value. Count,
reverse or compare the list with the list operations; anything but a word is an
error. See [`palindrome.pvm`](../examples/algorithms/palindrome.pvm).

`सम् + डुधाञ्` with one list joins its varṇas back into a word:

```pvm
पङ्क्ति + अम् सम् + डुधाञ् + लोट् + सिप् ।
```

(`पङ्क्तिं सन्धेहि`.) Saṃhitā is the varṇas' closest contiguity (1.4.109 परः
सन्निकर्षः संहिता), so no sandhi acts between them: `[आ, त्, ई, स्]` is आतीस्.
Every member must be one varṇa. With coordinated words (`रामम् अवतारं च
सन्धेहि`), the same verb joins whole words with sandhi. See
[`word_reverse.pvm`](../examples/algorithms/word_reverse.pvm).

`वि + भज्` divides a word at the varṇas named in the locative, the place of the
division (1.4.45 आधारोऽधिकरणम्):

```pvm
रामायण + अम् य् + ङि वि + भजँ + लोट् + सिप् ।
```

(`रामायणं य्-वर्णे विभज`.) It returns the parts as a list of words, `[रामा, अण]`. The
place is compared as varṇas, like `आदि`/`अन्त` (§7.12.3), and may be several varṇas.
An empty part, at either end or between adjacent occurrences, is left out, and a
word without the place is one part.

The place may instead be an ordinal, the varṇa where the second part begins:
`रामायण + अम् त्रि + तीय + ङि वि + भजँ + लोट् + सिप्` (`रामायणं तृतीये विभज`)
gives `[रा, मायण]`, so the first part is the word's first two varṇas. No varṇa is
consumed. The ordinal may be a procedure's `पूरण` parameter; a place at the first
varṇa or beyond the word is an error.

The place may also be `पद`, a saṃjñā (1.4.14 सुप्तिङन्तं पदम्), so it names the padas
and not its own varṇas (1.1.68): `पङ्क्ति + अम् पद + सुप् वि + भजँ + लोट् + सिप्`
(`पङ्क्तिं पदेषु विभज`) divides a line into the words written in it, at the spaces.
This is how the fields of a line read from a document (§8.2) are taken apart.

### 7.12.2 Pratyāhāras

A pratyāhāra is a saṃjñā (1.1.71 आदिरन्त्येन सहेता), so its name denotes the
varṇas it covers, not its own form (1.1.68 स्वं रूपं शब्दस्याशब्दसंज्ञा). Each short
vowel brings its long savarṇa (1.1.69 अणुदित्सवर्णस्य चाप्रत्ययः): `अच्` is the group
`अ आ इ ई उ ऊ ऋ ॠ ऌ ए ओ ऐ औ`. Any attested name works (`अच्`, `हल्`, `इक्`, `यण्`,
`झल्`, …). `अम्` is read as the pratyāhāra when it is a stem (`अम् + ङि`) and as the accusative ending after `+`. It cannot name a stored value (`RESERVED_PRATYAHARA_NAME`). Test a varṇa with locative
membership (§7.1):

```pvm
यदि सदस्य + सुँ अच् + ङि असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`यदि सदस्यः अचि अस्ति …`.) See
[`vowel_count.pvm`](../examples/algorithms/vowel_count.pvm).

### 7.12.3 Beginning and end of a word

`आदि` (beginning) and `अन्त` (end) are copular predicates beside a genitive word,
with the part as the nominative subject:

```pvm
यदि राम् + सुँ रामायण + ङस् आदि + सुँ असँ + लट् + तिप् तर्हि …
यदि यण + सुँ रामायण + ङस् अन्त + सुँ असँ + लट् + तिप् तर्हि …
```

(`यदि राम् रामायणस्य आदिः अस्ति …`.) Both words are compared as varṇas (§7.12.1),
so `राम्` begins रामायण but `राम` does not: रामायण continues with आ, not अ. The
predicate may also come first (`यदि रामायण + ङस् आदि + सुँ राम् + सुँ असँ …`): the
word itself, `आदि` or `अन्त` beside a genitive, makes it the predicate wherever it
stands. `आदि` or `अन्त` with no
genitive, or beside `सम`/`न्यून`/`अधिक`, is
an ordinary name. See [`word_boundary.pvm`](../examples/linguistic/word_boundary.pvm).

### 7.12.4 A part inside a word, and substitution

Locative membership (§7.1) with a word as the place asks whether the part occurs
anywhere in it (1.4.45 आधारोऽधिकरणम्):

```pvm
यदि यण + सुँ रामायण + ङि असँ + लट् + तिप् तर्हि …
```

(`यदि यणः रामायणे अस्ति …`.) Both are compared as varṇas, as in §7.12.3.

`आङ् + दिश्` enjoins an ādeśa the way the sūtras do: the word is the locative,
the part replaced (sthānin) is genitive (1.1.49 षष्ठी स्थानेयोगा), and the
substitute is the accusative karman:

```pvm
रामायण + ङि य् + ङस् व् + अम् आङ् + दिशँ + लोट् + सिप् ।
```

(`रामायणे यस्य वम् आदिश`.) It returns the new word, `रामावण`. Every occurrence is
replaced, left to right without overlap; the varṇas stay in saṃhitā, so no sandhi
acts at the seams. A word without the sthānin is returned unchanged.

### 7.13 Each member with its neighbours

To apply an action between every member and those after it (or before it, with
`पूर्व`), use the `तदुत्तर` compound:

```pvm
सूची + ङस् प्रत्येक + टाप् + अम्
सङ्ख्या + अम्
तद् + ङस् + लुक् - उत्तर + टाप् + भिस्
सङ्ख्या + भिस्
युज् + णिच् + लोट् + सिप् ।
```

(`सूच्याः प्रत्येकां सङ्ख्यां तदुत्तराभिः सङ्ख्याभिः योजय`.) `तदुत्तर` is the
written `तद् + ङस् + लुक् - उत्तर` compound, not a keyword. Plural `भिस्` takes
every following member and singular `टा` only the next one, which skips the last
member:

```pvm
दत्तसूची + ङस् प्रत्येक + टाप् + अम्
सङ्ख्या + अम्
तद् + ङस् + लुक् - उत्तर + टाप् + टा
सङ्ख्या + टा
युज् + णिच् + लोट् + सिप् ।
```

The selector and its noun agree in case, number and known gender, and both nouns
name the same member type. When the type is clear, the repeated noun may be
omitted:

```pvm
दत्तसूची + ङस् प्रत्येक + टाप् + अम् सङ्ख्या + अम्
तद् + ङस् + लुक् - उत्तर + टाप् + भिस्
युज् + णिच् + लोट् + सिप् ।
```

Any compatible action may replace `युज्`, and a `ततः` may continue each result.
See [`adjacent_addition.pvm`](../examples/collections/adjacent_addition.pvm) and
[`two_sum.pvm`](../examples/algorithms/two_sum.pvm).

### 7.14 Summing members

A genitive list and plural accusative `सङ्ख्या` sum its number members:

```text
सूची + ङस् सङ्ख्या + शस् युज् + णिच् + लोट् + सिप् ।
सूची + ङस् सङ्ख्या + शस् युज् + णिच् + क्त्वा मुद्र् + णिच् + लोट् + सिप् ।
```

Dual `सङ्ख्या + औट्` selects the two members of a pair. Members must be numbers,
the list is unchanged, and a derived member noun is not read as `सङ्ख्या`. See
`examples/collections/member_sum.pvm`.

### 7.15 When something is not there

Reading never invents a member. These fail with a code, in both backends, and
`अन्यथा` (§9.4) can catch them:

| Code | When |
|---|---|
| `NOT_A_COLLECTION` | a member-visiting form (§7.2, §7.6.1, §7.13, §17) over a value with no members |
| `EMPTY_LIST` | taking a member of an empty list, or reducing one from `प्रथमम्` |
| `POSITION_OUT_OF_RANGE` | the place is not in the list |
| `ITEM_NOT_FOUND` | the place of an item the list does not hold (§7.12) |
| `KEY_NOT_FOUND` | a kośa without that key |
| `MEMBER_TYPE` | a member the list's type does not allow |
| `MIXED_MEMBERS` | sorting members of different kinds |
| `SELECTION_COUNT` | a singular or dual `यद्` that fits another number |

Whole-list forms accept an empty list: sorting, reversing, mapping, filtering,
grouping and slicing give an empty list, and counting and summing give `शून्यम्`.
A word that names no stored value is itself the member (1.1.68).

### 7.16 Values inside a sentence

A noun phrase may name a value to be worked out, in any case of a sentence, so it need not be stored first:

| Phrase | Value |
|---|---|
| `सूची + ङस् प्रथम + सुँ सदस्य + सुँ` (सूच्याः प्रथमः सदस्यः) | the member at that place; `अन्तिम` is the last |
| `सूची + ङस् क्रम + ङि सदस्य + सुँ` (सूच्याः क्रमे सदस्यः) | the member at the place held by `क्रम`, or a kośa's value under that key |
| `द्वि + ओस् त्रि + आम् च योग + अम्` (द्वयोः त्रयाणां च योगम्) | the sum; `घात` is the product |
| `अङ्क + ङस् द्वि-गुण + अम्` (अङ्कस्य द्विगुणम्) | that many times the genitive |
| `सीमा + ङस् योग + अम्` (सीमायाः योगम्) | the sum of every member of one list, group or range; `घात` is their product |
| `सप्तन् + दशन् + आम् पञ्चन् + आम् च शेष + अम्` (सप्तदशानां पञ्चानां च शेषम्) | the remainder of the first divided by the second; `लब्धि` is the whole quotient |

```pvm
यदि सूची + ङस् प्रथम + सुँ सदस्य + सुँ सूची + ङस् अन्तिम + ङसिँ सदस्य + ङसिँ अधिक + सुँ असँ + लट् + तिप्
    तर्हि सूची + ङस् प्रथम + अम् सदस्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

- **When.** Phrases are worked out in the order written, just before their sentence; a loop's condition works them
  out again each time. They are not actions, so `फल` is unchanged.
- **Word order** is free when the sentence has one genitive; with more, keep the phrase together: genitive,
  selector, `सदस्य`. The genitive is singular unless it is a numeral.
- **Procedures.** With `कृ` the genitives are a procedure's objects, even for one named `योग` or `घात` (§11.3).

**Several placings.** One verb may place several objects, each beside its own place, with a closing `च`:

```pvm
एक + अम् वाम + ङि द्वि + औट् दक्षिण + ङि च स्था + णिच् + लोट् + सिप् ।
```

They are made in order, so an object that an earlier pair has just changed is an error (`PLACEMENT_ORDER`).

**In order: यथासङ्ख्यम्** (1.3.10 यथासङ्ख्यमनुदेशः समानाम्). The first object goes to the first place, the second to the second.
One object for several places is taken apart: a list or group into its members, a record into its values.

```pvm
एक + अम् द्वि + औट् च वाम + ङि दक्षिण + ङि च यथासङ्ख्यम् स्था + णिच् + लोट् + सिप् ।
दत्तसूची + अम् वाम + ङि दक्षिण + ङि च यथासङ्ख्यम् स्था + णिच् + लोट् + सिप् ।
```

Only equal numbers correspond (समानाम्), so anything else is `UNEQUAL_CORRESPONDENCE`.

### 7.17 Fractions: भिन्न

Fractions are written as two words, the way the kośa states them (Amarakośa: कला तु षोडशो भागः, पादस्तुरीयो भागः): an
ordinal names the part, agreeing with `भाग` or `अंश`, and a count before them is the number of parts. No compound is needed.
The mathematicians (Brahmagupta, Śrīdhara, Mahāvīra, Bhāskara's *Līlāvatī*) call the counted parts अंश and the part's
number हर.

| Write | Read | Value |
|---|---|---|
| `त्रि + तीय + सुँ भाग + सुँ`, `त्रि + तीय + सुँ अंश + सुँ` | तृतीयः भागः, तृतीयः अंशः | ⅓ |
| `चतुर् + थ + सुँ भाग + सुँ` | चतुर्थः भागः | ¼ |
| `त्रि + जस् चतुर् + थ + जस् भाग + जस्` | त्रयः चतुर्थाः भागाः | ¾ |
| `द्वि + औ त्रि + तीय + औ भाग + औ` | द्वौ तृतीयौ भागौ | ⅔ |
| `अर्ध + सुँ`, `पाद + सुँ` | अर्धम्, पादः | ½, ¼ |
| `सार्ध + द्वि + शस्`, `सपाद + एक + अम्`, `पादोन + त्रि + शस्` | सार्धद्वयम्, … | 2½, 1¼, 2¾ |
| `अङ्क + ङस् त्रि + तीय + अम् भाग + अम्` | अङ्कस्य तृतीयं भागम् | a third of अङ्क |
| `पञ्चन् + आम् चतुर् + आम् च भिन्न + अम्` | पञ्चानां चतुर्णां च भिन्नम् | 5 ÷ 4 exactly, एकम् पादः च |

- **Arithmetic.** With a fraction among them, `युज्`, `गुण`, `वि + युज्` and `वि + भज्` are exact. Between whole numbers `वि + भज्`
  still gives the whole quotient (§7.16 `लब्धि`); `भिन्न` keeps the rest as a fraction. A remainder (`शेष`, `शिष्`) is of whole
  numbers only.
- **Printing.** A result is said in the same words: अर्धम्, पादः, तृतीयः भागः, त्रयः चतुर्थाः भागाः. A whole number before it is
  joined with च: त्रीणि अर्धम् च (3½). A हर above ten is said as `अंशाः … हरः …`. A whole result is a plain number again.
- **Lists and order.** Fractions are numbers like any other: they may be list members, are summed, sorted (with whole
  numbers, exactly), compared, selected with यद् … तद्, and tested with भवेत्. एकम् अर्धम् is two members; a count before a
  part counts parts only from two (द्वौ तृतीयौ भागौ).
- **Names.** Only an ordinal makes भाग or अंश a part, so `पूर्व-भाग` and a bare `अंश` remain names; `अर्ध` and `पाद` are always
  ½ and ¼.
- **Gender.** भाग, अंश and पाद are masculine by the same Amarakośa verse (पादस्तुरीयो भागः स्यादंशभागौ तु वण्टके).

## 8. Input and validation

`ग्रह्` requests input; the declaration fixes the type:

| Input | Marker |
|---|---|
| text | none |
| number | `सङ्ख्या` in tṛtīyā |
| truth | `सत्य` in caturthī |
| one of several choices | each choice and `विकल्प` in caturthī |

```pvm
नाम + अम् ग्रह् + णिच् + लोट् + सिप् ।
निवेश + अम् सङ्ख्या + टा ग्रहँ + श्ना + लोट् + सिप् ।
अनुमत + अम् सत्य + ङे ग्रह् + णिच् + लोट् + सिप् ।
वर्ण + अम् लोहित + ङे नील + ङे विकल्प + ङे ग्रह् + णिच् + लोट् + सिप् ।
```

ASCII and Devanagari digits are accepted for numbers; `:cancel` cancels.
Untyped input is text even if it looks numeric (`००७` stays `००७`). Conflicting
markers are an error before the prompt. A choice list needs at least one choice,
and every choice must resolve. The program validates whatever the host returns,
so a host cannot bypass these checks. A wrong answer is `INVALID_INPUT`; input
that runs out is `INPUT_ENDED`.

A compiled program reads the same way: its `main` prompts on standard input, and a
host (or a test) can give the answers with `PaniniRuntime.supplyInput`.

### 8.1 Numeric range

Declare one inclusive range:

```pvm
एक + ङसिँ दशन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
```

Declared inside a procedure body, the range holds for that call only, from that
sentence on; the caller's range is unchanged.

Random choice and numeric input then use it without separate bound variables:

```pvm
सङ्ख्या + अम् चिञ् + श्नु + लोट् + सिप् ।
निवेश + अम् सङ्ख्या + टा ग्रहँ + श्ना + लोट् + सिप् ।
```

The range constrains numeric input only. Reversed bounds are an error. An
explicit bound must resolve to one number; only an omitted bound inherits the
range. To exclude values from a random choice, use the prior action
`वर्जयित्वा`:

```pvm
क्रम + अम् वृज् + णिच् + क्त्वा सङ्ख्या + अम् चिञ् + श्नु + लोट् + सिप् ।
क्रम + अम् वृज् + णिच् + क्त्वा चिञ् + क्त्वा चित + ङि स्था + णिच् + लोट् + सिप् ।
```

The second sentence chooses as a prior action and places the choice; the
exclusion still qualifies the choice it precedes, not a subtraction.

**A range is a list.** Wherever a list is read, a declared range gives its numbers in order, so a loop or a sum
needs no counter:

```pvm
एक + ङसिँ दशन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
सीमा + ङस् योग + अम् मुद्र् + णिच् + लोट् + सिप् ।
सीमा + ङस् एकैक + अम् सङ्ख्या + अम् ग्रह् + क्त्वा सङ्ख्या + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`सीमायाः योगं मुद्रय` prints पञ्चपञ्चाशत्.) A range of more than a million numbers is not taken apart.

### 8.2 Documents: लेख

A document is a text file beside the program, named by one word. `पठ्` reads it
and returns its lines as a list; `लिख्` writes into it (the document is the
locative, where the writing goes), and `अनु + लिख्` adds after its end:

```pvm
जन + अम् दत्त-लेख + ङि लिखँ + लोट् + सिप् ।            # replace its contents
लक्ष्मण + अम् दत्त-लेख + ङि अनु + लिखँ + लोट् + सिप् ।  # add a line at the end
दत्त-लेख + अम् पठँ + लोट् + सिप् ।                     # read its lines
```

(`जनान् दत्तलेखे लिख`, `लक्ष्मणं दत्तलेखे अनुलिख`, `दत्तलेखं पठ`.)

- **The name.** `दत्त-लेख` and `दत्त` both name the file `दत्त`, or `दत्त.txt`
  when there is no file of the bare name.
- **Only beside the program.** The interpreter looks in the folder of the file
  being run. A compiled program's `main` looks in the folder of the source file
  it was compiled from; a host that calls `execute` chooses the folder with
  `Documents.within`, or else the working directory is used. A name with a
  folder in it (`/`, `\`, `..`) is an error, so a program cannot read or write
  anywhere else.
- **What is written.** A list is written one member per line; any other value is
  one line. Failures are coded, and `अन्यथा` can catch them: `DOCUMENT_NOT_FOUND`,
  `DOCUMENT_UNREADABLE`, `DOCUMENT_UNWRITABLE`, and `DOCUMENT_NAME` for a name
  that is not one word.
- **Host control.** Reading and writing need the host's resource permissions, as
  input does. A host may answer a request where it stands with
  `ExecutionScope.requestAuthority`; the procedure or loop around the action then
  goes on. A refusal is a failure there. Without it the run ends and returns the request.

## 9. Conditionals

`यदि … तर्हि … अन्यथा`:

```pvm
यदि फल + सुँ रहस्य + टा सम + सुँ असँ + लट् + तिप्
तर्हि जय + अम् मुद्र् + लोट् + सिप्
अन्यथा पराजय + अम् मुद्र् + लोट् + सिप् ।
```

A branch may be a chain of actions; `अन्यथा` closes the `तर्हि` branch. A `ततः`
after the whole conditional continues with its result. Without `अन्यथा`, a
condition that fails runs no branch and the result is `असत्यम्`, the condition's
own value, in both backends.

```pvm
यदि अङ्क + सुँ दशन् + भ्यस् न्यून + सुँ असँ + लट् + तिप्
तर्हि अङ्क + अम् एक + अम् च युज् + णिच् + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप्
अन्यथा शून्य + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
```

Alternatives nest, and the chosen branch's result goes on to `ततः`:

```pvm
यदि फल + सुँ रहस्य + टा सम + सुँ असँ + लट् + तिप्
तर्हि फल + अम् एक + अम् च युज् + णिच् + लोट् + सिप्
अन्यथा यदि फल + सुँ रहस्य + ङसिँ न्यून + सुँ असँ + लट् + तिप्
तर्हि फल + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप्
अन्यथा फल + अम् एक + अम् च वि + युज् + णिच् + लोट् + सिप्
ततः मुद्र् + णिच् + लोट् + सिप् ।
```

A branch may end in another conditional that reads the branch's result through
`फल`. Only the selected branch runs.

```pvm
यदि प्रथमक्रम + सुँ द्वितीयक्रम + ङसिँ न्यून + सुँ असँ + लट् + तिप्
तर्हि प्रथममूल्य + अम् द्वितीयमूल्य + अम् च युज् + णिच् + लोट् + सिप्
    ततः यदि फल + सुँ लक्ष्य + टा सम + सुँ असँ + लट् + तिप्
    तर्हि प्रथमक्रम + अम् द्वितीयक्रम + अम् च मुद्र् + णिच् + लोट् + सिप्
    अन्यथा असत्य + सुँ
अन्यथा असत्य + सुँ ।
```

**Bare branch values.** A named referent gives its current value and an unbound
nominal is a word. Numerals and underived सत्य/असत्य keep their types. An
inflected standalone result must be nominative. A numeral's grammatical number
does not make a list: `द्वि + औ` is 2 and `त्रि + जस्` is 3. A bare cardinal takes
its agreeing nominative ending (द्वि → औ, त्रि → जस्), and a wrong low-cardinal
ending is rejected. See
[nominal_results.pvm](../examples/control_flow/nominal_results.pvm).

**Superlatives.** `न्यून + तमप्` is the least and `अधिक + तमप्` the greatest member
of a locative group (5.3.55 अतिशायने तमबिष्ठनौ, 2.3.41 यतश्च निर्धारणम्); the first
of equal members wins. The group is a plural locative (`उत्तर + सुप्`, "among the
following") or a collective singular (`सूची + ङि`). When the action also takes
that locative, as `अनु + इष्` does, one word serves as both:

```pvm
यदि उत्तर + सुप् न्यून + तमप् + सुँ सदस्य + ङसिँ न्यून + सुँ असँ + लट् + तिप्
तर्हि उत्तर + सुप् न्यून + तमप् + ङस् स्थान + अम् अनु + इष् + लोट् + सिप् ।
```

An empty group's superlative is लोप, and no comparison with it is true.

When the members are kośas, an instrumental just before the superlative names the key
they are compared by (the instrumental of respect, vārttika प्रकृत्यादिभ्य उपसङ्ख्यानम् on
2.3.18):

```pvm
वस्तु + ङि मूल्य + टा अधिक + तमप् + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`वस्तुनि मूल्येन अधिकतमं मुद्रय`, print the dearest thing.) Every member must hold the key.

### 9.1 Several actions in one branch

`अथ` is succession ("and then") and action-level `च` is coordination; neither
passes a result. Action-level `च` comes right after a finite verb; a `च` before
the verb joins nominal operands:

```pvm
यदि फल + सुँ लक्ष्य + टा सम + सुँ असँ + लट् + तिप्
तर्हि सत्य + अम् प्राप्त + ङि स्था + णिच् + लोट् + सिप्
    च प्रथमक्रम + अम् द्वितीयक्रम + अम् च मुद्र् + णिच् + क्त्वा
    स्था + लोट् + सिप्
अन्यथा असत्य + सुँ ।
```

The first `च` joins two actions; the second joins the two operands of printing.
`मुद्रयित्वा … तिष्ठ` prints before stopping. Once a control action runs, the
coordinated actions after it are skipped.

To guard several whole sentences, end the first consequent with `।` and begin
each further one with `तदा`. Any `अन्यथा` comes after the last `तदा`:

```pvm
यदि फल + सुँ लक्ष्य + टा सम + सुँ असँ + लट् + तिप्
तर्हि सत्य + अम् प्राप्त + ङि स्था + णिच् + लोट् + सिप् ।
तदा विजय + अम् मुद्र् + णिच् + लोट् + सिप् ।
अन्यथा पराजय + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

`तदा` attaches to the nearest preceding `यदि`, whatever the line breaks, and
keeps loop-local names in scope. After `अन्यथा` begins, a `तदा` no longer extends
the true branch.

### 9.1.1 Several sentences: अथ … इति

`अथ … । … । इति` makes whole sentences one, as the body of a loop, a branch or each member. Every sentence in
it ends with `।`, and blocks may stand inside blocks:

```pvm
यावत् अङ्क + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ
    अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
    अङ्क + अम् एक + अम् च युज् + णिच् + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
इति ।
```

The words are those that open and close a section of a work: `अथ` is glossed as opening a topic (अथेत्ययमधिकारार्थः), and
chapters close with `इति … अध्यायः`.

A `तिष्ठ` or a return leaves the rest of the block. See [block.pvm](../examples/control_flow/block.pvm).

### 9.2 Temporal conditions: यदा … तदा

`यदा … तदा` tests once, when reached, and neither waits nor repeats. It has no
`अन्यथा`. Further `तदा` sentences share the one test:

```pvm
यदा एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप्
तदा एक + अम् मुद्र् + णिच् + लोट् + सिप् ।
तदा द्वि + औट् मुद्र् + णिच् + लोट् + सिप् ।
```

After a result, `ततः यदा … तदा …` means "from that result, when this holds, do
this". See [yada_tada.pvm](../examples/control_flow/yada_tada.pvm).

### 9.3 Negated and conjoined conditions

`न` before the verb negates a `यदि` or `यावत्` condition:

```pvm
यावत् परिमाण + सुँ क्रमाङ्क + ङसिँ न्यून + सुँ न असँ + लट् + तिप्
तावत् वृत् + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।
```

To require several clauses, put `च` after each clause's finite verb except the
last. Clauses are tested left to right and the first false one ends the test, so
a later clause may rely on an earlier one:

```pvm
यदि एक + सुँ स्थान + ङसिँ न्यून + सुँ असँ + लट् + तिप् च
    अङ्क + सुँ पूर्वाङ्क + ङसिँ न्यून + सुँ असँ + लट् + तिप्
तर्हि स्थान + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

### 9.4 When an action fails: अन्यथा

A failing action normally stops the program. Without `यदि`, `अन्यथा` ("otherwise")
after an action gives what to do instead if that action fails: "take the second
member, otherwise print zero" (जनाद् द्वितीये मूल्यं गृहाण अन्यथा शून्यं मुद्रय).

```pvm
जन + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

If the first action succeeds, its result stands and the alternate does not run.
If it fails, the failure is set aside, the alternate runs in its place, and the
program goes on. Inside the alternate, `दोष` ("the fault") holds the reason for
the failure:

```pvm
जन + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् अन्यथा दोष + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

Several actions joined by `च` or `अथ` may stand before `अन्यथा`. A failure in any
of them sends the program to the alternate; what the earlier ones did stands (a
print is not taken back).

A loop body may be a fallback, so one failing member does not end the loop
(`जनस्य सदस्यं प्रति मूल्यकोशात् सदस्ये मूल्यं गृहाण अन्यथा शून्यं मुद्रय`):

```pvm
जन + ङस् सदस्य + अम् प्रति मूल्य-कोश + ङसिँ सदस्य + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

A sentence that no operation of its dhātu fits fails when it runs, so `अन्यथा`
catches it too. The compiler accepts it under `अन्यथा` and fails at the same
point; without `अन्यथा` it rejects the program before it runs.

`न चेत्` ("if not") marks the same fallback. Inside a `यदि … तर्हि` branch,
`अन्यथा` always belongs to the `यदि`, so there the fallback is written with `न चेत्`:

```pvm
यदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप्
तर्हि जन + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् न चेत् शून्य + अम् मुद्र् + णिच् + लोट् + सिप्
अन्यथा नव + शस् मुद्र् + णिच् + लोट् + सिप् ।
```

Only failures while the program runs are caught. A sentence the grammar or the
compiler rejects before running, such as the varṇas of a number, is still an
error. Both backends behave the same. See
[fallback.pvm](../examples/control_flow/fallback.pvm).

### 9.5 A program that tests itself: भवेत्

A comparison (`सम`, `न्यून`, `अधिक`) with `भू` or `असँ` in विधिलिङ् says what should hold (3.3.161):

```pvm
द्वि + ओस् त्रि + आम् च योग + सुँ पञ्चन् + भिस् सम + सुँ भू + लिङ् + तिप् ।
```

(`द्वयोः त्रयाणां च योगः पञ्चभिः समः भवेत्`.) Where it holds nothing happens; where it does not, the sentence fails
with `SHOULD_HOLD`, which `अन्यथा` may catch. `न` negates it.

**Running the checks: `--test`.** `--test file.pvm` or `--test directory` runs each program without showing what it
prints and reports how many checks held, or the first that did not. The command exits with 1 when any program fails.

### 9.6 Questions: कति, कः, के

A question asked of a list is answered by printing:

| Write | Read | Prints |
|---|---|---|
| `सूची + ङि किम् + डति + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि ।` | सूच्यां कति पञ्चभ्यः अधिकाः सन्ति | how many fit |
| `सूची + ङि किम् + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् ।` | सूच्यां कः पञ्चभ्यः न्यूनः अस्ति | the one member that fits |
| `सूची + ङि किम् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि ।` | सूच्यां के पञ्चभ्यः अधिकाः सन्ति | the list of those that fit |

कति is किम् + डति (5.2.41 किमः सङ्ख्यापरिमाणे डति च). By 1.1.25 डति च it is a षट्, so 7.1.22 षड्भ्यो लुक् drops
जस् and शस्. Each question is the यद् … तद् selection (§17) with its तद् counted or printed, so `कः` fails unless
exactly one member fits.

A declared range is a list (§8.1), so questions are asked of it too: `सीमा + ङि किम् + डति + जस् सप्तन् + भ्यस् अधिक + जस्
असँ + लट् + झि ।` counts the numbers in the range above seven.

A kośa (§7.10) is asked by the values placed under its keys and answered with the keys: after placing दश under राम and
पञ्च under लता, `मूल्य-कोश + ङि किम् + सुँ षष् + भ्यस् अधिक + सुँ असँ + लट् + तिप् ।` (मूल्यकोशे कः षड्भ्यः अधिकः अस्ति)
prints राम. Every यद् … तद् selection over a kośa reads it this way.

## 10. Repetition and loops

A failure stops the active repetition or loop; nothing is retried silently.

### 10.1 Fixed repetition

`कृत्वसुच्` gives a count from 0 to 2,147,483,647:

```pvm
पञ्चन् + कृत्वसुच् प्रयत्न + टा डुकृञ् + उ + लोट् + सिप् ।
```

It repeats its own action or chain, not an enclosing branch or loop.

`पुनः` ("again") repeats a compatible action that has already run, meaning the
same dhātu, upasargas and sanādi affixes. It runs once and is not a count of two.
Without such an earlier action it is an error. Before a chain, it repeats the
whole chain:

```pvm
शून्य + अम् गणना + ङि स्था + णिच् + लोट् + सिप् ।
गणना + अम् एक + अम् च युज् + णिच् + क्त्वा गणना + ङि स्था + णिच् + लोट् + सिप् ।
पुनः गणना + अम् एक + अम् च युज् + णिच् + क्त्वा गणना + ङि स्था + णिच् + लोट् + सिप् ।
```

`गणना` ends at two. `पुनः` cannot be combined with a count or repeated on one
action; for any count, use `कृत्वसुच्`. See
[punah.pvm](../examples/control_flow/punah.pvm).

### 10.2 Condition-controlled loop

`यावत् … तावत्` repeats while the condition holds. A preceding `कृत्वसुच्` bounds
it, and `अन्यथा` runs only if every attempt is used up:

```pvm
पञ्चन् + कृत्वसुच्
यावत् विजय + सुँ न भू + लट् + तिप्
तावत् प्रयत्न + टा डुकृञ् + उ + लोट् + सिप्
अन्यथा प्रयत्न + आम् समाप्ति + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

The loop publishes a `परिणाम` record (§12.3) with `अवस्था` (`विजय` or `समाप्ति`)
and `प्रयत्न-सङ्ख्या` (completed iterations).

## 11. Reusable kriyās

### 11.1 Definition and call

A `नाम प्रक्रिया … अस्ति` header opens a procedure; `॥` ends its body. Call it in
the instrumental with `कृ`:

```pvm
प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
निवेश + अम् सङ्ख्या + टा ग्रहँ + श्ना + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ॥

प्रयत्न + टा डुकृञ् + उ + लोट् + सिप् ।
```

- **The name.** It is nominative singular (neuter `गण + सुँ`, not `गण + अम्`).
  `नाम` is the only way to declare a procedure; `इति` is rejected in a header.
- **Action-noun names.** These keep `ल्युट्` in both the header and the call:
  `गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप्` and
  `गण + ल्युट् + टा डुकृञ् + उ + लोट् + सिप्`. Ordinary nouns take no `ल्युट्`.
- **One procedure per call.** A call names one procedure (`टा`), with an optional
  genitive singular domain. Dual and plural procedure references are rejected.
- **Line breaks.** Statements may span lines, because sentences end at their
  delimiters.

**Declared result.** The header may state what the procedure produces:

```pvm
परीक्षण + सुँ नाम प्रक्रिया + सुँ सङ्ख्या + अम् जन् + णिच् + लट् + तिप् ।
एक + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥
```

("The procedure परीक्षण produces a number.")

- **The verb.** It is causative Divādi `जनीँ` (`जनयति`); `जन्` and `जनीँ` are both
  accepted. An explicit vikaraṇa must be `शप्`, not the base root's `श्यन्`
  ([3.1.68](https://ashtadhyayi.github.io/suutra/3.1/3.1.68/)).
- **The result type.** It is `सङ्ख्या`, `शब्द`, `सूची` or a declared schema. A
  result of another type fails the call.
- **A contract only.** The header neither runs nor returns anything. See
  [typed_procedure_header.pvm](../examples/control_flow/typed_procedure_header.pvm).

#### 11.1.1 Returning early

`फल + सुँ … असँ + लट् + तिप्` ("the result is …") ends the current call with that
value:

```pvm
गणन + सुँ नाम प्रक्रिया + सुँ सङ्ख्या + अम् जन् + णिच् + लट् + तिप् ।
फल + सुँ प्रथम + टाप् + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ॥
द्वि + औट् गणन + टा डुकृञ् + उ + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

- **Scope.** A return leaves branches and loops, skips the rest of the body, and
  still meets the declared result type.
- **Not a return.** The future tense and an assignment to a name `परिणाम` are not
  returns, and outside a procedure the sentence is only a statement.
- **No output.** Returning prints nothing.
- **Shadowing.** A local parameter named फल hides the result role; a caller's
  parameter does not.
- **Without a return,** the body's last value is the result. See
  [procedure_return.pvm](../examples/control_flow/procedure_return.pvm).

### 11.2 Parameters

Parameters are slots owned by the call. Assigning to one does not touch a
caller's value of the same name, and named and positional references share the
slot. A call needs exactly the declared or inferred number of arguments, and a
list is one argument. Member selectors, history selectors, the locative position
of an indexed update, and procedure names create no slots.

#### 11.2.1 Typed participant phrases

Ordinals agreeing with type nouns infer the inputs:

```pvm
परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् मुद्र् + णिच् + लोट् + सिप् ।
फल + सुँ प्रथम + सुँ शब्द + सुँ असँ + लट् + तिप् ॥
राम + अम् द्वि + औट् च परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

- **Counting.** Ordinals count within each type, so a word and a number may come
  in either order, while two numbers keep their order. Referring to the second
  number reserves two numeric slots.
- **Binding.** It follows the actual value types: numeric-looking text is text,
  and a list is one input.
- **Agreement.** Case, singular number and known gender must agree. Competing
  heads are rejected, not resolved by proximity.
- **Phrase boundaries.** Repeated `च` marks them, each phrase giving one operand:

```pvm
योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ॥
द्वि + औट् त्रि + शस् च योग + टा डुकृञ् + उ + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

- **Ordinal forms.** Productive ordinals keep their written derivation
  (`द्वि + तीय + टाप्`, `प्रथ् + अमच् + टाप्`); `टाप्` adds feminine morphology, not
  an input. A combination the derivation engine does not license is rejected.
- **No mixing.** Do not combine inferred and declared parameters in one procedure.

See `examples/control_flow/coordinated_typed_inputs.pvm` and
[typed_ordinal_participants.pvm](../examples/control_flow/typed_ordinal_participants.pvm).

#### 11.2.2 Declared parameters

Declarations open the body and are not executed:

```pvm
योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
वाम + अम् दक्षिण + अम् च युज् + णिच् + लोट् + सिप् ॥
```

- **Types.** They are `सङ्ख्या`, `शब्द`, `सूची`, `पूरण` (an ordinal) and `सीमा`
  (a range), or a schema for the result. A `पूरण` parameter takes `द्वितीयम्`
  but not `द्वे`.
  Every argument is checked before the body runs, by its value and not its
  spelling; a scalar never becomes a list.
- **Uniqueness.** Parameter names must be unique, and there is at most one result.
- **Underived nouns.** `मान`, `परिणाम` and the type nouns mean this only when
  underived and singular, so `सङ्ख्या + त्व` declares nothing.
- **List parameters.** One can be the genitive whole of a member sum
  (`मान + ङस् सङ्ख्या + शस् युज् + णिच् + लोट् + सिप्`). `समवाय` is an ordinary
  name, not "all arguments".

**Defaults.** An input may say what it is when a call leaves it unsaid (2.3.37, the locative absolute):

```pvm
मूल्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
मूल्य + ङि अनुक्त + ङि मूल्य + सुँ दशन् + जस् असँ + लट् + तिप् ।
```

(`मूल्ये अनुक्ते मूल्यं दश अस्ति`.) A positional call may leave out inputs at the end of the list, a named call any.

**A procedure as an input.** A word denotes itself (1.1.68), so a `शब्द` input may hold a procedure's name, and `कृ` with
that input in the instrumental does it:

```pvm
प्रयोग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
विधि + सुँ नाम मान + सुँ शब्द + सुँ असँ + लट् + तिप् ।
पञ्चन् + शस् विधि + टा डुकृञ् + उ + लोट् + सिप् ॥

विधि + ङि गणन + अम् प्रयोग + टा डुकृञ् + उ + लोट् + सिप् ।
```

A collection action takes it too: `सूची + अम् विधि + टा अनु + क्रमुँ + णिच् + …` orders by the procedure `विधि` names (§7.6).

### 11.3 Positional and named calls

Positional arguments bind in declaration order:

```pvm
द्वि + औट् त्रि + शस् च योजन + टा डुकृञ् + उ + लोट् + सिप् ।
```

`प्रथम`, `द्वितीय` and so on also select positions, unless a parameter with that
name is declared.

**Genitive objects.** The procedure may also be the thing done, with what it is
done to in the genitive (2.3.65 कर्तृकर्मणोः कृति):

```pvm
द्वि + ओस् त्रि + आम् च योजन + अम् डुकृञ् + उ + लोट् + सिप् ।
```

(`द्वयोः त्रयाणां च योजनं कुरु`.) These bind in declaration order, like positional
arguments. A genitive that names a declared domain (§11.5) is the domain, wherever
it stands, and not an object.

Named arguments put the slot in the locative, followed by its accusative value
("three in the right-hand slot"):

```pvm
दक्षिण + ङि त्रि + शस्
वाम + ङि द्वि + औट्
योजन + टा डुकृञ् + उ + लोट् + सिप् ।
```

Pairs may come in any order. A call is wholly positional or wholly named. With a
single slot and value, their order is free. Unknown, duplicate, missing, mixed
and mistyped arguments get source-located diagnostics with the same code in the
validator, interpreter and compiler.

### 11.4 Scope and nested calls

- **No parameters.** The procedure is a named part of its caller: what it sets
  belongs to the caller, so one called at top level can create program names.
- **With parameters.** A call gets its own environment. It sees everything its
  caller sees.
  - **Program state.** A value set at top level before the call changes for the
    caller too when the call assigns it, so procedures can act on shared state
    (`two_counter_machine.pvm`).
  - **Values first set inside the call** belong to it. They vanish on return, and
    nested or recursive calls cannot overwrite them. Pass them back as the result
    (`फल`).

Recursion therefore keeps working values per level. Output and other effects are
not undone, and the interpreter and compiler apply the same rule.

Recursion has no depth bound in the language. A call chain that exhausts the host
stack fails with `ACTION_FAILED` in both backends instead of crashing, and an
embedder may cap the depth of active calls with `ExecutionLimits(maxCallDepth = n)`.

`अन्तरङ्गा` makes a definition file-private:

```pvm
गण + ल्युट् + सुँ नाम अन्तरङ्ग + टाप् + सुँ प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + अम् द्वि + औट् च गुण + णिच् + लोट् + सिप् ॥
```

### 11.5 Domains and overloads

An अधिकार governs the following definitions, or a definition names its domain:

```pvm
गणित + सुँ इति अधिकार + सुँ ।

गणित + ङस् योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
...
```

Typed overloads are chosen by अन्तरतम compatibility, with `अपवाद`, `अन्तरङ्ग` and
`नित्य` affecting precedence. A `क्त`-derived name implies no memoization; every
call runs its body.

## 12. Structured values

### 12.1 मतुप् records

Each field is a copular assertion: the possessor in ṣaṣṭhī, the field and its
value in the nominative. Assertions about one possessor form one record:

```pvm
गुण + मतुप् + ङस् मूल्य + सुँ दशन् + जस् असँ + लट् + तिप् ।
गुण + मतुप् + ङस् परिमाण + सुँ पञ्चन् + जस् असँ + लट् + तिप् ।
```

(`गुणवतः मूल्यं दश अस्ति। गुणवतः परिमाणं पञ्च अस्ति।`) Read a field as the
accusative object of `ग्रह्`; genitives may nest:

```pvm
गुण + मतुप् + ङस् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

The possessor (`गुण + मतुप्`) also names the record as a value, a kośa of its
fields (§7.10.2): it can be counted, asked for a field, iterated over its field
names, and read by a field held in a name.

### 12.2 Result schemas

A schema lists its fields as the plural `क्षेत्र` of a genitive schema name:

```pvm
अवस्था + सुँ प्रयत्न-सङ्ख्या + सुँ च अनुमानपरिणाम + ङस् क्षेत्र + जस् असँ + लट् + झि ।
```

(`अवस्था प्रयत्नसङ्ख्या च अनुमानपरिणामस्य क्षेत्राणि सन्ति।`) A procedure declares
it as its result:

```pvm
अनुमान + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
परिणाम + सुँ अनुमानपरिणाम + सुँ असँ + लट् + तिप् ।
...
```

The returned record must have the schema's name and exactly its fields, in any
order, and must be produced by the call itself. A derived schema name keeps its
full identity and needs its own declaration.

### 12.3 The loop result

```pvm
परिणाम + मतुप् + ङस् अवस्था + अम् ग्रहँ + श्ना + लोट् + सिप् ।
परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

## 13. Multi-file projects

Evaluating an entry file registers the definitions of every `.pvm` file beneath
its directory first. Top-level sentences in those other files do not run.

```text
my-project/
├── ganita.pvm       # public and अन्तरङ्ग definitions
└── mukhya.pvm       # entry point
```

Public definitions are shared; `अन्तरङ्गा` ones serve only calls from their own
file. A file is used without being named, when the entry file names one of its
procedures. To say where a procedure comes from, bring it from its file, the
file in the ablative (1.4.24 ध्रुवमपायेऽपादानम्) and the procedures in the
accusative:

```pvm
गणित + ङसिँ योजन + अम् आङ् + णीञ् + लोट् + सिप् ।
```

(`गणितात् योजनम् आनय`.) `गणित` names `गणित.pvm`, or in Latin letters
`ganita.pvm` or `ganita_lib.pvm`. The import runs nothing. It decides which
file's procedure a name calls when two files have one of that name (without
it the call is ambiguous), and a file or procedure that is not there is
`IMPORT_NOT_FOUND` before anything runs. The compiler checks a module's
imports the same way. An entry-file `अपवाद` can override a library default. Examples:
[multifile](../projects/multifile/), [private scope](../projects/private_scope/),
[adhikāra domain](../projects/adhikara_domain/),
[taddhita inheritance](../projects/taddhita_inheritance/).

**The standard library.** An import whose file the project does not have is looked for among the files that ship
with PVM, so a program run on its own can use them too. A project file of the same name comes first.

| File | Procedures |
|---|---|
| `गणित` (`ganita.pvm`) | `द्विगुण` (a number taken twice), `मध्यमान` (the mean of two), `अन्तर` (the first less the second), `वर्गयोग` (the sum of their squares) |
| `सूची` (`suci.pvm`) | `समसदस्य` (the even members), `द्विगुणित` (every member taken twice), `विविक्त` (each member once) |

```pvm
गणित + ङसिँ मध्यमान + अम् आङ् + णीञ् + लोट् + सिप् ।
चतुर् + शस् अष्टन् + शस् च मध्यमान + टा डुकृञ् + उ + लोट् + सिप् ।
```

(The mean of four and eight, षट्.) The files are ordinary PVM, under
`execution/src/main/resources/pvm-stdlib/`; the compiler compiles them into a module that imports them.

## 14. Running programs

```sh
./gradlew :cli:installDist
./cli/build/install/cli/bin/cli --eval path/to/mukhya.pvm
./cli/build/install/cli/bin/cli --compile path/to/mukhya.pvm ProgramName
./cli/build/install/cli/bin/cli --render-readable path/to/mukhya.pvm
```

On Windows:

```powershell
.\gradlew.bat :cli:installDist
.\cli\build\install\cli\bin\cli.bat --eval projects\number-guessing-game\number_guessing_game.pvm
```

Rerun `:cli:installDist` after source changes; `:cli:run` uses the current build
but does not refresh the installed launcher.
`installDist` also trains the launcher's ahead-of-time cache (`lib/pvm.aot`) on one example program, so later runs
start with the classes and methods that run needed, about a fifth faster. `--test file.pvm|directory` runs the
`भवेत्` checks of programs (§9.5).

**Tracing.** `--trace file.pvm` runs the program and shows each step as it happens: the operation the sentence
chose, its value, and the engine's account of it, including the kāraka sūtras that assigned each role (1.4.49 कर्तुरीप्सिततमं
कर्म, 2.3.2 कर्मणि द्वितीया, …). Use it to see why a sentence did what it did.

**Errors point to this guide.** A coded error that this guide explains is followed by a line naming its section, such
as `(SHOULD_HOLD: docs/pvm-language-guide.md §9.5)`. Where the fix is mechanical, the message itself gives the form to
write (`Write दशन् + शस्.`).

Running or compiling a program prints its coded warnings, such as
`UNREACHABLE_STATEMENT` (§15), on the error stream with file, line and column. A
warning never stops a program or changes its output.

`--render-readable` writes the `.txt` beside each source and warns about any noun
whose gender has no source: no lexicon entry, no Liṅgānuśāsana sūtra (reached
through a stated or derived formation, such as योग from युज् + घञ् by 3.3.18), no
gaṇa whose sūtra states a gender (कोश in अर्धर्चादि, 2.4.31), and no Uṇādi
citation. Such a noun is declined as masculine by default, so its rendering may
be wrong; the warning names the lexicon entry that is missing. An undeclared
ā-final stem is left as written instead. An adjective used as a name (a क्त
participle such as दत्त, or a मतुप् derivative) takes the gender of what it
qualifies, which the program does not state, so it is reported too. Write a compound
name with a hyphen (`भुज-वर्ग`) to take its final member's gender (2.4.26).

Sūtra-grantha output has its own workflow:

```sh
./cli/build/install/cli/bin/cli --emit-grantha path/to/mukhya.pvm path/to/mukhya.sutra
./cli/build/install/cli/bin/cli --check-grantha path/to/mukhya.sutra
./cli/build/install/cli/bin/cli --grantha path/to/mukhya.sutra
```

`--emit-grantha` compiles every line without running it. A later line's
reference to an earlier result keeps that operation's symbolic type rather than
a placeholder value.

The REPL takes one utterance at a time; put definitions and loops in a file.

## 15. IDEA plugin

The plugin provides highlighting, run actions and live diagnostics, including:

- duplicate parameter or result declarations;
- unknown, missing or duplicate named arguments;
- arity and type mismatches;
- incompatible pipeline stages;
- missing result schemas;
- an action that can never run (warning `UNREACHABLE_STATEMENT`): one that follows a
  procedure result, `तिष्ठ` in a loop or a top-level `विरम`, or a condition both of
  whose branches leave. It is not reported where leaving depends on the caller or
  on a loop running;
- a procedure that declares a result but ends in a `यदि` without `अन्यथा` (warning
  `RESULT_MAY_BE_MISSING`);
- an `अन्यथा यदि` that repeats a test already made above it (warning
  `REPEATED_CONDITION`);
- a name read before the sentence that sets it (warning `READ_BEFORE_SET`); until
  then the word stands for itself (1.1.68 स्वं रूपं शब्दस्य);
- a `ततः` action that cannot take a result before it, in any branch (warning
  `PIPELINE_TYPE_MISMATCH`);
- a procedure that returns a literal of another type than it declares (warning
  `RESULT_TYPE_MISMATCH`).

After prefixes and `+` (`अनु + `), completion offers first the roots taught with
exactly those prefixes, each with the form it is written in (`अनु + क्रमुँ + णिच्`).

It also offers quick fixes:

- a finished numeral before `+` becomes its stem (`पञ्च + शस्` → `पञ्चन् + शस्`);
- a `क्रिया + ल्युट् + ङस् फल + अम्` lookup right after `ततः` becomes direct
  assignment (§6.2).

### 15.1 Other editors

`cli --lsp` is a language server over standard input and output. An editor that speaks the Language Server Protocol
(VS Code, Neovim, Helix, Emacs, Zed) gets the plugin's checks as diagnostics, each with its code and guide section, and
completion of roots, upasargas and the file's procedures. After typed prefixes the roots taught with them come first,
as in the plugin. Point the editor's generic LSP client at the installed launcher with the argument `--lsp` for
`*.pvm` files.

## 16. Common errors

| Symptom | Fix |
|---|---|
| `no viable alternative at input '।यदि'` | Remove the danda before a `यदि` that continues the sentence. |
| A danda between pipeline stages | Keep `ततः` stages in one sentence; put the danda after the last. |
| A kriyā body runs as top-level code | End the body's last sentence with `॥`. |
| Wrong number or type of arguments | Compare the call with the `… नाम मान …` declarations; in a named call each locative slot is followed by its value. |
| A structured result is rejected | Declare the schema first (`…स्य क्षेत्राणि सन्ति`) and return exactly its fields. |
| An ambiguous role | More than one complete assignment fits, or the analysis budget ran out. Choose an unambiguous ending or name. |
| `UNUSED_LOCATIVE` | Printing was given a place it cannot use (`दत्ते रिक्ते … मुद्रय`); state a condition with `यदि`. |
| `STATEMENT_ONLY` | A sentence only states something (`अङ्कः षड्भिः समः अस्ति`); test it with `यदि`. |
| `TADA_WITHOUT_YADI` | A `तदा` follows no `यदि`. After a loop it is outside the loop. |
| `SANADI_VIKARANA` | A gaṇa vikaraṇa stands after a sanādi affix (`युज् + णिच् + श्ना`). Such a stem takes only शप्, or यक् in the passive (3.1.32); drop it. |
| `UNCHANGING_LOOP` | A warning: a `यावत् … तावत्` loop whose body names nothing its condition reads and has no bound or exit never stops by itself. Change a word the condition reads, or add a bound or `तिष्ठ`. |
| `FUTURE_STATEMENT` | A sentence in लुट् or लृट् states what will be and runs nothing (§6.3). Command with लोट् or लिङ्, recall with a past lakāra, or try with लृङ् (§19.5). |
| `RESERVED_NUMERAL_NAME` | A cardinal was used as a name; choose another (§7). |
| `धातोः पदविरोधः` | The ending contradicts the root's pada: an ātmanepada root such as `विदँ` (compare) takes `थास्`, not `सिप्`. An upasarga can fix the pada (1.3.17–1.3.85): `वि + रमुँ` takes `सिप्` by 1.3.83 (व्याङ्परिभ्यो रमः), and `नि + विशँ` takes ātmanepada by 1.3.17 (नेर्विशः). Where the sūtra turns on the verb having an object, the clause decides: `उप + रमुँ` with an object takes parasmaipada (1.3.84 उपाच्च) and either pada without one (1.3.85); `सम् + गमॢँ` is ātmanepada without an object (1.3.29); `आङ् + यमँ`, `उद्`/`वि + तपँ` and `उप + ष्ठा` are ātmanepada without one (1.3.25–1.3.28) and take either with one, since a limb as object or praise by mantra is a meaning. Where the sūtra depends on meaning alone (1.3.20 आङो दोऽनास्यविहरणे, 1.3.24), both padas are accepted. |
| `… needs approval for …` in a compiled program | The action's effects are not granted. A host that approves them widens `PaniniRuntime.grantedEffects`, as the interpreter's scope does. |
| `PROGRAM_NOT_FOUND`, `PROGRAM_UNREADABLE`, `PROJECT_TOO_LARGE` | The `.pvm` file or its folder cannot be read. An error in another file of the folder starts with that file's name. |
| `SHOULD_HOLD` | A `भवेत्` statement does not hold (§9.5). |
| `PRECONDITION`, `POSTCONDITION` | A procedure's first or last `भवेत्` does not hold: the call did not give what it needs, or the result is not what was promised (§19.2). |
| `DEFERRED_WITHOUT_PLACE`, `UNREAD_DEFERRED` | A kṛtya sentence names no locative place, or (a warning) nothing later reads its place, so it never runs (§19.3). |
| `PARTICLE_WITHOUT_OPERATION` | `इव` reads as no operation (§19.4). |
| `TRIAL_OUTPUT` | A लृङ् trial prints; print its फल afterwards (§19.5). |
| `UNSETTLED` | A यङ् call still changed its result after 1000 applications (§19.6). |
| `UNIT_MISMATCH` | Quantities of two measures are joined or taken apart (§19.11). |
| `UNIT_CONVERSION` | A quantity is led into a measure no declared ratio reaches, or the name has no measure (§19.11). |
| `COMPARATIVE_OF_TWO` | `तरप्` or `ईयसुन्` is said of more than two; use `तमप्` (§19.12). |
| `PROHIBITED` | A sentence made true what `मा` forbids (§19.14). |
| `IMPORT_NOT_FOUND` | An import names a file the project does not have, or a procedure that file does not declare; a program run on its own has nothing to import from (§13). |
| `… इत्यस्य एतादृशः प्रयोगः न उपदिष्टः` | The root has no operation with these prefixes or sanādi affixes; the message lists the forms it has (`अनु + क्रमुँ + णिच्`, …). |
| Output appears after an input prompt | Use the installed launcher; Gradle buffers stdin. |

### 16.1 Compatibility forms

These older forms are still accepted; new source should use the right-hand column.

| Goal | Older form | Preferred form |
|---|---|---|
| Order reusable actions | `पूर्वस्य परस्य एका कुरु` | Instrumental action nouns with `ततः` (§6.2) |
| Keep a result | `… ततः फल + अम् X + ङि स्था + णिच् …` | Prior action, then `X + ङि स्था + णिच् …` (§6.3) |
| Membership | Accusative collection, instrumental member | Locative collection, nominative member (§7.1) |
| Join collections | `सृज्` with a dative second collection | `सम् + युज्` with coordinated accusatives (§7.7) |
| Slice | `भज्` with instrumental start and dative end | Genitive whole, ablative start, `पर्यन्तम्` end (§7.9) |
| Last member | Accusative collection frame | Genitive whole with `अन्तिमम्` (§7.11) |
| Declare a procedure | Bare `… + ल्युट् + सुँ ।` (migration tools only) | `नाम प्रक्रिया … अस्ति` (§11.1) |
| Name an argument | Ṣaṣṭhī label | Locative slot with accusative value (§11.3) |

### 16.2 Retired forms

These forms are no longer accepted. Each is a coded error, and the editor offers the fix.

| Goal | Retired form | Write instead | Error |
|---|---|---|---|
| Exit the nearest loop | `वि + स्था + लोट् + सिप्` | `स्था + लोट् + सिप्` (§17) | `RETIRED_LOOP_EXIT` |
| Member with position | `सूची + ङस् सदस्य + अम् क्रम + अम् प्रति` | `सूची + ङस् एकैक + अम् सदस्य + अम् तद् + ङस् क्रम + अम् च ग्रह् + क्त्वा` (§17) | `RETIRED_INDEXED_PRATI` |

## 17. Collection iteration

Distributive `प्रति` runs the body once per member:

```pvm
एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।
सूची + ङस् सदस्य + अम् प्रति सदस्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

The genitive names the list, and the accusative before `प्रति` names the member.
The body is the rest of the sentence; it may contain clauses or chains, and the
next danda ends it.

- **Membership.** The list's membership is fixed on entry, and an empty list runs
  no body. An unselected branch does not iterate. Verbal prefix `प्रति + …` is
  unrelated.
- **Stopping.** Inside a loop, plain `स्था + लोट् + सिप्` (`तिष्ठ`) leaves the
  nearest loop; outside one it keeps its ordinary meaning. A procedure called
  inside a loop (including `यावत् … तावत्`) is inside it, so its `तिष्ठ` leaves
  that loop and ends the call. `वि + रम् + लोट् + सिप्`
  (`विरम`) ends the whole top-level script. See
  [foreach.pvm](../examples/control_flow/foreach.pvm).

**Position and neighbours.** Take the member with its position and neighbours as
a prior action:

```pvm
सूची + ङस् प्रत्येक + अम् सदस्य + अम् तद् + ङस् क्रम + अम् च ग्रह् + क्त्वा
    क्रम + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`सूच्याः प्रत्येकं सदस्यं तस्य क्रमं च गृहीत्वा …`.) `तस्य` ties the position to
the member. The names are distinct and exist only in the body. `पूर्व` and
`उत्तर` add neighbours, and `क्रम` is optional:

```pvm
सूची + ङस् प्रत्येक + अम् सदस्य + अम्
तद् + ङस् क्रम + अम्
तद् + ङस् पूर्व + अम्
तद् + ङस् उत्तर + अम् च
ग्रह् + क्त्वा
पूर्व + अम् उत्तर + अम् च मुद्र् + णिच् + लोट् + सिप् ।
```

- **Singular neighbours.** `पूर्व + अम्` and `उत्तर + अम्` are the adjacent member,
  so members without one are skipped (with both requested, only interior members
  run).
- **Plural neighbours.** `पूर्व + शस्` and `उत्तर + शस्` are all members before or
  after the current one, possibly none, so no member is skipped:

```pvm
सूची + ङस् प्रत्येक + अम् सदस्य + अम्
तद् + ङस् क्रम + अम् तद् + ङस् उत्तर + शस् च ग्रह् + क्त्वा
उत्तर + शस् मुद्र् + णिच् + लोट् + सिप् ।
```

- **Feminine members.** State the agreement in full; rendering keeps it
  (`सूच्याः प्रत्येकां सङ्ख्यां तस्याः उत्तराः च गृहीत्वा …`):

```pvm
सूची + ङस् प्रत्येक + टाप् + अम्
सङ्ख्या + अम्
तद् + टाप् + ङस् उत्तर + टाप् + शस् च
ग्रह् + क्त्वा
...
```

**Seeing updates.** Ordinary iteration reads from the entry snapshot. Add
`क्रमशः` after `गृहीत्वा` to re-read the current member and neighbours from the
list as earlier iterations updated it:

```pvm
सूची + ङस् प्रत्येक + अम् सदस्य + अम्
तद् + ङस् क्रम + अम् तद् + ङस् उत्तर + अम् च
ग्रह् + क्त्वा क्रमशः
...
```

The entry length still fixes the visited positions, so assigning a list of
another length is an error.

When the only aim is one action per member and neighbour pair, the `तदुत्तर`
sentence of §7.13 is shorter. Use `गृहीत्वा` when later sentences need the names.

**Two lists together.** Lists of equal length are visited member by member (1.3.10), each with its own name:

```pvm
वामसूची + ङस् दक्षिणसूची + ङस् च वाम + अम् दक्षिण + अम् च यथासङ्ख्यम् प्रति
    वाम + ङस् दक्षिण + ङस् च घात + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`वामसूच्याः दक्षिणसूच्याः च वामं दक्षिणं च यथासङ्ख्यं प्रति …`.) Unequal lengths fail with `UNEQUAL_CORRESPONDENCE` before the
first member.

### 17.1 First-member reduction

`प्रथमम् आरभ्य` folds a non-empty list without a seed:

```pvm
सूची + ङस् प्रथम + अम् आरभ्य सञ्चित + अम् सदस्य + अम् प्रति
सञ्चित + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ।
```

The first member becomes `सञ्चित`, the traversal starts at the second, and each
body result becomes the next `सञ्चित`; the last one is the result. A one-member
list returns that member, and an empty list fails. It works for any reducer: sum,
product or maximum. See [`reduction.pvm`](../examples/collections/reduction.pvm).

### 17.2 Pronouns: तद्

Underived `तद्` refers to a compatible procedure participant or loop member; its
own ending gives its role in the clause:

```pvm
एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।
सूची + ङस् मान + अम् प्रति तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

At top level, `तद्` refers to a participant of the preceding sentence. When nothing
there agrees, the sentences before it are considered together: one agreeing
participant is taken up, and several are an ambiguity error, however recent. `फल`
and literal numerals provide no antecedent, and a procedure definition ends the
search:

```pvm
पञ्चन् + शस् सङ्ख्या + ङि स्था + णिच् + लोट् + सिप् ।
तद् + अम् एक + अम् च युज् + णिच् + क्त्वा तद् + ङि स्था + णिच् + लोट् + सिप् ।
```

(`पञ्च सङ्ख्यायां स्थापय । ताम् एकं च योजयित्वा तस्यां स्थापय ।`)

- **Resolution.** It uses number and established lexical gender, or explicit
  feminine derivation, never value type or recency. A missing, incomplete or
  ambiguous antecedent is an error. A name without lexical gender, such as
  `अङ्क`, must be repeated.
- **Live references.** The referent stays live: `तद् + ङे` assigns to it. A loop
  member's scope ends with the body, a genitive `तद्` may name the loop's own
  collection, and a procedure's pronouns never reach its caller.
- **Other pronouns.** Interrogatives, relatives and quantifiers are not
  antecedent lookups.

See [local_pronouns.pvm](../examples/control_flow/local_pronouns.pvm).

### 17.3 Worked algorithms

Each example uses only the general constructions above; none has a
sorting-specific action.

| Example | How it works |
|---|---|
| [`bubble_sort.pvm`](../examples/algorithms/bubble_sort.pvm) | One outer pass per member. An inner `क्रमशः` traversal exchanges out-of-order neighbours with `वि + नि + मेङ्`. |
| [`selection_sort.pvm`](../examples/algorithms/selection_sort.pvm) | The superlative `उत्तरेषु न्यूनतमः` (§9) finds the least following member, which is exchanged into place. |
| [`insertion_sort.pvm`](../examples/algorithms/insertion_sort.pvm) | A `क्रमशः` traversal calls a procedure that finds each member's place among the earlier ones (two clauses joined by `च`, §9.3) and moves it with `निस् + हृ` and `नि + क्षिप्`. Its procedures take no parameters, so their names are program state (§11.4). |
| [`merge_sort.pvm`](../examples/algorithms/merge_sort.pvm) | Splits at `मध्य` (`वि + भज्`), slices each half (§7.9), sorts both recursively and merges recursively by inserting the smaller head at `प्रथम + ङि`. Each call keeps its own values (§11.4). |
| [`quick_sort.pvm`](../examples/algorithms/quick_sort.pvm) | Removes the first member as `आधार` and partitions the rest with its procedure `लघु` (§7.6), which reads `आधार` from the calling procedure. It sorts both parts and joins them with `सम् + युज् + णिच्`. |
| [`heap_sort.pvm`](../examples/algorithms/heap_sort.pvm) | Builds a heap in place, then repeatedly exchanges the root with the heap's last member and sinks the new root `यावत् स्थिरः न अस्ति`. Each step is an `अथ … इति` block (§9.1.1), and members are compared where they stand (§7.16). |
| [`binary_search.pvm`](../examples/algorithms/binary_search.pvm) | Narrows `आदि`..`अन्त` on a sorted list, halving with `वि + भज्` (whole quotient). It prints the member at `आदि` if it matches, else `शून्य`. |
| [`prime_check.pvm`](../examples/algorithms/prime_check.pvm) | Trial division: a procedure takes `लक्ष्य` modulo each `भाजक` below it and counts the zero remainders, so `सत्यम्` means prime. |
| [`list_reverse.pvm`](../examples/algorithms/list_reverse.pvm) | Reverses with `प्रतिवर्तय`, then again by placing each member at `प्रथम + ङि` of an empty typed list. |
| [`stack.pvm`](../examples/algorithms/stack.pvm) | Pushes with `नि + क्षिप्` and pops with `निस् + हृ`, reading the popped value and the rest from the result record (§7.10.1). |
| [`palindrome.pvm`](../examples/algorithms/palindrome.pvm) | Takes each word's varṇas (§7.12.1), turns them back with `प्रतिवर्तय` and compares the two lists. |
| [`word_reverse.pvm`](../examples/algorithms/word_reverse.pvm) | Takes each word's varṇas, turns them back and joins them with `सन्धेहि` (§7.12.1). |
| [`vowel_count.pvm`](../examples/algorithms/vowel_count.pvm) | Keeps the varṇas in `अच्` (§7.12.2) with a procedure filter and counts them. |
| [`gcd.pvm`](../examples/algorithms/gcd.pvm) | Euclid's algorithm: a `यावत्` loop replaces the pair by the divisor and the remainder. |
| [`count_matching.pvm`](../examples/algorithms/count_matching.pvm) | Filters by evenness (§7.6), then counts the result (§7.8). |
| [`two_sum.pvm`](../examples/algorithms/two_sum.pvm) | Adds every unordered pair through `तदुत्तर` (§7.13). On a match, `मुद्रयित्वा विरम` prints the addition's remembered operands and stops. |
| [`meru_prastara.pvm`](../examples/algorithms/meru_prastara.pvm) | Piṅgala's Meru-prastāra: each row is one, the sum of every member with the one after it (a member taken with `तस्य उत्तरम्`, §7.13), and one again, so six rows print [1] to [1, 5, 10, 10, 5, 1]. |
| [`tower_of_hanoi.pvm`](../examples/algorithms/tower_of_hanoi.pvm) | A procedure with four numeric parameters calls itself for one disc fewer on each side of the move it prints. Each call keeps its own `अवर` (§11.4). |
| [`anagram.pvm`](../examples/algorithms/anagram.pvm) | Sorts each word's varṇas (§7.12.1, §7.5) in a procedure returning a list and compares the two results. |
| [`sieve_of_eratosthenes.pvm`](../examples/algorithms/sieve_of_eratosthenes.pvm) | A number not yet in `भाज्यराशि` is prime; its multiples from its square are then added there by an inner `यावत्` loop. Membership (`सूच्याम् अस्ति`) does the crossing-off test. |
| [`max_subarray.pvm`](../examples/algorithms/max_subarray.pvm) | Kadane's method over a list with debts (§4.1): each member either starts a new run or extends the last, whichever sum is larger, and the best sum is kept. −2, 1, −3, 4, −1, 2, 1, −5, 4 gives 6. |
| [`breadth_first_search.pvm`](../examples/algorithms/breadth_first_search.pvm) | The roads are a kośa of neighbour lists (§7.10.2). A queue takes from the front (`प्रथम + ङि` read, then removed) and adds at the back (`नि + क्षिप्`); `दृष्ट` keeps any place from being queued twice. From ग्राम it visits ग्राम, आश्रम, वन, समुद्र, नदी. |
| [`magic_square.pvm`](../examples/algorithms/magic_square.pvm) | A grid is a list of row lists. It sums each row (§7.14), each column (one place from every row) and both diagonals, then checks that the eight sums have one distinct member (§7.4). The Lo Shu square 2 7 6 / 9 5 1 / 4 3 8 is magic. |
| [`balanced_brackets.pvm`](../examples/algorithms/balanced_brackets.pvm) | A stack of bracket kinds, looked up in two kośas by the word read (§7.10.2). A closer must pop its own kind; the popped value and the rest are read from the result record inside a procedure. |

## 18. Complete example

[number_guessing_game.pvm](../projects/number-guessing-game/number_guessing_game.pvm)
is a complete interactive program. It uses a scoped range, random choice,
validated input, assignment, nested conditionals, a reusable attempt kriyā,
pipelines, a bounded loop with an exhaustion branch, and the automatic loop
result.

## 19. Further forms

Each form below takes a meaning the grammar already gives it. All run the same way in the interpreter and the compiler;
see `compiler/src/test/kotlin/dev/panini/compiler/LanguageFeaturesTest.kt`.

### 19.1 A guard inside the sentence: the locative absolute

A comparison in the locative absolute (2.3.37 यस्य च भावेन भावलक्षणम्) guards the command it stands in:

```pvm
अङ्क + ङि पञ्चन् + भ्यस् अधिक + ङि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`अङ्के पञ्चभ्यः अधिके अङ्कं मुद्रय`, "the number being above five, print it".) The subject and `सम`, `न्यून` or `अधिक`
agree in the locative; read in the nominative with `असँ` they are the condition `यदि` would read. When it does not
hold, nothing runs and the result is `असत्यम्`, as for `यदि` without `अन्यथा`. A guard may stand in a stage after
`ततः`; the stage's command still takes what the stage before it made:

```pvm
त्रि + शस् द्वि + औट् च गुण + णिच् + लोट् + सिप् ततः अङ्क + ङि पञ्चन् + भ्यस् अधिक + ङि द्वि + औट् च गुण + णिच् + लोट् + सिप् ।
```

### 19.2 Contracts

A `भवेत्` test (§9.5) before a procedure's first action is its precondition, and one after its last action is its
postcondition, in which `फल` is the procedure's result:

```pvm
योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + सुँ सङ्ख्या + सुँ शून्य + ङसिँ अधिक + सुँ भू + लिङ् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ।
फल + सुँ दशन् + भ्यस् न्यून + सुँ भू + लिङ् + तिप् ॥
```

A broken precondition is `PRECONDITION`, located at the call; a broken postcondition is `POSTCONDITION`. A
postcondition that holds leaves the result as it was. Tests between actions stay ordinary `SHOULD_HOLD` tests.

### 19.3 Deferred values: तव्यत् and अनीयर्

A kṛtya (3.1.96) names what is *to be* done (3.4.70), so a sentence ending in one is not run where it stands:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + क्त्वा फल + सुँ मूल्य + ङि स्था + णिच् + तव्यत् + सुँ ।
```

(`द्वौ त्रीणि च योजयित्वा फलं मूल्ये स्थापयितव्यम्`.) Its object stands in the nominative, the kṛtya agreeing with it.
It runs once, as the command in लोट्, just before the first later sentence that names its place (`मूल्य`). A kṛtya
sentence with no locative place is `DEFERRED_WITHOUT_PLACE`; one whose place no later sentence names never runs, and
the editor warns `UNREAD_DEFERRED`.

A procedure call is deferred the same way, with `कृ` in the kṛtya:

```pvm
द्वि + औ त्रि + जस् च योग + टा मूल्य + ङि डुकृञ् + तव्यत् + सुँ ।
```

(`द्वौ त्रयश्च योगेन मूल्ये कर्तव्यम्`.) When `मूल्य` is first read, the call runs and its result is placed there.

### 19.4 Particles

`एव` restricts (avadhāraṇa). A sentence already says exactly one thing, so `एव` is accepted anywhere and changes
nothing: `… पञ्चन् + भिस् सम + सुँ एव भू + लिङ् + तिप्` tests what the sentence without it tests. `इव` likens; a
likeness would need a tolerance the sentence does not give, so it is `PARTICLE_WITHOUT_OPERATION`. `अपि` keeps its
existing uses (`तथा + अपि`); "including" is not one of its meanings, so it gives no inclusive bound.

### 19.5 Trials: लृङ्

लृङ् says what would have happened (3.3.139 लिङ्निमित्ते लृङ् क्रियातिपत्तौ). A command in लृङ् runs on a copy of the
program's state; afterwards every name is as it was, and only its result stays as `फल`:

```pvm
दशन् + शस् अङ्क + ङि स्था + णिच् + लृङ् + तिप् ।
द्वि + औट् त्रि + शस् च युज् + णिच् + लृङ् + तिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

The first leaves `अङ्क` unchanged; the third prints पञ्च. A print cannot be taken back, so printing in लृङ् is
`TRIAL_OUTPUT`. A trial that fails leaves the state as it was before it, in both backends, and its failure goes on to
any `अन्यथा`. लुट् and लृट् remain `FUTURE_STATEMENT`.

### 19.6 Again and again: यङ् on कृ

यङ् marks an action done repeatedly (3.1.22 धातोरेकाचो हलादेः क्रियासमभिहारे यङ्). A procedure call with `डुकृञ् + यङ्`
(चेक्रीयस्व, ātmanepada by 1.3.12) applies the procedure, then applies it to its own result until the result stops
changing:

```pvm
पञ्चन् + शस् ह्रास + टा डुकृञ् + यङ् + लोट् + थास् ।
```

With `ह्रास` taking one away down to zero, the result is शून्य. Its first object is replaced by `फल` from the second
application on. A result still changing after 1000 applications is `UNSETTLED`. 3.1.22 allows यङ् only on a
one-syllable root beginning with a consonant; कृ is one, and no other form is invented for other roots.

### 19.7 Search: सन्

`ज्ञा + सन्` is the wish to know (3.1.7; ātmanepada by 1.3.57, जिज्ञासस्व). Said of a quality in the accusative over a
locative collection, it seeks the first member that has it:

```pvm
सूची + ङि पञ्चन् + भ्यस् अधिक + अम् ज्ञा + सन् + लोट् + थास् ।
```

(`सूच्यां पञ्चभ्यः अधिकं जिज्ञासस्व`.) It is the singular `यद् … तद्` selection (§7.6.1) stopping at the first fit; the
member is `फल` and is kept as `अन्विष्ट`. If none fits it fails, and `अन्यथा अभाव + ङसिँ …` catches that.
Several collections coordinated with `च` (`राशि + ङि सूची + ङि च …`) are searched in the order written; they are
joined first (§7.7) and kept as `संयुक्त`.

### 19.8 A cause after अन्यथा

A cause in the ablative first in the alternate (2.3.25 विभाषा गुणेऽस्त्रियाम्) limits `अन्यथा` to failures with that
cause; any other failure goes on as if there were no `अन्यथा`:

```pvm
सूची + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् अन्यथा अभाव + ङसिँ शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

| Cause | Failures |
|---|---|
| `रिक्तत्व + ङसिँ` (रिक्तत्वात्) | `EMPTY_LIST` |
| `अभाव + ङसिँ` (अभावात्) | `ITEM_NOT_FOUND`, `KEY_NOT_FOUND`, `POSITION_OUT_OF_RANGE`, `SELECTION_COUNT` |
| `असिद्धत्व + ङसिँ` (असिद्धत्वात्) | `SHOULD_HOLD`, `PRECONDITION`, `POSTCONDITION` |

### 19.9 Addressing a domain: the vocative

A vocative (2.3.47 सम्बोधने च) before a procedure call addresses a domain (§11.5), and the call goes to that domain's
procedure, as if its genitive were written:

```pvm
हे गणित + सुँ , पञ्चन् + शस् द्वि + औट् च योजन + टा डुकृञ् + उ + लोट् + सिप् ।
```

(`हे गणित, पञ्च द्वौ च योजनेन कुरु` = `गणितस्य योजनेन कुरु`.) A call that writes its own genitive domain keeps it.

Several parts addressed together, coordinated with `च` and followed by the comma, each do the same work on the same
inputs, apart from one another:

```pvm
हे गणित + सुँ विपरीत + सुँ च , पञ्चन् + शस् द्वि + औट् च योजन + टा डुकृञ् + उ + लोट् + सिप् ।
```

The result is the list of their results in the order addressed, `[सप्त, त्रीणि]`, and each part's is kept as
`{part}-फल` (`गणित-फल`). No part sees what another does; they run one after another, which gives the same results
as running together.

### 19.10 Compounds of procedures

A tatpuruṣa of two procedure names is one after the other; the last member is the head (`वृद्धिद्विगुणः`, the doubling
of the increase):

```pvm
त्रि + शस् वृद्धि-द्विगुण + टा डुकृञ् + उ + लोट् + सिप् ।
```

runs `वृद्धि` on three, then `द्विगुण` on its result: अष्ट. More members chain the same way (`वृद्धि-द्विगुण-वृद्धि`).

An itaretara-dvandva (2.2.29 चार्थे द्वन्द्वः) takes the number of its members, dual for two and plural for more, and runs
each on the same inputs:

```pvm
त्रि + शस् वृद्धि-द्विगुण + भ्याम् डुकृञ् + उ + लोट् + सिप् ।
```

gives `[चत्वारि, षट्]`; each member's result is also kept as `{member}-फल`. A bahuvrīhi (2.2.24 अनेकमन्यपदार्थे)
qualifies another word, so it names a procedure by its steps:

```pvm
उन्नति + सुँ वृद्धि-द्विगुण + सुँ प्रक्रिया + सुँ असँ + लट् + तिप् ।
```

(`उन्नतिः वृद्धिद्विगुणा प्रक्रिया अस्ति`.) A call by `उन्नति + टा` is then the tatpuruṣa call. Every member must name a
procedure of the file or of another file of the project, and a compound that is itself a procedure's name keeps that
meaning.

### 19.11 Measures

`हस्त + सुँ मान + सुँ असँ + लट् + तिप्` (हस्तः मानम् अस्ति) declares a measure (प्रमाण, the sense of 5.2.37). A numeral
with the measure in its own case and number beside it is that many of the measure:

```pvm
पञ्चन् + शस् हस्त + शस् द्वि + औट् हस्त + औट् च युज् + णिच् + लोट् + सिप् ।
```

gives सप्त. The number is what runs; the measure is checked before running. A name a measured value is placed in keeps
the measure, and so does `फल` after a join. Joining or taking away quantities of two measures is `UNIT_MISMATCH`, in
plain sentences and inside branches and loops alike.

A ratio between two measures is stated as the kośas state them, the larger measure so many of the smaller:

```pvm
हस्त + सुँ षष् + जस् अङ्गुल + जस् असँ + लट् + तिप् ।
दीर्घ + अम् अङ्गुल + ङि परि + णीञ् + लोट् + सिप् ।
```

The second sentence (`दीर्घम् अङ्गुले परिणय`, "lead the length into aṅgulas") converts: into the smaller measure the
number is multiplied, into the larger divided, and between measures with no ratio of their own it goes through the
measures between. A measure no ratio reaches is `UNIT_CONVERSION`.

**Time.** The measures of time are the Amarakośa's (1.4.11–14) and need no declaration: 18 `निमेष` are a `काष्ठा`,
30 `काष्ठा` a `कला`, 30 `कला` a `क्षण`, 12 `क्षण` a `मुहूर्त`, 30 `मुहूर्त` an `अहोरात्र`, 15 `अहोरात्र` a `पक्ष`,
2 `पक्ष` a `मास`, 2 `मास` an `ऋतु`, 3 `ऋतु` an `अयन`, and 2 `अयन` a `वत्सर`. `एक + अम् अहोरात्र + अम्` led into
`क्षण` is 360. The program reads no clock: a time is a quantity the program is given, so a run gives the same result
every time.

### 19.12 Choosing between two: तरप्

`तरप्` is the comparative of two (5.3.57 द्विवचनविभज्योपपदे तरबीयसुनौ). With a dual compound of two names before it, the
action takes the greater (`अधिक + तरप्`) or the lesser (`न्यून + तरप्`) of the two:

```pvm
अङ्क-भाग + ओस् अधिक + तरप् + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`अङ्कभागयोः अधिकतरं मुद्रय`, "print the greater of अङ्क and भाग".) Where the two are equal it is the first. More than
two members is `COMPARATIVE_OF_TWO`; the greatest of a group is `तमप्` (§9).

`ईयसुन्`, taught in the same sūtra, does the same: `बहु + ईयसुन्` (भूयस्, 6.4.158) is the greater and `अल्प + ईयसुन्`
(कनीयस्, 5.3.64) the lesser: `अङ्क-भाग + ओस् बहु + ईयसुन् + अम् मुद्र् + णिच् + लोट् + सिप्`.

### 19.13 Sets

The ablative with `ऋते`, `अन्य` or `इतर` (2.3.29 अन्यारादितरर्तेदिक्शब्दाञ्चूत्तरपदाजाहियुक्ते) says "other than" and "without":

```pvm
राशि + अम् वर्जित + ङसिँ ऋते मुद्र् + णिच् + लोट् + सिप् ।
राशि + ङि यद् + जस् वर्जित + ङसिँ अन्य + जस् असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।
```

(`वर्जितात् ऋते राशिं मुद्रय`; `राशौ ये वर्जितात् अन्ये सन्ति तान् मुद्रय`.) Both print the members of `राशि` that are not
in `वर्जित`; the first keeps the difference as `राशि-शेष`. The other set operations use forms the language had:

| Set | Write |
|---|---|
| Intersection | `राशि + ङि यद् + जस् वर्जित + ङि असँ + लट् + झि तद् + शस् …` (those in राशि that are in वर्जित, §7.6.1) |
| Difference | as above, or `… वर्जित + ङि न असँ + लट् + झि …`: a यद् clause may now be denied with `न` |
| Union | `सम् + युज्` (§7.7), then `वि + शिषॢँ` (§7.4) |

### 19.14 Prohibitions: मा with लुङ्

`मा` with लुङ् forbids (3.3.175 माङि लुङ्; the augment is not added, 6.4.74). A comparison so forbidden is checked after
every later sentence that names its subject, at the top level and in every procedure's body:

```pvm
मा अङ्क + सुँ शून्य + ङसिँ न्यून + सुँ भू + लुङ् + तिप् ।
```

(`अङ्कः शून्यात् न्यूनः मा भूत्`, "let अङ्क never become less than zero".) A sentence after which it is broken fails
with `PROHIBITED`, so the program stops there; `अन्यथा` does not catch it. Where it holds nothing happens, and `फल`
keeps the sentence's result. A procedure's body is checked against every prohibition of its file, since it may be
called after any of them, and these checks are not part of its contract (§19.2). Printing sentences are not checked,
since they change nothing. A check stands after a whole sentence, so a value broken and mended within one sentence is
not seen.

### 19.15 Pairs: action on each other

The ātmanepada of `वि + अति` is action on each other (1.3.14 कर्तरि कर्मव्यतिहारे). With a list and a two-parameter
procedure, it runs the procedure on every pair of members, each with every later one:

```pvm
राशि + अम् मेलन + टा वि + अति + डुकृञ् + लोट् + थास् ।
```

(`राशिं मेलनेन व्यतिकुरुष्व`.) For `[1, 2, 3]` and a `मेलन` that adds, the result is `[3, 4, 5]`: 1+2, 1+3, 2+3. It is
kept as `युग्म-फल`. The results may be of any kind: a procedure that gathers its two inputs gives the list of all pairs,
`[[1, 2], [1, 3], [2, 3]]`.
