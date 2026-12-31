<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§3–4). -->
# Grammatical roles and values

[Language reference](README.md) · [Error codes](../error-codes.md)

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

```text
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
- **The upadeśa.** A number is written by its taught stem: `पञ्चन्`, `षष्`, `सप्तन्`, `अष्टन्`, `नवन्`, `दशन्`. `पञ्च + शस्` is the error `SEGMENTED_NUMERAL`,
  which offers `पञ्चन्`. `नव` is a stem of its own, the word for "new", in every number (`नव + अम् वस्त्र + अम्`, नवं वस्त्रम्; `नव + शस् वस्त्र + शस्`, नवानि वस्त्राणि).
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
  list position, because positions count from एक. See [`max_subarray.pvm`](../../../examples/algorithms/max_subarray.pvm).

### 4.2 Reading a value as another kind: क्यङ्

A stem with क्यङ् is "behaves as" (3.1.11 कर्तुः क्यङ् सलोपश्च, with आचारे from 3.1.10; श्येनायते, "acts as a hawk"). The value in the
nominative acts as the kind the stem names:

```pvm
पद + सुँ सप्तन् + जस् भू + लोट् + तिप् ।
पद + सुँ शब्द + क्यङ् + लोट् + त ।
फल + सुँ सङ्ख्या + क्यङ् + लोट् + त ।
```

(`पदं शब्दायताम्। फलं सङ्ख्यायताम्।`, "let the word act as a word; let the result act as a number".) `शब्द` gives the number's
word, and `सङ्ख्या` reads a word as its number: a numeral stem as PVM writes it (`पञ्चन्`) or a number's word as PVM prints it
(`पञ्च`). `सूची` reads a group, a range or a kośa's keys as a list, and `गण` a list as a group; a single value fails with
`NOT_A_COLLECTION`. A word that is no number word fails with `NOT_A_NUMBER`, which `अन्यथा` catches (§9.4); nothing is guessed. The stem
takes क्यङ्, is a root by 3.1.32 and is ātmanepada by its ङ् (1.3.12), so the command is the third-person `लोट् + त`: the value
acts, not the listener.

`कोश` reads lines of the form `key: value`, one per key, as a kośa; a kośa written into a document has that form (§8.2). A
line that is not so, or a key that stands twice, fails with `NOT_AN_ENTRY`.

#### 4.2.1 A whole list as another kind: साति

`साति` says that something becomes another thing wholly (5.4.52 विभाषा साति कार्त्स्न्ये; अग्निसात् भवति, "it turns wholly to
fire"). With `सङ्ख्या` or `शब्द` it reads every member of a list, or every value of a kośa, as a number or a word, and the
name keeps the result:

```pvm
पञ्चन् + जस् दशन् + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
राशि + सुँ शब्द + साति भू + लोट् + तिप् ।
राशि + अम् सङ्ख्या + साति डुकृञ् + उ + लोट् + सिप् ।
```

(`राशिः शब्दसाद् भवतु। राशिं सङ्ख्यासात् कुरु।`) It is wholly or not at all: a member that is no number word fails with
`NOT_A_NUMBER` and its place, and the list stays as it was. Another stem before `साति` fails with `WHOLE_KIND`.

#### 4.2.2 Verbs made of nouns

Any other noun can be made a verb with the affix its sūtra gives it (3.1.8–3.1.25), and takes every ending and tense a root takes:

| Written | Said | Sense |
| --- | --- | --- |
| `पुत्र + क्यच् + लट् + तिप्` | पुत्रीयति | wishes a son for himself (3.1.8); with an object, treats him as a son (3.1.10): छात्रम् पुत्रीयति |
| `पुत्र + काम्यच् + लट् + तिप्` | पुत्रकाम्यति | wishes a son for himself (3.1.9) |
| `श्येन + क्यङ् + लट् + त` | श्येनायते | acts as a hawk (3.1.11); `शब्द + क्यङ्` शब्दायते makes a sound (3.1.17) |
| `लोहित + क्यष् + लट् + त` | लोहितायते | turns red (3.1.13); with `तिप्`, लोहितायति (1.3.90) |
| `मुण्ड + णिच् + लट् + तिप्` | मुण्डयति | shaves (3.1.21) |
| `अभि + सेना + णिच् + लट् + तिप्` | अभिषेणयति | marches with an army against someone (3.1.25, 8.3.65) |
| `उद् + पुच्छ + णिङ् + लट् + त` | उत्पुच्छयते | lifts its tail (3.1.20) |
| `कृष्ण + क्विप् + लट् + तिप्` | कृष्णति | acts as Kṛṣṇa (vārttika on 3.1.11) |

Such a verb has the other forms of a root as well:

| Written | Said |
| --- | --- |
| `पुत्र + क्यच् + तुमुँन्`, `पुत्र + क्यच् + क्त्वा` | पुत्रीयितुम्, पुत्रीयित्वा |
| `पुत्र + क्यच् + शतृ + सुँ`, `शब्द + क्यङ् + शानच् + सुँ` | पुत्रीयन्, शब्दायमानः |
| `मुण्ड + णिच् + क्त + सुँ` | मुण्डितः |
| `पुत्र + क्यच् + यक् + लट् + त` | पुत्रीय्यते, the passive |
| `पुत्र + क्यच् + णिच् + लट् + तिप्`, `पुत्र + क्यच् + सन् + लट् + तिप्` | पुत्रीययति, पुपुत्रीयिषति |

क्यच्, णिच् and णिङ् may have an object beside them; काम्यच्, क्यङ्, क्यष् and क्विप् have none. णिच् and णिङ् are taken as those of a noun only after the nouns their sūtras name, and after अर्थ, वेद and सत्य;
after a root, णिच् is the causative. These verbs are said and analysed, but do no work when a program runs. Only the five nouns of §4.2 with क्यङ् do.

### 4.3 Asking the grammar about a word

A word in the genitive with one of these is its form or its parts, wherever a value may stand:

```pvm
राम + ङस् तृतीया + अम् मुद्र् + णिच् + लोट् + सिप् ।
राम + ङस् षष्ठी + ङस् बहुवचन + अम् मुद्र् + णिच् + लोट् + सिप् ।
रामायण + ङस् अक्षर + शस् मुद्र् + णिच् + लोट् + सिप् ।
रामायण + ङस् लघु + शस् अक्षर + शस् गण + णिच् + लोट् + सिप् ।
रामायण + ङस् द्वितीय + ङस् अक्षर + ङस् मात्रा + शस् गण + णिच् + लोट् + सिप् ।
```

(`रामस्य तृतीयां मुद्रय`, `रामस्य षष्ठ्याः बहुवचनं मुद्रय`, `रामायणस्य अक्षराणि मुद्रय`, `रामायणस्य लघूनि अक्षराणि गणय`,
`रामायणस्य द्वितीयस्य अक्षरस्य मात्राः गणय`.) They give `रामेण`, `रामाणाम्`, `[रा, मा, य, ण]`, `द्वे` and `द्वे`.

- **Case forms.** `प्रथमा` to `सप्तमी`, singular unless `द्विवचन` or `बहुवचन` follows. The form is derived by the sūtras.
- **Syllables** are counted by their vowels. A short vowel is light (1.4.10 ह्रस्वं लघु) unless a conjunct follows
  (1.4.11 संयोगे गुरु), and a long one is heavy (1.4.12 दीर्घं च): `लघु + शस्` and `गुरु + शस्` choose them. A final short
  syllable that ends in one consonant stays light; the anusvāra and visarga count as consonants.
- **Mātrās** are counted by syllable: one for a light syllable, two for a heavy one. `मात्रा + शस्` with `गण्` counts
  them; which syllable is said with an ordinal (`चतुर् + थ + ङस्`).
- A name that holds a word is asked about that word. A value that is no single word fails with `NOT_A_WORD`, and a
  syllable the word does not have with `POSITION_OUT_OF_RANGE`.

### 4.4 Words made with an affix

A name may be made from another stem, or from a root, with any affix that a sūtra gives it. Write the stem, the affix as Pāṇini teaches it, and the case:

| PVM source | Said | Sūtra |
|---|---|---|
| `गर्ग + यञ् + सुँ` | गार्ग्यः | 4.1.105 |
| `गर्ग + यञ् + फक् + सुँ` | गार्ग्यायणः | 4.1.101 |
| `विनत + टाप् + ढक् + सुँ` | वैनतेयः | 4.1.120 |
| `राष्ट्र + घ + सुँ` | राष्ट्रियः | 4.2.93 |
| `अश्व + ठक् + सुँ`, feminine `अश्व + ठक् + ङीप् + सुँ` | आश्विकः, आश्विकी | 4.4.2, 4.1.15 |
| `तारका + इतच् + सुँ` | तारकितः | 5.2.36 |
| `मथुरा + अण् + ङीप् + पाशप् + टाप् + सुँ` | माथुरीपाशा | 5.3.47, 6.3.39 |
| `लघु + इमनिँच् + सुँ`, `गुरु + तल् + सुँ`, `गुरु + त्व + सुँ` | लघिमा, गुरुता, गुरुत्वम् | 5.1.122, 5.1.119 |
| `नृतीँ + ष्वुन् + सुँ`, `उप + स्था + उकञ् + सुँ` | नर्तकः, उपस्थायुकः | 3.1.145, 3.2.154 |
| `कुम्भ-डुकृञ् + अण् + सुँ` | कुम्भकारः | 3.2.1 |
| `गो-डुदाञ् + क + सुँ`, `प्रिय-वदँ + खच् + सुँ` | गोदः, प्रियंवदः | 3.2.3, 3.2.38 |

- The sense may be left out: `अश्व + ठक्` is then आश्विक in whichever sense takes ठक्. To state it, put it before the word with `अर्थ + ङि`: `संस्कृत + ङि अर्थ + ङि दधि + ठक् + सुँ` is
  दाधिकः, prepared with curds (4.4.3), and not one who eats with them (4.4.8). A sense that takes no such affix gets the warning `AFFIX_NOT_TAUGHT`. A sense is named by a noun (`गोत्र`, `विकार`, `भव`), or by its verb with `इति`:
  `दिवुँ + लट् + तिप् इति अर्थ + ङि अक्ष + ठक् + सुँ` is आक्षिकः, one who plays with dice (4.4.2), and `तद् + अम् अधि + इङ् + लट् + त इति अर्थ + ङि व्याकरण + अण् + सुँ` वैयाकरणः (4.2.59).
- A feminine in the middle is made masculine before तर, कल्प, पाश and their like (6.3.35: `पटु + ङीष् + पाशप् + टाप्` पटुपाशा), unless its own affixes keep it: a taddhita that brings vṛddhi, not said of what is dyed or made
  of a thing (माथुरीपाशा, 6.3.39), an ordinal (`पञ्चम + ङीप्` पञ्चमीपाशा, 6.3.38), क before the last vowel (6.3.37), or ङीष् that only a word for a class takes (`कठ + ङीष्` कठीपाशा, 6.3.41). Where the sense of the taddhita is
  not stated and more than one is possible, the feminine is kept. That a word is someone's name (दत्ता, 6.3.38) is not told by its affixes.
- The word tells how it was made. `सूत्र + अम्` is the sūtra that gives the affix, `सूत्र + शस्` the list of all that do, and `अर्थ + अम्` the sense:

  ```pvm
  गर्ग + यञ् + ङस् सूत्र + अम् मुद्र् + णिच् + लोट् + सिप् ।
  गर्ग + यञ् + ङस् अर्थ + अम् मुद्र् + णिच् + लोट् + सिप् ।
  ```

  (`गार्ग्यस्य सूत्रं मुद्रय। गार्ग्यस्य अर्थं मुद्रय।`) They print `4.1.105 गर्गादिभ्यो यञ्` and `गोत्र`. A name that holds a value is still asked about the word as it is written.
- A word before a root, joined to it with `-`, is its upapada (2.2.19).
- Such a word is a name of its own: `गर्ग + यञ्` and `गर्ग` hold different values.
- **Words of the Uṇādipāṭha** are written like the others, a root and its affix: `वा + उण् + सुँ` is वायुः (1.1), `कृक-वचँ + ञुण् + सुँ` कृकवाकुः (1.6), `वसँ + ष्ट्रन् + सुँ` वस्त्रम्.
  Where the Aṣṭādhyāyī gives the same affix to that root too, the plain form is its word, and the marker `उणादि` asks for the other: `तनुँ + क्त + सुँ` is ततः, `तनुँ + उणादि(क्त) + सुँ` तातः (3.90).
  The affixes that go after nearly any root there need the marker always: क्त, तृच्, तृन्, क्विप्, मनिन्, क्वनिप्, वनिप्, यत्, युच्, अच्, इञ्, इनि, वुन्, क and a few more, with सन्, यक् and उ, which stand in verbs: `डुकृञ् + उणादि(मनिन्) + सुँ`
  is कर्म (4.144). With the marker or without it, it is the same word and holds the same value. Such a word can be declined, can hold a value, and can be asked for its `सूत्र` and its `अर्थ` like the others.
- An affix that no sūtra gives to that stem is the warning `AFFIX_NOT_TAUGHT`, and the word is shown as it is written: `राम + यञ्`.
- The one-letter affixes व, र, ण, श, य and अ are not read as affixes, since they are too easily taken for names. `मतुप्`, `तरप्`, `तमप्`, `चरट्` and `तयप्` keep the readings of
  their own sections.
- After `stem +` the editors offer the affixes that some sūtra gives to that stem, each with its word, sūtra and sense. After a root (`डुकृञ् +`, `उप + ष्ठा +`, `कुम्भ-डुकृञ् +`) they offer the kṛt affixes in the same way: क्रिया 3.3.100, कुम्भकार 3.2.1.
