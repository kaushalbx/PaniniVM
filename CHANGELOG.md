# Changelog

Changes to the PVM language and its tools, newest first. Each entry names the forms a program can now write; the
[language reference](docs/reference/language/README.md) gives each one exactly.

## 0.3.0 — 2026-12-21

- **चुरादि roots without णिच्:** the Dhātupāṭha's gaṇasūtras आस्वदः सकर्मकात् and आधृषाद्वा let the roots from ग्रस् to
  धृष् (10.0279–10.0388) also be conjugated like भ्वादि roots, so their tables list both forms: बर्हयति and बर्हति,
  वारयते and वरते, युयोज beside योजयाञ्चकार, अधावीत् beside अदूधवत्. वृञ्, धूञ्, अर्द, वद and मृष् take both padas then; the
  rest take the parasmaipada.
- **जुगुप्सते, तितिक्षते, चिकित्सति** (3.1.5) and **मीमांसते, बीभत्सते, दीदांसते, शीशांसते** (3.1.6, new): these roots take
  सन् in the senses the Kāśikā names (blaming, forbearing, treating a disease; inquiring, loathing, straightening,
  sharpening), stated with `NINDA`, `KSHAMA`, `VYADHIPRATIKARA`, `JIJNASA`, `VAIRUPYA`, `ARJAVA` and `NISHANA`. That सन् is
  not ārdhadhātuka (Kāśikā on 3.1.7), so it takes no इट्: जुगुप्सिता, अजुगुप्सिष्ट.
- **जीवतात्** (7.1.35, new): with a stated blessing (`ASHIH`), the लोट् endings तु and हि may be replaced by तातङ्:
  भवतात् beside भवतु and भव; being ङित् it takes no guṇa or ईट् (स्तुतात्, ब्रूतात्).
- **Desiderative and intensive stems in the ārdhadhātuka lakāras** corrected: बुभूषिता (was बिभविषता), अबुभूषीत् (was
  अबुभूषत्), तुतुत्सिता, अजिघत्सीत्, बोभूयिता, अबोभूयिष्ट. The इट् of तासि, स्य and सिच् now goes after the सन् or यङ्
  stem, whose अ 6.4.48 drops; 2.4.77, 3.1.55 and the सिच् vṛddhi of 7.2.1 look at the stem, not the root inside it; and
  the new 1.2.10 हलन्ताच्च makes the सन् after तुद्, भिद् and बुध् kit.
- **Causative and passive tables:** `cli --verb-table <root> all --nic` prints the causative, `--karmani` the passive. Checked
  against published tables for a sample of 414 roots, which turned up and fixed:
  - the causative āśīrliṅ (भावयिषीष्ट, क्षमयिषीष्ट; was *भाविषीष्ट), whose stem now always takes इट्;
  - the मित् roots of the Dhātupāṭha's gaṇasūtras: दलिवलिस्खलिरणिध्वनित्रपिक्षपयश्च (क्षपयति, दलयति), ग्लास्नावनुवमां च
    and ज्वलह्वलह्मलनमामनुपसर्गाद्वा with both forms (ज्वलयति, ज्वालयति), स्मरयति and नरयति; णटँ नृत्तौ is not मित् (नाटयति),
    nor the फणादि स्वन् (स्वानयति);
  - 7.4.4 (new) अपीप्यत्, 7.4.5 (new) अतिष्ठिपत्, 7.4.6 (new) अजिघ्रिपत् or अजिघ्रपत्;
  - गापयन्ति and गापयेते (the rules for गा + शप् no longer reach its causative), अद्वेषयन् (3.4.112 only for द्विष् itself);
  - the passive: भूयै, क्षीयै (3.4.92 with यक्), पाविता (the चिण्वद् vṛddhi), no चिण्वद् forms in विधिलिङ् (*भावीयेत), अक्षमि
    and अकामि (7.3.34 by the udātta upadeśa, with the vārttika for कम् and वम्), and क्रन्ता, क्रंस्यते (7.2.36, new).
- **The passive is complete for every lakāra.** The Kāśikā on 6.4.62 says that its इट् does not stand in the way of 6.4.51, so a
  stem in णि has both forms: चोरयिता and चोरिता, अकारयिषाताम् and अकारिषाताम्, and with the new 6.4.93 शमयिष्यते, शमिष्यते,
  शामिष्यते and अशमि, अशामि. Also: लुट् of आ-final roots (दाता, दायिता; it stopped with an error before); हन् (अवधि, अघानि,
  अहसाताम् by the new 1.2.14; वधिषीष्ट, घानिषीष्ट) and अद् (अघासि); गोपाय्यते and काम्यते beside गुप्यते and कम्यते; शय्यते (7.4.22, new);
  भूयते, उच्यते and ख्यायते of अस्, ब्रू and चक्ष्; ऐज्येताम्; अलम्भि beside अलाभि (7.1.69, new); कारयामाहे (7.4.52); the plain
  passive of the चुरादि roots whose णिच् is optional.
- **More causatives**: अर्पयति, ह्रेपयति, व्लेपयति, रेपयति, क्नोपयति (7.3.36 now has all the roots it names); लम्भयति and रम्भयति (7.1.63,
  7.1.64, new); अध्यापयति, with अध्यजीगपत् beside अध्यापिपत् (2.4.51, new); प्रीणयति, धूनयति and पालयति (vārttikas on
  7.3.37); असूषुपत् (6.1.18, new); रोपयति beside रोहयति (7.3.43, new); जागरयति, दापयति of दो, ऐदिधत्, अवेदयन्, प्रच्छ्यात्.
- **Causatives that need a stated sense** (all new): भीषयते or भापयते and विस्मापयते when the causer himself is feared
  (6.1.56, 6.1.57, 7.3.40, `HETUBHAYA`); शातयति when it is not about moving (7.3.42, `AGATI`); वाजयति of fanning (7.3.38,
  `VIDHUNANA`). Without the sense: भाययति, स्माययति, शादयति, वापयति.
- **Desiderative and intensive stems in every lakāra**, compared with published tables: दित्सति, धित्सति, रिप्सते, लिप्सते, शिक्षति,
  पित्सति (7.4.54 with 7.4.58, new); शिश्रीषति beside शिश्रयिषति, and the same for स्वृ, यु, भृ and पत् (7.2.49, new); चिकरिषति and पिपृच्छिषति
  (7.2.75, new); सुषुप्सति; बेभिदिता, बेभिदाञ्चक्रे (6.4.49, new); चञ्चूर्यते and पम्फुल्यते (7.4.87, 7.4.88, new); सोषुप्यते, सेसिम्यते, वेवीयते
  (6.1.19, new); वावश्यते (6.1.20, new); जेघ्रीयते (7.4.31, new); सनीस्रस्यते; देदीयते; पिपासतः (was *पिपीषतः*); अबुभूषन् (was *अबुभूषुः*), बुभूष्यात्, बोभूयेत, मुमुषिषाञ्चकार.
- **सन् on a stem, and यङ् of vowel-initial roots:** the सन् of a चुरादि root follows its णिच् (चुचोरयिषति, अर्तिथयिषते, जिजाययिषति), and आय and
  णिङ् may come before सन् (जुगोपायिषति, चिकामयिषते beside जुगुप्सति, चिकमिषते; 3.1.31). 7.2.49 now has all its roots: दुद्यूषति beside दिदेविषति,
  ईर्त्सति, धिप्सति and धीप्सति (7.4.56, new), ज्ञीप्सति and ईप्सति (7.4.55, new), सिषासति, तितांसति and तितंसति (6.4.17, new), दिदरिद्रासति,
  ऊर्णुनूषति. Also तितरिषति and विवरीषते (7.2.41, new), चिच्यावयिषति and चुच्यावयिषति (7.4.81, new), and अटाट्यते, अरार्यते, अशाश्यते,
  ऊर्णोनूयते by the vārttika on 3.1.22.
- **अध्यगीष्ट** beside अध्यैष्ट, and अध्यगीष्यत (2.4.50, new, with the गाङ् of 1.2.1).
- **योक्ता, रेक्ता, शेष्टा, ज्रेता**: without their optional णिच् these चुरादि roots take no इट्, by the अनिट् kārikās of the Kāśikā on 7.2.10.
- **Pada of सन् and यङ् stems:** दिदृक्षते, जिज्ञासते, शुश्रूषते and सुस्मूर्षते are ātmanepada (1.3.57); शिशत्सति and मुमूर्षति parasmaipada. विवृत्सति
  beside विवर्तिषते, and वर्त्स्यति beside वर्तिष्यते (7.2.59, 7.2.60, new). सोसूच्यते, सोसूत्र्यते and मोमूत्र्यते are derived,
  चेकीयते (6.1.21, new), बम्भज्यते, and जाजायते, सासायते, चाखायते beside जञ्जन्यते, संसन्यते, चङ्खन्यते (6.4.43). Also अण्टिटिषते, अम्बिबिषते,
  तितृक्षति and शिशामयिषते.
- **Causatives of every root**, compared with published tables: अजूहवत् (6.1.32, new), अशूशवत् or अशिश्वयत् (6.1.31, new), अववेष्टत् or
  अविवेष्टत् (7.4.96, new), अजीगणत् or अजगणत् (7.4.97, new), स्फावयति (7.3.41, new), दूषयति (6.4.90, new; with `CITTAVIRAGA` also दोषयति, 6.4.91,
  new), and with `APARALAUKIKA` साधयति (6.1.49, new) beside सेधयति. Also दापयते and मापयति (6.1.50 with पुक्), अच्छाययत्, शाययति and साययति,
  दरिद्रयति, हिडयति, जरयति, क्राथयति, और्णूनवत्, अजुज्यवत्, अचकाणत् or अचीकणत् (काण्यादीनां वा), अपिपेबत्, गोपाययति beside गोपयति, both ज्वलयति and
  ज्वालयति for the second ज्वल्, and दापयाञ्चक्रे. In यङ्: जाहायते, जेगीयते of गा, देदीयाञ्चक्रे, and टेष्ठीव्यते beside तेष्ठीव्यते.
- **Senses for ली, ला and वी, and नुम् of लभ्** (all new): with `SNEHAVIPATANA`, घृतं विलीनयति or विलाययति and विलालयति or विलापयति (7.3.39);
  with `PRAJANA`, गाः प्रवापयति or प्रवाययति (6.1.55); प्रलम्भ but सुलाभ (7.1.67 with 7.1.68), आलम्भ्य (7.1.65), and with `PRASHAMSA` उपलम्भ्य (7.1.66).
- **Stems supplied with their affix** decline by the rules that name it: कर्तारौ, कर्तारम् of a stem in तृच् (6.4.11), दिक् and दिग्भिः of a stem in
  क्विन् (8.2.62, now also before a हलादि ending), सम्राड्भिः of राज् with क्विप् (8.2.36 sets 8.2.30 aside).
- **Warnings for every older form that still runs** (§16.1): `OLDER_LAST_MEMBER` and `OLDER_ARGUMENT_LABEL` (each with its one-ending fix) and
  `OLDER_SLICE`, read from the parsed cases, not the spelling. Membership in the older frame, joining with सृज् and the bare ल्युट् declaration
  no longer run and are listed as retired.
- **A loop step with a present participle** (§19.1.1): `अङ्क + ङि वृधुँ + शानच् + ङि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप्` (अङ्के वर्धमाने
  अङ्कं मुद्रय) runs in each loop step in which अङ्क grew, in both backends; outside a loop it is `WHILE_OUTSIDE_LOOP` (2.3.37).
- **A wish with सन्** (§19.7.1): `… युज् + णिच् + सन् + लट् + तिप्` (योजयिषति) states that an action is wished and runs nothing, in both backends
  (the compiled program used to run it). The warning `INTENT_NOT_DONE` names a wish no later sentence carries out; सन् in a command is the
  error `INTENT_COMMAND`.
- **यङ् on any root that allows it** (§19.6): `क्रम + अम् यु + टा वि + वृजीँ + यङ् + लोट् + थास् ।` repeats the action on its own result until it
  stops changing, as यङ् on कृ already did for a procedure (3.1.22).
- **Passive recall for every root** (§6.3): a past-tense passive of a root not taught only in the ātmanepada recalls an earlier
  action, as a causative did: `सङ्ख्या + सुँ क्रम + ङि नि + क्षिप् + लिट् + त ।`. The compiled program now recalls an action whose participant
  is a named list, active or passive, as the interpreter does.
- **Warnings for older forms** (§16.1): `OLDER_KEPT_RESULT` for `ततः फल + अम् X + ङि स्था + णिच्`, with `ततः X + ङि स्था + णिच्` as its fix, and
  `OLDER_PURVAPARA_ORDER` for `पूर्वस्य परस्य एका कुरु`. The 22 examples that kept a result the older way use the shorter form now.
- **Stems that are roots** (stated with the root and क्विप्, विच् or क्विन्) decline as roots: ग्रामणीः, ग्रामण्यौ, ग्रामण्याम्; स्वभुवौ and सुधियौ (6.4.85,
  new); खलप्वौ (6.4.83, new); गोपाः, गोपौ, गोपः, गोपा (6.4.140, new); श्रियै or श्रिये, श्रियाम् or श्रीणाम् (1.4.5, new, with 1.4.4 and 1.4.6).
- **भाषितपुंस्क neuters** (7.1.74, new): with `BHASHITAPUMSKA`, शुचये beside शुचिने and मधवे beside मधुने.
- **खल्** (3.3.126, new): सुकर, दुष्कर, सुलभ, दुर्लभ, with सु or दुस् stated as the upasarga. ईषत् is not modelled yet.
- **निर्गत, दुर्गत**: the स् of निस् and दुस् before a root is रु (8.2.66), not द् (was *निद्गत*).
- **SandhiKosh lexicon**: kṛt words with two upasargas (समागत, समुत्थित, व्यापृत) and words in खल् are derived forward and recognised.
- **Participles, gerunds and action nouns** compared with published tables for every root: शमक, तमक and क्रमक (7.3.34, new), जनक (7.3.35, new),
  शायक and दाय, रन्धक, रम्भक, लम्भन, जागरक, स्फार (6.1.47, new); वक्तुम्, ख्यातुम्, वेतुम् beside अजितुम्; जरित्वा and जरीत्वा (7.2.55, new), कृडित्वा;
  प्रवाय and प्रज्याय (6.1.41, 6.1.42, new), प्रोष्य, प्रशूय, प्रजग्ध्य, प्रार्त्य, प्रज्ञपय्य; दरिद्रणीय, गृहीति, कीर्णि, लूनि, तृपित, बुन्न; भावन and कृपण
  of causative stems.
- **Neuter nouns in इ, उ and ऋ:** वारिणी, मधुने, कर्तॄणि (7.1.73, new; was वारी, मधुई). The masculine option of 7.1.74 (शुचये) is not given.
- **Case forms corrected:** कर्मणा and नर्मणे (6.4.137 for every conjunct); a stem such as सन्धि, अक्षर or चेतस् is no longer taken for an indeclinable
  because of its last letters.
- **Verb tables page:** the [verb tables](docs/reference/verb-tables.md) now also show each root's causative and passive.
- **ध्वणयति** is ध्वाणयति again: the गणसूत्र's ध्वनि is ध्वन्, not ध्वण्.
- **Faster tables**: listing the optional forms of a word works out each shared step of its derivation once.
- **कल्पयति** (8.2.18): the लत्व of कृप् now reaches the चुरादि कृप् too, as the Kāśikā's कृपेर्धातोः says (was कर्पयति).
- **SandhiKosh with alternatives:** one analysis now stands for each settled word, since the benchmark compares only sounds. The
  13 rows that ran past the limit of 4,096 readings all finish; 9 of them pass.
  With 8,285 noun stems of a published list and more kṛdantas in its lexicon, the UoH corpus passes 6,893 rows (7,786 with
  alternatives), 341 and 364 more than before.
- **Dividing a list** (§7.18): `सूची + अम् त्रि + धा वि + भज् + लोट् + सिप्` (सूचीं त्रिधा विभज) makes three parts, and
  `सूची + अम् द्वि + शस् + सुँ वि + भज् + लोट् + सिप्` (सूचीं द्विशः विभज) makes groups of two. The result is a list of
  lists. The engine gains 5.4.43 संख्यैकवचनाच्च वीप्सायाम्, so द्विशः, त्रिशः and पञ्चशः are derived.
- **Fixed:** `त्रि + धा` was read as a repetition count, so an action with it ran three times. Only `कृत्वसुच्` and
  `सुच्` count repetitions now.
- **One sentence at a time** (§14): `cli` or `cli --repl` keeps names and procedures between entries, waits for the
  `॥` that ends a procedure, and shows each entry's result. The old prompt failed on a procedure.
- **A range is a list of its numbers** (§8.1) for counting, summing, sorting, dividing and taking a member:
  `सीमा + अम् गण् + णिच् + लोट् + सिप्` counts a declared range. Printing it still shows the range.
- **Joining a list of words** (§7): `पद + अम् सम् + डुधाञ् + लोट् + सिप्` joins each word to the next by sandhi, as
  coordinated words already were; `[राम, अवतार]` gives रामावतार.
- **Formatter** (§14): `cli --format file.pvm|directory`, and `--check` for CI.
- **Perfect participles**: a stem may be written with `क्वसुँ` (3.2.107), in any case and gender: `गम् + क्वसुँ + टा` is जग्मुषा,
  `गम् + क्वसुँ + सुँ` of a woman जग्मुषी. `क्तवतुँ` stems now form their feminine too (कृतवती).
- **Verb forms corrected** in readable output, following the Kāśikā: श्वसिति (was श्वस्ति), रोदिति,
  जाग्रति, मिमीते, नेनेक्ति, बबन्धिम, पेचिथ, जग्लौ, सस्मरतुः and many more. अस्, ब्रू and चक्ष् take भू, वच् and ख्या where the grammar asks for it
  (भविष्यति, वक्ष्यति, ख्यास्यति).
- **All ten lakāras checked**, for every root, against published verb tables, and the differences traced to their sūtras: शृणोति (was श्रवति), हिनस्ति (was हिनंस्ति), शेरते,
  पाति (was पिबति), ऋच्छति, गोपायति, कामयते, अवोचत्, अख्यत्, आस्ताम्, एधि, शाधि, पुनातु, चराणि, एधिषीयास्ताम्, म्रियते, मार्ष्टि, भङ्क्तः, तृणेढि, श्यति, यच्छति, अकुटीत्, आर्चिचत्, कीर्तयति, रजति, ईशिषे. Optional forms the grammar allows are
  listed beside them: वेद, स्तवीति, क्राम्यति, अभिदत्, नर्त्स्यति, एष्टा.
- **Verb tables:** `cli --verb-table <dhatu> [lakara|all] [--json]` prints a root's paradigm with every optional form and its accent, and the
  [verb tables](docs/reference/verb-tables.md) page shows the sūtras behind each form.
- **Documentation website:** `mkdocs.yml` and a GitHub Pages workflow build the site from `docs/`.
- The further-forms and the input, conditions and loops reference pages declare what their examples assume, and
  every example there runs; seven examples that need input, a file, or context only a loop gives are named as such.

## 0.2.0 — 2026-12-14

Everything since 0.1.1 (2026-10-29).

### 2026-12-14

- **Documentation** rearranged by purpose: [Learn PVM](docs/learn/README.md), [how-to pages](docs/how-to/README.md),
  the [language reference](docs/reference/language/README.md) split into pages by section, the
  [error codes](docs/reference/error-codes.md), [explanation](docs/explanation/README.md) and
  [internals](docs/internals/README.md). `DocumentationTest` runs every tutorial and how-to program and checks its
  shown output, parses every reference example, runs the 28 that show their output and every example on the
  collection, iteration and further-forms pages after the setup those pages show, and checks links, section
  references and error codes.
- A measure conversion (§19.11) or a pairs sentence (§19.15) may go on with `ततः`; before, each had to stand alone.
- `cli --explain CODE` prints an error code's meaning and section; error messages name it.
- Sets with ऋते and अन्य (§19.13); `न` may deny a `यद्` clause.
- Prohibitions with मा and लुङ्, checked after each sentence and in procedures; `PROHIBITED` (§19.14).
- Every pair of members with `वि + अति` (§19.15); the comparative of two with `तरप्` and `ईयसुन्` (§19.12).
- `cli --trace`, `cli --lsp`, and the standard library files `गणित` and `सूची` (§13).
- Imports (`… + ङसिँ … आङ् + णीञ्`), measure conversion and the Amarakośa's time measures (§19.11).
- Compounds of procedures: tatpuruṣa chains, dvandva, bahuvrīhi names (§19.10); deferred procedure calls (§19.3);
  addressing several parts (§19.9); search over several collections (§19.7); a failed trial restores the state in
  the compiler too (§19.5).

### 2026-12-12 to 2026-12-13

- Blocks, self-tests with `भवेत्` and `cli --test`, value phrases, natural updates, ranges as lists, questions,
  fractions, divisibility, paired placing and kośa questions; in-memory sessions.

### 2026-10-29 to 2026-12-11

See `git log` for details: documents, substring search, compiled input, liṭ and āśīrliṅ,
aorists, negative numbers, kośas, sorting by key, procedure callbacks and the algorithm examples.
