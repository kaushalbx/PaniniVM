<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§19). -->
# Further forms

Examples on this page that use a name without declaring it assume these, and their shown output is checked with them:

```pvm setup
सप्तन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
त्रि + शस् भाग + ङि स्था + णिच् + लोट् + सिप् ।
हस्त + सुँ मान + सुँ असँ + लट् + तिप् ।
अङ्गुल + सुँ मान + सुँ असँ + लट् + तिप् ।
पञ्चन् + शस् हस्त + शस् दीर्घ + ङि स्था + णिच् + लोट् + सिप् ।
ह्रास + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
यदि प्रथम + टाप् + सुँ सङ्ख्या + सुँ शून्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि प्रथम + टाप् + अम् सङ्ख्या + अम् एक + अम् च वि + युज् + णिच् + लोट् + सिप् अन्यथा फल + सुँ शून्य + सुँ असँ + लट् + तिप् ॥
गणित + ङस् योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ॥
विपरीत + ङस् योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च वि + युज् + णिच् + लोट् + सिप् ॥
वृद्धि + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् च एक + अम् च युज् + णिच् + लोट् + सिप् ॥
द्विगुण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वि + औट् च गुण + णिच् + लोट् + सिप् ॥
मेलन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ॥
एक + सुँ द्वि + औ त्रि + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
त्रि + जस् चतुर् + जस् इति वर्जित + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
त्रि + जस् अष्टन् + जस् एक + सुँ षष् + जस् इति सूची + सुँ असँ + लट् + तिप् ।
```

[Language reference](README.md) · [Error codes](../error-codes.md)

## 19. Further forms

Each form below takes a meaning the grammar already gives it. All run the same way in the interpreter and the compiler;
see `compiler/src/test/kotlin/dev/panini/compiler/LanguageFeaturesTest.kt`.

### 19.1 A guard inside the sentence: the locative absolute

A comparison in the locative absolute (2.3.37 यस्य च भावेन भावलक्षणम्) guards the command it stands in:

```pvm
अङ्क + ङि पञ्चन् + भ्यस् अधिक + ङि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
सप्तन्
```

(`अङ्के पञ्चभ्यः अधिके अङ्कं मुद्रय`, "the number being above five, print it".) The subject and `सम`, `न्यून` or `अधिक`
agree in the locative; read in the nominative with `असँ` they are the condition `यदि` would read. When it does not
hold, nothing runs and the result is `असत्यम्`, as for `यदि` without `अन्यथा`. A guard may stand in a stage after
`ततः`; the stage's command still takes what the stage before it made:

```pvm
त्रि + शस् द्वि + औट् च गुण + णिच् + लोट् + सिप् ततः अङ्क + ङि पञ्चन् + भ्यस् अधिक + ङि द्वि + औट् च गुण + णिच् + लोट् + सिप् ।
```

### 19.1.1 A loop step: a present participle in the locative

A present participle in the locative absolute marks the time of the main action by another action going on (2.3.37). In a loop that time is one
step: the action runs in each step in which the named value grew (`वृधुँ + शानच्`) or shrank (`ह्रसँ + शानच्`) since the step began:

```pvm
अङ्क + सुँ एक + सुँ भू + लोट् + तिप् ।
गणन + सुँ शून्य + सुँ भू + लोट् + तिप् ।
यावत् गणन + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ
    गणन + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।
    यदि गणन + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप् तर्हि अङ्क + अम् द्वि + भ्याम् वृधुँ + णिच् + लोट् + सिप् ।
    अङ्क + ङि वृधुँ + शानच् + ङि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
इति ।
```

```text
त्रीणि
```

(`अङ्के वर्धमाने अङ्कं मुद्रय`, "while अङ्क grows, print it": only the third step adds to अङ्क, so it prints once.) The loop keeps the value at the start of each step under `अङ्क-प्रारम्भ`. It is
the participle, a verbal form, that reads this way; an adjective of comparison in the locative is the guard above. Outside a loop there is no step,
so the sentence is the error `WHILE_OUTSIDE_LOOP`.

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
sentence with no locative place is `DEFERRED_WITHOUT_PLACE` where the work is one a program does; where it is not, as in अतिथिः सर्वदा पूजनीयः, it is a plain statement and nothing runs; one whose place no later sentence names never runs, and
the editor warns `UNREAD_DEFERRED`.

A procedure call is deferred the same way, with `कृ` in the kṛtya:

```pvm
द्वि + औ त्रि + जस् च योग + टा मूल्य + ङि डुकृञ् + तव्यत् + सुँ ।
```

(`द्वौ त्रयश्च योगेन मूल्ये कर्तव्यम्`.) When `मूल्य` is first read, the call runs and its result is placed there.

### 19.4 Particles

`किन्तु` between two sentences says that both hold, the second against what the first leads one to expect: `मेघ + जस् गर्ज् + लट् + झि किन्तु न वृषुँ + लट् + झि`
(मेघाः गर्जन्ति किन्तु न वर्षन्ति). A program runs both, in order, as with `च`.

`यतः` gives the reason of what is said before it: चन्द्रः क्रुध्यति यतः शशकाः हताः. It commands nothing, so a program that comes to it stops with `RELATIVE_STATEMENT`; to act only where something is so, write `यदि … तर्हि`.
At the head of a sentence `ततः` takes up the sentence before it (ततः शशकाः सुखेन अवसन्) and passes no result on. Between two actions it does, as `फल` (§5).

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

```text
पञ्च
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

The same holds for an action of any other root that 3.1.22 allows: one vowel and a consonant first (हृ, क्षिप्, वृज्, नी). A causative is not one
syllable, so it never takes यङ्. The plain action is done once, then again on its own result until that result stops changing:

```pvm
सूची + अम् यु + टा वि + वृजीँ + यङ् + लोट् + थास् ।
```

keeps the even members, and keeps doing so until nothing more is removed. The command takes the ending of the plain root, so a root taught in the
ātmanepada (वृज्) keeps थास्.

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

### 19.7.1 A wish: सन् in लट्

Outside `ज्ञा`, सन् keeps its meaning of wishing to do (3.1.7 धातोः कर्मणः समानकर्तृकादिच्छायां वा). In लट् it states that an action is wanted,
not that it is done, so the sentence runs nothing and `फल` stays as it was:

```pvm
चतुर् + शस् पञ्चन् + शस् च युज् + णिच् + सन् + लट् + तिप् ।
```

(`चतुरः पञ्च च योजयिषति`, "wishes to add four and five".) The wish is carried out by the action itself, written without सन् in लोट् or लिङ्. A
wish that no later sentence carries out is the warning `INTENT_NOT_DONE`. A wish cannot be commanded, so सन् in लोट् or लिङ् is the error
`INTENT_COMMAND`, except the search of `ज्ञा + सन्` above.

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
| any other quality in `-त्व` | a failure the program states with that cause |

**A failure of the program's own.** `सिध् + श्यन्` (षिधुँ संराद्धौ, to succeed) with `न` and the cause in the ablative says that
something does not succeed, and why, as the grammarians say न सिध्यति of a form:

```pvm
ऊनत्व + ङसिँ न सिध् + श्यन् + लट् + तिप् अन्यथा ऊनत्व + ङसिँ शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(The first clause: `ऊनत्वात् न सिध्यति`, "it does not succeed, for being too little".) The program or procedure fails there with
`DOES_NOT_SUCCEED`; `दोष` holds the sentence, and `… अन्यथा ऊनत्व + ङसिँ …` handles this cause and no other. The cause is a
quality of the program's choosing, a noun in `-त्व` (5.1.119 तस्य भावस्त्वतलौ), or one of the three above. In an alternate, a
first word in `-त्व + ङसिँ` is always read as the cause. The affix may be written apart, `ऊन + त्व + ङसिँ`, with the same meaning. See
[`named_failure.pvm`](../../../examples/control_flow/named_failure.pvm).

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
दीर्घ + अम् अङ्गुल + ङि परि + णीञ् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।
```

```text
त्रिंशत्
```

With `दीर्घ` five हस्त, this prints thirty. The second sentence (`दीर्घम् अङ्गुले परिणय`, "lead the length into aṅgulas") converts: into the smaller measure the
number is multiplied, into the larger divided, and between measures with no ratio of their own it goes through the
measures between. A measure no ratio reaches is `UNIT_CONVERSION`. The converted quantity is `फल`, read in the next sentence or by a
part after `ततः` in the same one (`… परि + णीञ् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप्`).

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

```text
सप्तन्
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

```text
[एक, द्वि]
[एक, द्वि]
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
since they change nothing. A sentence of several stages (`ततः`) is checked after each stage, from the first that names
the subject, so a value broken by one stage and mended by the next is caught too.

### 19.15 Pairs: action on each other

The ātmanepada of `वि + अति` is action on each other (1.3.14 कर्तरि कर्मव्यतिहारे). With a list and a two-parameter
procedure, it runs the procedure on every pair of members, each with every later one:

```pvm
राशि + अम् मेलन + टा वि + अति + डुकृञ् + लोट् + थास् ।
```

(`राशिं मेलनेन व्यतिकुरुष्व`.) For `[1, 2, 3]` and a `मेलन` that adds, the result is `[3, 4, 5]`: 1+2, 1+3, 2+3. It is
kept as `युग्म-फल`; the next sentence reads it with `फल`, and a part after `ततः` takes it. The
results may be of any kind: a procedure that gathers its two inputs gives the list of all pairs,
`[[1, 2], [1, 3], [2, 3]]`.

### 19.16 The former value: चरट्

`चरट्` says what something formerly was (5.3.53 भूतपूर्वे चरट्; आढ्यचर, "formerly rich"). `अङ्क + चरट्` is the value `अङ्क`
had before its last change:

```pvm
अङ्क + सुँ पञ्चन् + जस् भू + लोट् + तिप् ।
अङ्क + अम् त्रि + भिस् वृधुँ + णिच् + लोट् + सिप् ।
अङ्क + चरट् + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
पञ्चन्
```

(`अङ्कचरं मुद्रय`.) Stages of a chain, rounds of a loop and branches each count as changes; a sentence that leaves the
value as it was does not. In a procedure's closing test (§19.2) it is the value when the call began, so
`मूल्य + सुँ मूल्य + चरट् + ङसिँ अधिक + सुँ भू + लिङ् + तिप्` promises that `मूल्य` has grown. A name that has not changed yet fails
with `NO_FORMER_VALUE`. Former values belong to one program: one entry at the prompt does not see those of an earlier
entry, and `अङ्क + चरट्` cannot be the collection a `प्रति` iteration visits.

### 19.17 Where a value comes from: कुतः

`किम् + तसिल्` asks "from where" (5.3.7 पञ्चम्यास्तसिल्). It prints the sentence that last set the name:

```pvm
अङ्क + सुँ पञ्चन् + जस् भू + लोट् + तिप् ।
अङ्क + अम् त्रि + भिस् वृधुँ + णिच् + लोट् + सिप् ।
अङ्क + सुँ किम् + तसिल् असँ + लट् + तिप् ।
```

```text
अङ्कं त्रिभिः वर्धय
```

(`अङ्कः कुतः अस्ति`.) In a branch or a loop it is the inner sentence that did it. A name no sentence of the program has set fails with
`NO_FORMER_VALUE`, and the limit to one program is that of §19.16.

### 19.18 A change that must be a change: च्वि

`च्वि` is said of what comes to be so and was not so before (5.4.50, with the vārttika अभूततद्भावे; शुक्लीकरोति, "makes white
what was not white"):

```pvm
द्वार + अम् पिहित + च्वि डुकृञ् + उ + लोट् + सिप् ।
```

(`द्वारं पिहितीकुरु`; with `भू`, `द्वार + सुँ पिहित + च्वि भू + लोट् + तिप्`, `द्वारं पिहितीभवतु`.) `द्वार` becomes `पिहित`. If it is `पिहित`
already, the sentence fails with `ALREADY_SO`, which `अन्यथा` catches. Without च्वि the plain `भवतु` and `स्थापय` set a value
whatever it was.

### 19.19 What an action is for, and what it is away from

`तुमुँन्` on a root (3.3.10) says what the main action is for. The clause is **stated, not performed**: only the main verb acts. Four kinds of purpose are
**checked** once the action is done: a comparison, a state, a size and a member, each said with `कृ`.

| PVM source | Said | What happens |
|---|---|---|
| `राम + सुँ जल + अम् पा + तुमुँन् नदी + अम् गमॢँ + लट् + तिप्` | रामः जलम् पातुम् नदीम् गच्छति | a statement |
| `द्वि + औट् त्रि + शस् च युज् + णिच् + तुमुँन् पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप्` | द्वे त्रीणि च योजयितुं पञ्च मुद्रय | prints पञ्चन्; the two joined words belong to युज् |
| `अङ्क + अम् दशन् + भिस् सम + अम् डुकृञ् + तुमुँन् अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप्` | अङ्कम् दशभिः समम् कर्तुम् अङ्कम् एकेन वर्धय | adds one, then checks that अङ्क is ten |

- **A checked purpose** stands first in a command in लोट्, and ends in `डुकृञ् + तुमुँन्`:

  | Purpose | Written before `डुकृञ् + तुमुँन्` | Said |
  |---|---|---|
  | a comparison (§9) | `अङ्क + अम् दशन् + भिस् सम + अम्` (also `न्यून`, `अधिक`) | अङ्कं दशभिः समं कर्तुम् |
  | a state | `द्वार + अम् पिहित + अम्` | द्वारं पिहितं कर्तुम् |
  | a size (§7.19) | `राशि + अम् त्रि + तयप् + अम्` | राशिं त्रितयं कर्तुम् |
  | a member (§7.1) | `राशि + ङि त्रि + शस्` | राशौ त्रीणि कर्तुम् |

  A state is a word that describes another, as पिहित, विवृत or सिद्ध does. In the last row कृ means placing, as the Mahābhāṣya on 1.3.1 says it can. Changing a
  list gives a new list, so put the result back under the name whose size or member is checked.

  Where the purpose has not come about, the sentence fails with `PURPOSE_UNMET`, which `अन्यथा` catches. The change itself stays. Name the object again after
  `तुमुँन्`, since each action has its own.

- **Each action has its own object.** Words joined by `च` go together. One accusative between two actions that both take an object is an
  `AMBIGUOUS_ATTACHMENT` error, because the grammar allows either reading.

A word in the ablative that no other rule of this reference claims is the apādāna, and the sūtra that makes it so depends on the verb:

| Sūtra | Verb | Example |
|---|---|---|
| 1.4.24 | moving away | `वृक्ष + ङसिँ पत्र + जस् पतॢँ + लट् + झि` (वृक्षात् पत्राणि पतन्ति) |
| 1.4.25 | fearing, protecting | `चोर + ङसिँ राम + सुँ सीता + अम् रक्षँ + लट् + तिप्` (चोरात् रामः सीताम् रक्षति) |
| 1.4.26 | `परा + जि`, finding unbearable | `अध्ययन + ङसिँ राम + सुँ परा + जि + लट् + त` (अध्ययनात् रामः पराजयते) |
| 1.4.27 | keeping off | `यव + ङसिँ राम + सुँ गो + अम् वृञ् + णिच् + लट् + तिप्` (यवात् रामः गाम् वारयति) |
| 1.4.28 | hiding | `उपाध्याय + ङसिँ राम + सुँ नि + ली + श्यन् + लट् + त` (उपाध्यायात् रामः निलीयते) |
| 1.4.29 | learning from | `उपाध्याय + ङसिँ राम + सुँ अधि + इङ् + लट् + त` (उपाध्यायात् रामः अधीते) |
| 1.4.30 | being born | `गोमय + ङसिँ वृश्चिक + सुँ जनीँ + लट् + त` (गोमयात् वृश्चिकः जायते) |
| 1.4.31 | arising | `हिमवत् + ङसिँ गङ्गा + सुँ प्र + भू + लट् + तिप्` (हिमवतः गङ्गा प्रभवति) |

An affix is written as Pāṇini teaches it, with its nasal vowel. `ङसि`, `सु`, `तुमुन्`, `क्तवतु` or `क्वसु`, and `निर्` or `दुर्` for `निस्` and `दुस्`, give an
error that names the right spelling.
