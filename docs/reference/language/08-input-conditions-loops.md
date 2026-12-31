<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§8–10). -->
# Input, conditions and loops

Examples on this page that use a name without declaring it assume these, and their shown output is checked with them. The last sentence makes `फल` five:

```pvm setup
एक + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
सप्तन् + शस् रहस्य + ङि स्था + णिच् + लोट् + सिप् ।
पञ्चन् + शस् लक्ष्य + ङि स्था + णिच् + लोट् + सिप् ।
एक + अम् प्रथमक्रम + ङि स्था + णिच् + लोट् + सिप् ।
द्वि + औट् द्वितीयक्रम + ङि स्था + णिच् + लोट् + सिप् ।
द्वि + औट् प्रथममूल्य + ङि स्था + णिच् + लोट् + सिप् ।
त्रि + शस् द्वितीयमूल्य + ङि स्था + णिच् + लोट् + सिप् ।
त्रि + शस् स्थान + ङि स्था + णिच् + लोट् + सिप् ।
चतुर् + शस् पूर्वाङ्क + ङि स्था + णिच् + लोट् + सिप् ।
राम + सुँ लता + सुँ इति जन + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
कोश + ङस् राम + ङि दशन् + शस् स्था + णिच् + लोट् + सिप्
    ततः फल + ङस् लता + ङि पञ्चन् + शस् स्था + णिच् + क्त्वा मूल्य-कोश + ङि स्था + णिच् + लोट् + सिप् ।
प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
यदि एक + सुँ द्वि + भ्याम् सम + सुँ असँ + लट् + तिप् तर्हि विजय + सुँ असँ + लट् + तिप् अन्यथा पराजय + सुँ असँ + लट् + तिप् ॥
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
```

[Language reference](README.md) · [Error codes](../error-codes.md)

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

**A range is also a list of its numbers** for the list operations (§7): counted, summed, sorted, divided (§7.18), or
a member taken from it, and visited member by member. `सीमा + अम् गण् + णिच् + लोट् + सिप्` gives दश for the range
above. Printing or storing it keeps the range itself, `एकतः दशपर्यन्तम्`.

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

```text
पञ्चपञ्चाशत्
एकम्
द्वे
त्रीणि
चत्वारि
पञ्च
षट्
सप्त
अष्ट
नव
दश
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
- **What is written.** A list is written one member per line, a kośa one
  `key: value` per line (`फल + सुँ कोश + क्यङ् + लोट् + त` reads those lines back
  as a kośa, §4.2), and any other value on
  one line. Failures are coded, and `अन्यथा` can catch them: `DOCUMENT_NOT_FOUND`,
  `DOCUMENT_UNREADABLE`, `DOCUMENT_UNWRITABLE`, and `DOCUMENT_NAME` for a name
  that is not one word.
- **Host control.** Reading and writing need the host's resource permissions, as
  input does. A host may answer a request where it stands with
  `ExecutionScope.requestAuthority`; the procedure or loop around the action then
  goes on. A refusal is a failure there. Without it the run ends and returns the request.

## 9. Conditionals

`यदि … तर्हि … अन्यथा` (`यदि … तदा …` says the same):

```pvm
यदि फल + सुँ रहस्य + टा सम + सुँ असँ + लट् + तिप्
तर्हि जय + अम् मुद्र् + लोट् + सिप्
अन्यथा पराजय + अम् मुद्र् + लोट् + सिप् ।
```

```text
पराजय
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

```text
सप्त
```

A branch may end in another conditional that reads the branch's result through
`फल`. Only the selected branch runs.

```pvm
यदि प्रथमक्रम + सुँ द्वितीयक्रम + ङसिँ न्यून + सुँ असँ + लट् + तिप्
तर्हि प्रथममूल्य + अम् द्वितीयमूल्य + अम् च युज् + णिच् + लोट् + सिप्
    ततः यदि फल + सुँ लक्ष्य + टा सम + सुँ असँ + लट् + तिप्
    तर्हि प्रथमक्रम + अम् द्वितीयक्रम + अम् च मुद्र् + णिच् + लोट् + सिप्
    अन्यथा असत्य + सुँ असँ + लट् + तिप्
अन्यथा असत्य + सुँ असँ + लट् + तिप् ।
```

```text
एक द्वि
```

**Branch values.** A branch may be a value stated with its copula (`तर्हि द्वि + औ असँ + लट् + तस्`), as every
sentence writes its verb. A named referent gives its current value and an unbound
nominal is a word. Numerals and underived सत्य/असत्य keep their types. An
inflected standalone result must be nominative. A numeral's grammatical number
does not make a list: `द्वि + औ` is 2 and `त्रि + जस्` is 3. A bare cardinal takes
its agreeing nominative ending (द्वि → औ, त्रि → जस्), and a wrong low-cardinal
ending is rejected. See
[nominal_results.pvm](../../../examples/control_flow/nominal_results.pvm).

**Superlatives.** `न्यून + तमप्` is the least and `अधिक + तमप्` the greatest member
of a locative group (5.3.55 अतिशायने तमबिष्ठनौ, 2.3.41 यतश्च निर्धारणम्); the first
of equal members wins. The group is a plural locative (`उत्तर + सुप्`, "among the
following") or a collective singular (`सूची + ङि`); the genitive serves as well (षष्ठीसप्तम्यौ, 2.3.41): `उत्तर + आम्`.
Where another locative is the place something is put in, the group is the word beside the superlative:
`राशि + ङि अधिक + तमप् + अम् सीमाङ्क + ङि स्था + णिच् …`. When the action also takes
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
अन्यथा असत्य + सुँ असँ + लट् + तिप् ।
```

```text
एक द्वि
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

```text
विजय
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

```text
एक
द्वे
त्रीणि
चत्वारि
```

The words are those that open and close a section of a work: `अथ` is glossed as opening a topic (अथेत्ययमधिकारार्थः), and
chapters close with `इति … अध्यायः`.

A `तिष्ठ` or a return leaves the rest of the block. See [block.pvm](../../../examples/control_flow/block.pvm).

### 9.2 Temporal conditions: यदा … तदा

`यदा … तदा` tests once, when reached, and neither waits nor repeats. It has no
`अन्यथा`. Further `तदा` sentences share the one test:

```pvm
यदा एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप्
तदा एक + अम् मुद्र् + णिच् + लोट् + सिप् ।
तदा द्वि + औट् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
एक
द्वि
```

After a result, `ततः यदा … तदा …` means "from that result, when this holds, do
this". See [yada_tada.pvm](../../../examples/control_flow/yada_tada.pvm).

#### 9.2.1 Whenever: यदा यदा … तदा तदा

Said twice, `यदा` means every time (8.1.4 नित्यवीप्सयोः): after any later sentence, stage of a `ततः` chain or round of a loop
that changes a name in the condition and leaves the condition true, the action is done:

```pvm
अङ्क + सुँ पञ्चन् + जस् भू + लोट् + तिप् ।
यदा यदा अङ्क + सुँ सप्तन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तदा तदा शून्य + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
अङ्क + अम् त्रि + भिस् वृधुँ + णिच् + लोट् + सिप् ।
```

(`यदा यदा अङ्कः सप्तभ्यः अधिकः अस्ति तदा तदा शून्यम् अङ्के स्थापय`.) After the last sentence `अङ्क` is zero.

- **Once for each change.** If the condition still holds after the next change, it acts again. A sentence that changes none
  of its names does not set it off, nor does what the action itself changes.
- **`फल` stays** the result of the sentence that brought it about.
- **Place.** It is said at the top level; inside a procedure, a branch or a loop it is refused with `WHENEVER_PLACE`.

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

```text
त्रि
```

`वा` in the same place asks for at least one of the clauses. They too are tested left to right, and the first true one ends
the test:

```pvm
यदि अङ्क + सुँ त्रि + भ्यस् न्यून + सुँ असँ + लट् + तिप् वा अङ्क + सुँ दशन् + भ्यस् अधिक + सुँ असँ + लट् + तिप्
तर्हि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`यदि अङ्कः त्रिभ्यः न्यूनः अस्ति वा अङ्कः दशभ्यः अधिकः अस्ति तर्हि …`.) It works in `यदि`, `यावत्` and `यद्`
clauses alike. A condition with both `च` and `वा` could be read two ways, so it is refused with `GRAMMAR_CONSTRAINT`.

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

Several actions joined by `च`, `अथ` or `ततः` may stand before `अन्यथा`. A failure in any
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
अन्यथा नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।
```

Only failures while the program runs are caught. A sentence the grammar or the
compiler rejects before running, such as the varṇas of a number, is still an
error. Both backends behave the same. See
[fallback.pvm](../../../examples/control_flow/fallback.pvm).

### 9.5 A program that tests itself: भवेत्

A comparison (`सम`, `न्यून`, `अधिक`) with `भू` or `असँ` in विधिलिङ् says what should hold (3.3.161):

```pvm
द्वि + ओस् त्रि + आम् च योग + सुँ पञ्चन् + भिस् सम + सुँ भू + लिङ् + तिप् ।
```

(`द्वयोः त्रयाणां च योगः पञ्चभिः समः भवेत्`.) Where it holds nothing happens; where it does not, the sentence fails
with `SHOULD_HOLD`, which `अन्यथा` may catch. `न` negates it.

**Running the checks: `--test`.** `--test file.pvm` or `--test directory` runs each program without showing what it
prints and reports how many checks held. A check of the program itself that does not hold is named with its line and does not
stop the others. The command exits with 1 when any program fails.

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
[punah.pvm](../../../examples/control_flow/punah.pvm).

### 10.2 Condition-controlled loop

`यावत् … तावत्` repeats while the condition holds. A preceding `कृत्वसुच्` bounds
it, and `अन्यथा` runs only if every attempt is used up:

```pvm
पञ्चन् + कृत्वसुच्
यावत् विजय + सुँ न भू + लट् + तिप्
तावत् प्रयत्न + टा डुकृञ् + उ + लोट् + सिप्
अन्यथा प्रयत्न + आम् समाप्ति + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
समाप्ति
```

The loop publishes a `परिणाम` record (§12.3) with `अवस्था` (`विजय` or `समाप्ति`)
and `प्रयत्न-सङ्ख्या` (completed iterations).
