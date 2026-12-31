<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§5–6). -->
# Actions, results and result flow

[Language reference](README.md) · [Error codes](../error-codes.md)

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

```text
पञ्चन्
```

Bare `विद्` over coordinated numbers is greater-than and returns typed `सत्य`;
other comparisons are in §9.

### 5.2 The latest result

Unqualified `फल` is the latest action result:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
पञ्च
```

A number written in the program prints as written, by its stem (`पञ्चन् + शस्` prints `पञ्चन्`, and a list
of written numbers `[द्वि, पञ्चन्]`); a number an action computes prints as its number word (`पञ्च`, `त्रीणि`).

Results stay typed: a sum is still a number for the next action. Display is the
exception: its result is the rendered `शब्द`. A condition is judged, not
performed, so inside its branch `फल` is still the result of the action before it. Earlier or action-specific results
are selected with the history forms in §6.4.

### 5.3 Quote a command

`इति` makes the preceding command data to print, not an action to run:

```pvm
सङ्ख्या + अम् ऊहँ + लोट् + थास् इति मुद्र् + णिच् + लोट् + सिप् ।
```

```text
सङ्ख्याम् ऊहस्व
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

An empty list without a type is rejected, since its constraint cannot be inferred. The members may also be kośas or lists:
`वस्तु + सुँ नाम कोश + आम् सूची + सुँ असँ + लट् + तिप्` is an empty list of kośas, and `… सूची + आम् सूची …` one of lists.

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

```text
द्वादश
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

```text
त्रीणि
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

```text
एकम्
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

```text
त्रीणि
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
`द्वयोः गणनः क्रियताम्`.) A name changes in the passive too: `अङ्क + सुँ एक + टा वृधुँ + णिच् + यक् + लोट् + त`
(अङ्कः एकेन वर्ध्यताम्), `अङ्क + ङसिँ एक + सुँ अप + णीञ् + यक् + लोट् + त` (अङ्कात् एकम् अपनीयताम्). The instrumental
of a passive may be the agent or the means (2.3.18); beside an instruction that takes a means it is the means. With
an agent and an instrument in one passive sentence, the sentence says which is which: `करण` after the instrument, or `कर्तृ` after the
agent, in the same case and number. `राम + टा फल + सुँ यन्त्र + टा करण + टा खाद् + यक् + लट् + त` (रामेण फलं यन्त्रेण करणेन खाद्यते).
`मया`, `त्वया`, an agent noun in ण्वुल् or तृच् and an instrument noun such as दात्र (3.2.182) need no such word. Where one
instrumental could be either, `नौ + भिस् वस्त्र + जस् आङ् + नी + यक् + लोट् + झ` (नौभिः वस्त्राणि आनीयन्ताम्), the checker gives the warning
`ROLE_LEFT_OPEN` and offers both words: `नौ + भिस् करण + भिस्` for the means, `नौ + भिस् कर्तृ + भिस्` for the ones who act. An
instruction that has a means may say so too, in the active or the passive: `अङ्क + अम् एक + टा करण + टा वृधुँ + णिच् + लोट् + सिप्`
(अङ्कम् एकेन करणेन वर्धय) does what it does without the word. The impersonal (भावे) `वि + रमुँ + यक् + लोट् + त`
(विरम्यताम्) stops the script and `स्था + यक् + लोट् + त` (स्थीयताम्) a loop. Passive
forms are derived in लट्, लोट्, लङ् and विधिलिङ् with `यक्`, and without it in लिट्, लुट्,
लृट्, लृङ् and लुङ् (चक्रे, कर्ता, करिष्यते, अकरिष्यत, अकारि), and in the benedictive, which is ārdhadhātuka
(3.4.116: दासीष्ट, कृषीष्ट). A vowel-final root, and हन्, ग्रह् and दृश्, may also take the चिण् treatment of 6.4.62 before
स्य, सिच्, सीयुट् and तास् (कारिष्यते, घानिष्यते, कारिता, अकारिषाताम्, कारिषीष्ट); the ordinary form is the one a
program gets, and `--certify` lists the others. The लुङ् of a causative
beyond its third singular is refused.

**Participles.** `शतृ` and `शानच्` (3.2.124) make a word for one who is doing the action: `भू + शतृ + सुँ` (भवन्), `भू + शतृ + ङीप् + सुँ` (भवन्ती). With `लृट्` before
the affix it is one who will do it (3.3.14): `डुकृञ् + लृट् + शतृ + सुँ` (करिष्यन्), `डुकृञ् + लृट् + शानच् + सुँ` (करिष्यमाणः). Where the grammar allows two forms, as in
`तुद् + शतृ + ङीप् + सुँ` (तुदन्ती or तुदती, 7.1.80), `--certify` lists the other one. The source names the stem and the affixes, so it is the same for both.

**Passive recall.** A past sentence recalls an action already done (see [`past_recall.pvm`](../../../examples/control_flow/past_recall.pvm)), and so may a passive one. लिट् and लुङ् take no `यक्` (3.1.67 is for the
sārvadhātuka), so a causative there with an ātmanepada ending, a nominative and no accusative is read as passive (3.4.69 लः
कर्मणि, 1.3.13): `द्वि + औ त्रि + जस् च युज् + णिच् + लिट् + झ ।` (द्वे त्रीणि च योजयाञ्चक्रिरे) recalls the sum of two and three. With
`भू` and `अस्` the passive perfect is ātmanepada too (योजयाम्बभूविरे, योजयामासिरे). The same holds for a root without णिच् that is not
taught in the ātmanepada alone (क्षिप्, हृ, भू): `सङ्ख्या + सुँ क्रम + ङि नि + क्षिप् + लिट् + त ।` recalls putting the number into the list. For
a root taught only in the ātmanepada the ending is its active form, so it is not read as passive.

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

```text
[एक, एक]
```

This stores the two inputs. Remembered objects combine with written ones in
written order (here `1 + 2 + 9 = 12`):

```pvm
एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।
युज् + ल्युट् + ङस् कर्मन् + अम् नवन् + शस् च युज् + णिच् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।
```

```text
द्वादश
```

A missing action or participant relation is an error, and numeric actions
reject collection-valued participants.
