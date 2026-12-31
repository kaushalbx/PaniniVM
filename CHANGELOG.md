# Changelog

Changes to the PVM language and its tools, newest first. Each entry names the forms a program can now write; the
[language reference](docs/reference/language/README.md) gives each one exactly.

## 0.3.0 — 2026-12-21

- **A sentence with all its accents**: `cli --accents "देवदत्त + सुँ पच् + लट् + तिप् ।"` marks each word, दे॒व॒द॒त्तः प॒च॒ति॒, and names the rules: the accent of the word from its root and affixes, that of the sentence
  (8.1), and a prolated vowel where the occasion is stated (`PRASHNANTA`). It takes a `.pvm` file too (§14).
- **More forms of the verbs made of nouns** (§4.2.2): पुत्रीयितुम्, पुत्रीयित्वा, पुत्रीयन्, शब्दायमानः, मुण्डितः, the passive (पुत्रीय्यते, मुण्ड्यते), the causative (पुत्रीययति), the desiderative (पुपुत्रीयिषति), the aorist and
  the perfect (अमुमुण्डत्), and क्विप्: `कृष्ण + क्विप् + लट् + तिप्` कृष्णति, acts as Kṛṣṇa. The editors offer क्विप् after a noun too.
- **A feminine kept before पाश and its like is told from its affixes** (§4.4): `मथुरा + अण् + ङीप् + पाशप् + टाप्` is माथुरीपाशा (6.3.39) and `कठ + ङीष् + पाशप् + टाप्` कठीपाशा (6.3.41), but `पटु + ङीष् + पाशप् + टाप्` पटुपाशा.
- **`यतः` gives the reason of a sentence, and `ततः` may open one** (§19.4). उपरि, अधः, पश्चात्, पुरस्तात् and the other words of 5.3.27–5.3.41 stand without an affix.
- **Whole sentences from the Kāśikā** on case and relation (2.3, 1.4): 53, of which 22 of the first 52 were right at the first run and all are now: तादर्थ्य (यूपाय दारु), what is seen from a palace (प्रासादात् प्रेक्षते), and the like. लुङ् of
  a night just passed spent awake (अहमत्रावात्सम्) and लङ् of what all know and the speaker could have seen (अरुणद् यवनः साकेतम्), by the vārttikas on 3.2.110 and 3.2.111.
- **One for whom an action without an object is meant is sampradāna** (vārttika on 1.4.32): पत्ये शेते.
- **A tenth set of prose**, four longer passages: its first run had 220 of 277 words and 112 of 138 kārakas right; now 271 and 132. From it:
  - what a participle with अस् has of its own (यूयं देशात् आगताः स्थ), सर्व after its noun (सरांसि सर्वाणि), अन्य before one (अन्यत् वनम्), and a time or an adverb after यः (यः प्रातःकाले पठति);
  - **Fixed:** the लङ् of इङ् before a vowel: अध्यैयत, अध्यैयाताम्, अध्यैयि; it gave अध्यायत.
- **Seven more vārttikas**, each in its own file, the two on tense among them: त्रिचतुराः and उपचतुराः (5.4.77), श्वाभस्त्र (7.3.8), विश्वजनच्छत्रम् beside विश्वजनछत्रम् in the Veda (6.1.76), and कपिलक/कपिरक and लघु/रघु where the exchange is allowed (8.2.18).
- **Verbs made of nouns in programs** (§4.2.2): पुत्रीयति `पुत्र + क्यच् + लट् + तिप्`, पुत्रकाम्यति, श्येनायते, शब्दायते, लोहितायति and लोहितायते, मुण्डयति, अभिषेणयति `अभि + सेना + णिच् + लट् + तिप्`, उत्पुच्छयते with णिङ्,
  in every tense, each with what its nouns are to it (छात्रम् पुत्रीयति).
- **`किन्तु` joins two sentences** (§19.4): मेघाः गर्जन्ति किन्तु न वर्षन्ति.
- **The accent of a pluta vowel** (8.2.82–8.2.108): udātta, anudātta or svarita, by the sūtra that made it long.
- **A ninth set of prose**, with verbs made of nouns: its first run had 171 of 193 words and 103 of 120 kārakas right; now all of them. From it:
  - what is left with अप + हृ, and with मुच् (गृहात् अपाहरत्, व्याधेः विमुच्यते), what is longed for with स्पृह (मोदकेभ्यः स्पृहयति), the place with निषीदति, and वर्षासु as a time;
  - स्व takes the gender of its noun (स्वानि गृहाणि), and so do पङ्किल and कुशल, skilled; सूर्ये अस्तम् गते takes no object.
- **Fixed: feminines before तर and तम** (6.3.35, 6.3.43–6.3.45): पट्वितर, ब्राह्मणितर, ब्रह्मबन्धुतर and ब्रह्मबन्धूतर, स्त्रितर and स्त्रीतर, विदुषितर, विदुषीतर and विद्वत्तर. पट्वी used to give पटुतर. माथुरीपाशा, दत्तापाशा, पञ्चमीपाशा,
  मद्रिकाकल्पा, दीर्घकेशीपाशा and कठीपाशा stay feminine (6.3.37–6.3.41), and पाचकजातीया does not (6.3.42).
- **Fixed:** परमाहम्, परमायम् and परमसः, with a pronoun last; गार्गीमात, whose mother is Gārgī; एककृताः; उत्तरपूर्वस्यै beside उत्तरपूर्वायै (1.1.28).
- **16 more vārttikas from the Kāśikā's own examples**, each in its own file: consonants doubled after य् र् ल् व् and before a pause (वाक्क्), when `DVITVA_VISHESHA` is stated; वाच्य, मात्य and पैतृमत्य; तपस्, इष, ऊर्ज, शुचि and शुक्र beside तपस्य, of a month.
- **The Phiṭsūtras have a module of their own** (`phitsutra`): all 87 rules on the accent of words that are not worked out from a root and an affix, one file each. `cli --accent घृत` marks the accent of घृत and names the rule that gives it;
  the gender and the meaning a rule asks for are stated (`--accent कृष्ण MRGA`).
- **Only Pāṇini's own sūtras, if you ask for them**: with `--sutras-only` before or after any command no vārttika is asked, so `हिम + यप्` gives no word. `-Dpanini.vartikas=off` and `PANINI_VARTIKAS=off` do the same (§14).
- **The editors say by which text a word is read**: over `तनुँ + क्त` they show the Aṣṭādhyāyī and that तात of the Uṇādipāṭha is written `तनुँ + उणादि(क्त)`.
- **63 more vārttikas**, each in its own file: पैङ्गाक्षीपुत्रीय, पारदारिक, सौस्नातिक, प्राभूतिक, चातुर्वैद्य, श्वादन्त, अष्टागव, गव्यूति and others. The [list](docs/internals/vartikas.md) now says what each vārttika is about, and has a table by subject.
- **Sūtras that were done in part are done in full.** Each note in the sources that something was missing was tried against the Kāśikā's examples; most were out of date, and these forms are new:
  - all the ready-made compounds of 5.4.77: अचतुर, धेन्वनडुहौ, वाङ्मनसे, अक्षिभ्रुवम्, दारगवम्, पदष्ठीवम्, रात्रिंदिवम्, पुरुषायुषम्, द्व्यायुषम्, ऋग्यजुषम्, महोक्षः, उपशुनम्, गोष्ठश्वः, each only in its own kind of compound (जातोक्षा as a bahuvrīhi);
  - षोढा beside षड्धा, by a vārttika of its own; संघुष्ट and संघुषित, आस्वान्त and आस्वनित (7.2.28); परिषित, निषय and विषय (8.3.70); स्तुवीयात् beside स्तुयात् (7.3.95);
  - प्रतिदीव्ना (8.2.77), पीव्ना, since 6.4.137 keeps the अ only after two consonants; स्त्रीपुमान् and महापुमान् (7.1.89), and पुमान् from पुंस् as from पुम्स्;
  - अयाचिन्, अवादिन्, अकारिन् with नञ् (3.1.134); अभिषेणयति and अभ्यषेणयत् (8.3.65); प्रालम्भि, never प्रालाभि (7.1.69);
  - in the Veda जनिषे, अभ्यमीति and शमीध्वम् (2.4.73, 7.2.78, 7.3.95), and a verb in the other pada when `CHANDAS` is said (3.1.85).
- **Numbers are written by their upadeśa** (§4.1): `पञ्चन्`, `षष्`, `सप्तन्`, `अष्टन्`, `नवन्`, `दशन्`. `पञ्च + शस्`, a warning until now, is the error `SEGMENTED_NUMERAL`, and the editors put in `पञ्चन्`. `नव` is the word for "new" in every number: `नव + शस् वस्त्र + शस्` is नवानि वस्त्राणि.
- **A passive sentence that stays open is named** (§6.3): in `नौ + भिस् वस्त्र + जस् आङ् + नी + यक् + लोट् + झ` the boats may bring the clothes or be what they are brought by. The warning `ROLE_LEFT_OPEN` says so, and the editors offer `करण + भिस्` and `कर्तृ + भिस्` to settle it.
- **The editors show accents**: over a noun they show its accent and the rule that gives it: घृ॒त (फिट् 1.21), गार्ग्य॑ (6.1.197).
- **An eighth set of prose**, verse and the books of the śāstras: its first run had 195 of 210 words and 80 of 97 kārakas right; now 210 of 210 and 91 of 95. From it:
  - several accusatives said one after another are all objects (पत्रं पुष्पं फलं तोयं प्रयच्छति), and a locative goes with a causative of any homonym (सुवर्णं वह्नौ तापयित्वा);
  - क्त of श्रि, आप्, पद्, स्था and the other roots of 3.4.72 speaks of the doer where an accusative stands by it (अहं देहम् आश्रितः);
  - अन्य, इतर and अपर take the gender of what was named before in the same case; सर्वे standing alone is everyone, and सर्वम् everything; भद्रम् and कल्याणम्, good fortune, are neuter.
- **A seventh set of prose**, letters and one longer story: its first run had 202 of 249 words and 110 of 145 kārakas right; now 250 of 250 and 144 of 145. From it:
  - प्रतिदिनम्, यथाशक्ति and their like, चित् and चन, and कुतस् with its स् are indeclinables of a program;
  - `यदि … तदा` says the same as `यदि … तर्हि`, and the verb of a यद् clause may be ātmanepada (यः निधिं लभते);
  - the one told, written to or sent to (पत्ये अकथयत्, मित्राय पत्रम् अलिखत्), both objects of वद् (राजानं सत्यम् अवदत्), what is given out of something (कलशात् अर्धम् अददात्) and मासात् परम् have their kārakas;
  - मयि विश्वासः करणीयः is a statement and no work put off; सुवर्णम्, gold, is neuter.
- **ल्यु, णिनि and अच् when they are stated** (3.1.134): नन्दन, रमण, ग्राहिन्, स्थायिन्, पच, देव, कोप. A root of 3.1.135–3.1.144 keeps the affix of its own sūtra.
- **Fixed on Windows:** Sanskrit typed as an argument of `cli` arrives as it was typed. Java used to turn it into `???`.
- **Fixed:** a noun made a verb with णिच्, सन् or क्यष् keeps its own meaning and vowel (लोहितायति); कानच् has its forms with न and ण (सुषुवाण, चक्राण, चिक्यान); the accents of द्युभ्याम् and पञ्चभ्यः before भ्याम् and भ्यस् (6.1.180, 6.1.183).
- **Fixed:** पुंस् as a first member is पुम् (पुंगवः, पुंस्कोकिलः, 8.2.23); पुनर्भू has पुनर्भ्वम् and पुनर्भ्वः (6.4.84); क्विप् is given after any upapada (शास्त्रकृत्, वेदविद्, 3.2.76).
- **Uṇādi words in programs** (§4.4): `वा + उण् + सुँ` is वायुः and `वसँ + ष्ट्रन् + सुँ` वस्त्रम्. Where the Aṣṭādhyāyī gives that root the same affix, the marker `उणादि` asks for the Uṇādi word: `तनुँ + क्त` is तत, `तनुँ + उणादि(क्त)` तात. The word can hold a value and be asked for its sūtra; an affix that no Uṇādi sūtra gives the root is the warning
  `AFFIX_NOT_TAUGHT`. The editors offer the affixes after a root and show each word with its accent, sūtra and sense.
- **Every sūtra of the Uṇādipāṭha has a rule**, written from the source text, one file each: 748 sūtras and 1,803 words (करेणु, वरुण, भूमि, शिरस्, मङ्गल, सिंह, मयूर).
  Each word is derived from its root and affix by the rules of the Aṣṭādhyāyī and compared with the source. The older rules whose numbers and wording did not match the source are gone,
  so `--unadi pair कृ मनिन्` now gives कर्मन् (4.144). The words whose gender the source gives are known to programs as nouns.
- **Senses of words from the Amarakośa**: 143 lines name tools, limbs, states, places and qualities, each with the line it stands in. They tell the means from the doer (परशुना वृक्षः छिद्यते) and the place gone to from what is
  studied there, in place of lists written by hand.
- **More kārakas from the case alone**: नीडेभ्यः उड्डीयन्ते and पुष्पेभ्यः मधु सञ्चिन्वन्ति (what is left), हितम् with the dative, and a tool beside a causative form (लोहकारः मुद्गरेण लोहं ताडयति). A sixth set of prose had 229 of 246 words
  and 144 of 158 kārakas right at its first run; now all of them.
- **Fixed:** उड्डीयते has its ष्टुत्व (8.4.41); it was joined as उद्डीयते. अल्पाक्षर and other compounds with a joined vowel take the gender of the last member (2.4.26).
- **Every affix the grammar teaches can make a word in a program** (§4.4): `गर्ग + यञ् + सुँ` is गार्ग्यः, `अश्व + ठक् + ङीप् + सुँ` आश्विकी, `कुम्भ-डुकृञ् + अण् + सुँ` कुम्भकारः, `नृतीँ + ष्वुन् + सुँ` नर्तकः. The affix is
  written and its sūtra makes the word; an affix that no sūtra gives there is the warning `AFFIX_NOT_TAUGHT`. A word in त्व, तल्, अण्, इञ् or छ used to be said without its affix, and now has it.
- **Editors offer the affixes of a stem**: after `गर्ग + ` the plugin and the language server list each affix that a sūtra gives गर्ग, with the word and the sūtra (यञ्: गार्ग्य · 4.1.105).
- **The sense of an affix can be stated, and a word asked how it was made** (§4.4): `संस्कृत + ङि अर्थ + ङि दधि + ठक् + सुँ` is दाधिकः by 4.4.3; `गर्ग + यञ् + ङस् सूत्र + अम्` gives `4.1.105 गर्गादिभ्यो यञ्`,
  `सूत्र + शस्` every such sūtra and `अर्थ + अम्` the sense, गोत्र. **Editors** offer the kṛt affixes of a root too, and show the sense of each affix. The list for a new stem comes in about half a second, not three to five.
- **A sense can be stated by its verb** (§4.4): `दिवुँ + लट् + तिप् इति अर्थ + ङि अक्ष + ठक् + सुँ` is आक्षिकः, one who plays with dice.
- **Roots of the कण्ड्वादि list with यक्** (3.1.27): असूयति `असु + यक् + लट् + तिप्`, कण्डूयते, महीयते, with their participles, gerunds and passives.
- **What ought to be done, as a statement** (§19.3): अतिथिः सर्वदा पूजनीयः no longer has to say where its result goes. Only work a program does must.
- **`AMBIGUOUS_ATTACHMENT` shows both readings** of पठितुं वेदं गच्छति, each with a sentence that has only that one.
- **Vocatives have their own form**: `हे भगवत् + सुँ` is said हे भगवन् (2.3.47, 6.1.69), not हे भगवान्.
- **46 more vārttikas, found from the Kāśikā's own examples of them**, each in its own file: पीतक, डाकिनी, शतरुद्रीय, आचार्यभोगीन (with न), आश्म, वैहीनरि, दौष्क, देवदत्तीय and बृहस्पतिक; हेमन्तशिशिरवसन्ताः,
  युधिष्ठिरार्जुनौ and दण्डपाणिः in their own order; प्राप्तजीविकः, अप्सुयोनिः, कुक्कुटाण्डम्, महाघासः, तिमिङ्गिलः, अन्यत्कारकम् and सीमन्तः; आदून, विगून, ईर्ष्यियिषति and संपश्यते. A compound in अर्थ
  now has its feminine: ब्राह्मणार्था यवागूः.
- **The vārttikas are arranged like the sūtras**, in `vartika/adhyaya1/pada1` and so on, and the comment on a sūtra names the vārttikas on it.
- **Fixed in the IntelliJ plugin:** completion no longer loses the root where the word being typed ends in a vowel sign like ि or ा, and the affixes of the Uṇādipāṭha are offered after their root.
- **99 more vārttikas the Kāśikā quotes**, each in its own file: राजवर्चसम्, विग्रः, पुष्यनेत्रा, द्विभूमः, लोहितोदः, पचेलिम, चलाचल, तादृक्ष, तिलपेज, गोयुग, अलाबूकट, अश्वति and the rest. **[A list of every
  vārttika it quotes](docs/internals/vartikas.md)** says which have a rule, which are shown by a test and which are open.
- **Fixed:** प्रणिनाय has its ण (8.4.14); उद and not उद् stands for उदक before a member that begins with a consonant (उदवाहन, उदबिन्दु, 6.3.57–6.3.60), and पद for पाद in पदोपहत (6.3.52).
- **A fifth set of prose**, of the śāstras and of dialogue: its first run had 171 of 230 words and 83 of 118 kārakas right; now all of them.
- **Faster tests:** the lists of participles are derived by a step of their own in half the time, and a change to a kṛt rule of a sense, a taddhita or a compound no longer makes them old.
- **ण in names** (8.4.3): a name whose first member ends in a vowel now has it too, as in खुरणाः and खरणाः. Before, it was given only where vowels
  met or the word was joined by hand. **Fixed:** सैनापत्य and पौरोहित्य keep the vṛddhi of 7.2.118.
- **29 vārttikas the Kāśikā quotes** (new), each in its own file and counted apart from the 3,983 sūtras: अक्षौहिणी, स्वैर, प्रौढ, शकन्धु, वायसविद्यिक, श्राविष्ठीय, आक्शातुम् beside आख्यातुम्, विहग, भगन्दर, शयालु and others.
- **The Kāśikā's own examples as a test** (`KashikaExamplesTest`): 313 rows on sandhi, ṣatva and ṇatva and 746 of verbs, nouns, kṛt words and taddhitas, with the engine faults they showed put right.
- **What a sentence says keeps its particles**: एव, and the च of a second clause (मेघाः गर्जन्ति मयूराः च नृत्यन्ति), are no longer dropped. पूर्व beside a word for a quarter is a pronoun (पूर्वस्यां दिशि, 1.1.34), शर is masculine and पर्ण neuter.
- **A question about a word typed alone** at the command line (`राम + ङस् तृतीया + अम् …`) is now answered with the form; it used to give back the question's own word.
- **A fourth set of prose**: its first run had 274 of 294 words and 141 of 167 kārakas right; now 294 of 294 and 161 of 166.
- **Every sūtra of the Aṣṭādhyāyī is registered**: 3,983 in the Kāśikā's numbering. New in this round:
  - sounds and doubling of 6.1, 7.4 and 8.2–8.4, with the ways of Śākaṭāyana, Śākalya and the teachers (अर्क beside अर्क्क, कयास्ते beside क आस्ते);
  - accents of single words (6.1.160–6.1.221), of compounds before अञ्च्, and of a word that belongs with a vocative (2.1.2: परशुना वृश्चन्);
  - names and limits of 1.1, 1.2 and 1.4: pronouns optional before जस् (प्रथमे, प्रथमाः), गति and कर्मप्रवचनीय words (पुरस्कृत्य, अस्तङ्गत्य), one word left for several (1.2.64–1.2.73), and what stays in one case (निष्कौशाम्बिः);
  - बहुखट्वकः beside बहुखट्वाकः and बहुखट्वः (7.4.15).
- **`cli --coverage` counts right**: vārttikas are no longer counted as sūtras, and the total is the 3,983 of the numbering in use, not 3,959.
- **A third set of prose**: its first run had 382 of 397 words and 189 of 219 kārakas right; now 397 and 219. The second set is right throughout (396 and 243), with यः … सः … read as one sentence.
- **What an action is for, checked** (§19.19): besides a comparison, a `तुमुँन्` clause can aim at a state (द्वारं पिहितं कर्तुम्), a size (राशिं त्रितयं कर्तुम्) or a member (राशौ त्रीणि कर्तुम्).
  Where it has not come about the sentence fails with `PURPOSE_UNMET`.
- **`भवेत्` tests membership** (§9.5): `सूची + ङि एक + सुँ भू + लिङ् + तिप्`, also with `न`.
- **A fold's first value** (§7.6) is said with शून्याद् आरभ्य: `शून्य + ङसिँ आङ् + रभँ + ल्यप् सूची + अम् योग + टा …`. The dative still runs, with the warning `OLDER_FOLD_START` and its fix.
- **Plugin:** *Say what this is for, and check it…* writes such a purpose; an error code in the console links to its explanation; `भवतु` between two names already set gets a hint that offers स्थापय.
- **Taddhitas of 4.1–5.4** (339 sūtras new): गौधेर, कौलेयक, नड्वत्, शाद्वल, पाशुक, वासुदेवक, गार्हपत्य, नाव्य, पथिक, विद्याचण, कर्णजाह and many more, each in the sense the speaker states.
  7.4.13 is new as well (नैषादकर्षुक).
- **The rest of the taddhitas of 4.1–5.1** (about 220 sūtras new):
  - descendants: गोत्र and युवन् told apart by who is alive (4.1.162–4.1.167: गार्ग्य, गार्ग्यायण), गार्ग beside गार्गिक in blame, पाञ्चाली but शूरसेनी with no affix (4.1.176–4.1.178);
  - places and times: शाकलिक, आङ्गक, काच्छ, आरीहणकीय, पर्वतीय beside पार्वत, हैमन, पूर्वाह्णेतन, द्विवर्षीण beside द्विवार्षिक;
  - affixes that go by लुक् or लुप्: आमलक the fruit of the आमलकी, पञ्चाल the land, पञ्चकपाल, अष्टक, कठ, and with 1.2.49 the feminine affix of the stem goes too;
  - numbers and measures: द्विनिष्क beside द्विनैष्किक, and विंशति, त्रिंशत् … शत as 5.1.59 gives them;
  - the Vedic ones, 4.4.111–4.4.144: पाथ्य, सगर्भ्य, अग्रिय, रेवत्य, नभस्य, सोम्य, सर्वताति, शिवताति.
- **The feminines of 4.1.7–4.1.81** (new), with a benchmark of 306 words: धीवरी, पञ्चपूली, मनायी, इन्द्राणी, चन्द्रमुखी beside चन्द्रमुखा, वामोरू, युवति.
- **Accents of compounds** (89 sūtras of 6.2, new) and of the new taddhitas.
- **The rest of the taddhitas of 5.2–5.4**: अवटीट, निबिड, चिपिट, चूडाल beside चूडावत्, अश्वक, and the endings of compounds. None of 5.2, 5.3 and 5.4 is missing now.
- **Kṛt, verb and tense rules of 3.1–3.4** (new): none of the four pādas is missing. `KrtSensesTest` has 1,037 words, each with the sūtra that gives it.
- **Which pada a verb takes** (1.3.12–1.3.93): each rule is a sūtra of its own, and the speaker states the sense where the rule asks for one: संगच्छते, उदायत, कारयते beside कारयति. A desiderative of a causative takes the pada
  the causative had (1.3.62).
- **Compounds of 2.1, 2.2, 2.4 and 6.3** (new): the benchmark of compounds has 561 rows.
- **The aṅga rules of 6.4, 7.1, 7.2 and 7.3** (new), all of them: जरसा beside जरया (7.2.101), क्षुब्ध, धृष्ट beside धर्षित, पूर्ववार्षिक, सौहार्द, न्यङ्कु and भोज्य beside भोग्य, and the Vedic त्राध्वम्, ससनिवांसम्, अक्षाः and ददत्.
  1.2.4–1.2.26, which say what is कित् and what is not, are sūtras of their own.
- **Fixed on the way:** a compound with टाप् after its last member keeps the affix (तदुत्तराभिः), आत्मनेपद comes by 6.3.7 and not 6.3.6, and उवाय stands beside ववौ again (2.4.41).
- **A second benchmark of prose**: 101 new sentences. The first run had 344 of 394 words and 198 of 243 kārakas right; after the corrections made then, 390 of 396 and 235 of 243.
- **A benchmark of story prose** (`ProseBenchmarkTest`): 160 sentences with every word and kāraka judged by hand. The first run had 502 of 577 words and 274 of 343 kārakas right; now it is 573 of 573 and
  340 of 340, after corrections to the engine and to the data.
- **Faster:** the lists of derived participles are kept between runs and made again only when the engine that derives them changes.
- **An account book** ([`projects/aya-vyaya`](projects/aya-vyaya/)): a larger program in three files that reads a day-book, reports
  bad lines, totals by person and month, checks itself and saves a report.
- **Taking chosen members out of a list** (§7.10.1, 1.4.24): `क्रम + ङसिँ त्रि + शस् निस् + हृ …`.
- **`अन्यथा` after a `ततः` chain** (§9.4), **an empty list of kośas or lists** (§6.1), a cause written **`ऊन + त्व + ङसिँ`** (§19.8), and
  a procedure returning a value worked out in its sentence (`फल + सुँ सूची + ङस् योग + सुँ असँ …`).
- **One written numeral and the parts of a fraction** may have up to a thousand digits (§7.16).
- **Adverbs of place, time and manner** (5.3.4–5.3.25, 7.2.105, new): अतः, अत्र, परितः, अभितः, इह, क्व, सदा, सर्वदा, एकदा, कदा, यदा, तदा,
  तदानीम्, इदानीम्, अधुना, एतर्हि, कर्हि, तर्हि, यथा, तथा, इत्थम्, कथम्, अद्य, सद्यः, पूर्वेद्युः, परुत्, ऐषमः and the rest of the Kāśikā's examples are derived.
- **Sandhi sūtras 6.1.134, 6.1.136 and 8.3.44** (new), the last three for ordinary Sanskrit: सैष दाशरथी रामः; समस्करोत्, पर्यष्करोत्, संचस्कार,
  and with the vārttikas on 7.2.13 and 7.4.10 संचस्करतुः, संचस्करिथ; सर्पिष्करोति beside सर्पिः करोति. **Fixed:** joining an upasarga to a
  form with अट् (सम् + अकरोत्) no longer fails, and अकृत and अकुरुत can be joined.
- **The Vedic sandhi sūtras of 6.1 and 8.3** (23 new, with 4.4.110): शिरो अपश्यम्, उरो अन्तरिक्षम्, महाँ असि, हरिवः, वाचस्पतिम्, दिवस्परि,
  न्यसीदत् beside न्यषीदत्. They act only where the text is said to be Vedic, a ṛk or a yajus. In ordinary speech too, the address of
  भवत्, भगवत् and अघवत् may now be भोः, भगोः, अघोः (8.3.1, vārttika), and त्यद् gives स्यः (7.2.106). **Fixed:** the न् of नॄन् no longer
  becomes ण् (8.4.37).
- **Taddhita affixes** of 4.2–5.2 (new): the affix follows from the sense the speaker states, and `TaddhitaEngine.deriveAll` gives every form: माथुर, दाधिक, दन्त्य, पञ्चम.
- **Kṛt affixes** of 3.2 and 3.3 (new): words with a noun before the root (कुम्भकार, कर्मकर, वृत्रहन्, स्तनंधय, प्रियंवद), habitual agents (अलंकरिष्णु, भिक्षु, घातुक, भास्वर) and
  nouns of action and result (पाक, यज्ञ, इच्छा, निहव, नीवार, संघ). `KrtSenseEngine` takes the root, the sense and the words said with it.
- **Kṛt affixes on made stems** (new): a root with सन् or यङ्, or a noun with क्यच्, काम्यच् or यक्: चिकीर्षु, चिकीर्षा, यायजूक, यायावर, पुत्रीया, पुत्रकाम्या, कण्डूया.
- **Vedic kṛt affixes** (new), when the speaker says the word is Vedic: गोसनि, तुरासाह्, हव्यवाहन, अब्जा, सुदामन्, पपि, ततुरि, मित्रयु, सूपसदन.
- **More kṛt words** (new): participles by sense (पवमान, अधीयत्, द्विषत्, अर्हत्), क्त for the present (मत, इष्ट, पूजित), words from जु (जवन, प्रजविन्, जूति), words taught
  ready-made (उपेयिवस्, अनूचान, उष्णिह्, कीर्ति), and व्यावक्रोशी, सांराविण, कामदुघ, ईषदाढ्यंकर.
- **Kṛt words that usage decides** (3.2.75, 3.3.2, 3.3.113, new): वर्त्मन्, चर्मन्, दानीय, प्रपतन, पादहारक, and any other root when the speaker states the affix (यज्वन्).
- **उन्नाय and उच्छ्राय** now come first, before the rarer उद्नाय and उच्श्राय (8.4.45, 8.4.63).
- **Finished words** keep their inside when they are joined: आप्रपदम् + प्राप्नोति no longer gives प्राप्णोति. An anusvāra inside one may stay (संगतिः or सङ्गतिः), and
  संयोग declines as संयोगः.
- **तसि after a noun** (5.4.45, new): ग्रामतः, चोरतः, अध्ययनतः. **सदृश, अन्यादृश, ईदृश, कीदृश** join तादृश under 3.2.60.
- **SandhiKosh**: more rows pass in every run and none is lost: Aṣṭādhyāyī 1,916 (2,331 with alternatives) of 2,700, UoH 7,500 (8,418) of 9,368. Compounds and negations of known stems are
  recognised. Up to 50 of the added rows per run come from comparing तद् अपि and तदपि as one.
- **The sandhi sūtras that were still missing** (new): long vowels in close contact in a ṛk (तू नः, अत्रा गौः, विद्मा हि, एवा ते; 6.3.133–6.3.136) and before मतुप् and वलच्
  (अमरावती, शरावती, अश्वावती, कृषीवल, दन्तावल; 6.3.118–6.3.120, 6.3.131, 5.2.112, 5.2.113), ओषधीभिः (6.3.132), साढ्वा and साढ्यै (6.3.113), द्व्यह्नि and द्व्यहनि beside द्व्यह्ने (6.3.110),
  पृषोदर and its like (6.3.109), and राजनि beside राज्ञि (6.4.136). मुनि before मतुप् in a name is now मुनीवत्. 6.1.80, 8.4.48, 8.4.49 and 8.4.67 are sūtras of their own.
- **Participles in शतृ and शानच्** (3.2.124) for every class of root and for the thing done: भवत्, सुन्वत्, रुन्धत्, चोरयत्, कुर्वाण, भुञ्जान, आसीन (7.2.83), शयान (7.4.21), क्रियमाण, कथ्यमान, कारयत्.
  A program may write `भू + शतृ + सुँ` (भवन्) and `डुदाञ् + शतृ + सुँ` (ददत्, 7.1.78).
  Their feminines and neuters are derived too (7.1.79–7.1.81): भवन्ती, तुदन्ती or तुदती, कुर्वती, ददती, कुर्वाणा; भवन्ति, ददति or ददन्ति. In a program: `भू + शतृ + ङीप् + सुँ` (भवन्ती).
- **Future participles** (3.3.14): करिष्यत्, गमिष्यत्, दास्यत्, करिष्यमाण; the feminine is करिष्यन्ती or करिष्यती. A program writes `डुकृञ् + लृट् + शतृ + सुँ` (करिष्यन्). **Fixed:** the लृट्
  was ignored when such a word was shown, so it came out as the present कुर्वन्.
- **Both forms of a noun**: where the grammar allows two, a derivation certificate and the plugin's tool window name the other one (तुदन्ती, also तुदती), as they already did for verbs.
- **More words found by the sandhi analysis**: neuters in अस् (यशः, शिरः), सन्तः, feminines in a stop (समिधः, सरितः), संस्कार and परिष्कार with सुट् (6.1.137), स्वीकार with च्वि, पुरस्कार and नमस्कार (8.3.40),
  एकाच् and other compounds that end in a stop, प्रागभाव, and the habit words of 3.2.134–3.2.177 (विदुर, नश्वर). **Fixed:** लुब्ध and रिष्ट take no इट् (7.2.15, 7.2.48), and Uṇādi affixes in न् are no
  longer read as having ण् (कठोर, not काठोर).
- **Irregular nouns and pronouns** (29 sūtras new, among them 7.1.25, 7.1.27–7.1.33, 7.1.84–7.1.88, 7.1.92, 7.1.93, 7.2.86–7.2.97, 6.4.127, 6.4.133): all of
  अस्मद् and युष्मद् (मया, मह्यम्, अस्माकम्), तैः, कैः, अमुना, अन्यत्, सखा, सख्यौ, पत्यौ, पतयः, पन्थाः, पथा, यूना, शुना, मघोना, अर्वन्तौ, वृत्रघ्ना, द्यौः, रायः, नावम्,
  अनडुद्भ्याम्, दोषा, माभ्याम्, महान्ति, अहःसु, कति, श्रियै, धियः, भुवः, भ्रुवः. PVM had written wrong forms for these without a warning.
- **A benchmark of whole paradigms** (`FormBenchmarkTest`, `PvmFormBenchmarkTest`): 4,213 noun and pronoun forms, 17,683 verb forms, 434 kṛdantas and 134 PVM sentences, with
  the right forms written from the grammars and not from the engine. All are right now. **Fixed** by it: हे नदि, हे वधु, हे अम्ब (7.3.107, new), हे महन्, हे विद्वन्; तिसृणाम्, चतसृणाम् (6.4.4, new) and नृणाम् (6.4.6,
  new); द्यौः; उपानत्, धूः, आशीः, परिव्राट्; भुङ्क्ते (1.3.66); शिष्यते; चोरित, चोरयितुम् (3.1.25 before every affix); राज्ञी, शुनी, मघोनी.
- **Source and purpose in PVM** (§19.19): the ablatives of 1.4.24–1.4.31 and `तुमुँन्` clauses are documented. **Fixed:** an infinitive now takes all of an object joined by `च` (before,
  `द्वि + औट् त्रि + शस् च युज् + णिच् + तुमुँन् पञ्चन् + शस् मुद्र् …` printed "द्वि त्रि" and not पञ्चन्); निलीयते, अन्तर्धत्ते, रक्षति and उद्विजते get their apādāna (नि + ली + श्यन्, उद् + ओँविजीँ + शः); शक् is शक्नोति; पराजयते, विजयते and
  सन्तिष्ठते take the pada of their upasarga; पत्रम् and सूत्रम् are neuter.
- **A misspelt affix is named**: `ङसि`, `सु`, `तुमुन्`, `क्तवतु`, `क्वसु`, `निर्` and `दुर्` give an error that says how to write them.
- **A harder form benchmark**: 1,031 more noun forms, 8,928 more verb forms (desiderative, intensive, causative, passive), 152 taddhitas and 127 compounds. **Fixed** by it: अनडुद्भ्याम्, मधुलिट् when no root is stated,
  क्रोष्टरि; compounds whose first member ends in a consonant (वागीश, not वाजीश; जगद्गुरु, दिग्गज, अहर्गण); महाबाहु and महायशस्; विशालाक्ष (not विशालाक्ष्य);
  विद्वत्तर, राजत्व, वाक्त्व.
- **Sūtras** (14 new): 1.1.13 (अस्मे इति), 2.4.17 and 4.1.21 (त्रिलोकी, पञ्चपूली; a द्विगु in अ is now feminine unless another gender is stated), 2.4.29 (द्व्यहः, त्रिरात्रः), 4.1.114, 4.1.120, 4.1.122
  (वासुदेव, वैनतेय, आत्रेय), 4.2.31 (वायव्य), 4.2.116, 4.2.123 (काशिक, पाटलिपुत्रक), 4.3.18, 4.3.60 (वार्षिक, आध्यात्मिक), 4.4.24 (लवण), 7.1.99 (हे अनड्वन्). 4.1.95 now takes every stem in अ (दाक्षि).
  8.2.72 does its own work inside a word too; it was part of 8.2.66 and 8.2.31.
- **8.2.70 and 8.2.71 are sūtras of their own** (अम्नरेव, भुवरिति): they were an option inside 8.2.66, so a caller who picks the र् now names 8.2.70 or 8.2.71. **Fixed:** a later word
  of the same sentence no longer loses its रुँ when one of them has acted.
- **Fixed: sentences of three or more words joined at once.** The vowel rules and the उ for रुँ read only the last two words: यशस् मनस् गच्छति gave यश मनो गच्छति, not यशो मनो गच्छति, and
  सीता अत्र गच्छति gave सीतत्र, not सीतात्र. Every boundary now has the sandhi its two words have alone.
- **PVM words**: सर्वस्यै and सर्वासाम् (not सर्वायै), धीमान् and पठन् for a bare धीमत् and पठत्, पठितवती (not पठितवतीन्), सभायाम्, सेनया, लज्जया (they had stayed as written), बालौ (not बाले), श्वः and पुनः
  (not श्वस्, पुनर्), and a participle takes the gender of its noun: रामेण फलम् खादितम्.
- **अस्थि, दधि, सक्थि and अक्षि** (7.1.75, new): दध्ना, अस्थ्ने, अक्ष्णः, and दध्नि or दधनि. They had been declined like वारि (दधिना).
- **Words that are spoken of** (1.1.68): a pronoun named as a word declines as any stem, so the sandhi analysis reads the sūtras' इदमः, अदसः, किमः, अस्मदः; a root named in ई or ऊ keeps its इयङ् and
  उवङ् (भियः, ब्रुवः). The pronouns themselves keep their own forms (अस्य, अमुष्य).
- **More compounds in the sandhi analysis**: with a prefix (विमल, निर्धन, स्वल्प; 2.2.18), of another thing's gender (प्रियदर्शनः, महातेजाः, दशग्रीवः; 2.2.24, 1.2.48), names by a mute letter (टित्, ट्वित्), and words
  the sūtras give ready made (कारस्कर, हरिश्चन्द्र, क्षुब्ध). **Fixed:** two avagrahas written together (ऽऽ) stay two when a final स् becomes रु.
- **Faster word lists**: the derived participle lists are kept on disk by the tests and the benchmark, and derived again only when the engine or its data changes.
- **Also new:** बहुशः, अल्पशः, पादशः (5.4.42, 5.4.43), त्याज्य (7.3.66, vārttika), and सोढ्वा, लुब्ध्वा beside सहित्वा, लोभित्वा (7.2.48). **Fixed:** हविषा and धनुषा have their ष्, and a
  न् before ल् inside a sentence keeps its chandrabindu on the vowel (ताँल्लोकान्, 8.4.60).
- **A purpose that is checked** (§19.19, 3.3.10): `अङ्क + अम् दशन् + भिस् सम + अम् डुकृञ् + तुमुँन् अङ्क + अम् एक + टा वृधुँ …` (अङ्कं दशभिः समं कर्तुम् अङ्कम् एकेन वर्धय) adds one and then fails with
  `PURPOSE_UNMET` if अङ्क is not ten; `अन्यथा` catches it.
- **An adjective takes the gender of its noun** when a sentence is spoken: शुष्काणि पत्राणि, शुष्का लता, सुन्दरी नदी. **Fixed:** in उपाध्यायात् रामः अन्तर्धत्ते राम is the agent.
- **More taddhitas** (4.1–5.4, new sūtras): भ्रातृव्य, पैतृष्वस्रीय, राजन्य, मानुष, पौंस्न, कौशेय (4.3.42), प्रावृषेण्य, त्रापुष, विश्वजनीन, गाण्डीव, नेदीयस्, श्रेयस्, ज्यायस्, विद्वत्कल्प.
- **More compounds**: अहिनकुलम् (2.4.9), अपथम् (2.4.30), बहुमालः (1.2.48), द्विपदः (6.4.130), वाङ्मनसम्, स्त्रीपुंसौ, अहोरात्रः, अग्नीषोमौ. **Fixed:** इन्द्राग्नी keeps its न्; शत्रुघ्न is no longer शत्रुघ्ण.
- **The form benchmark again**: 537 checks of taddhitas, 434 of compounds and 997 accents, and the desiderative and intensive in every lakāra. **Fixed** by it: the accent of आत्मनाम्.
- **Kārakas**: `अन्तिम` qualifies its noun, a genitive belongs to the noun after it and not to `सम` when an instrumental is written, and the instrumental beside the object of a causative of motion is the means.
- **Stems made in two ways**: `SubantaEngine.readings` gives धावन् and धावान् for धावत्, भूयान् and भूयः for भूयस्.
- **Words said twice** (8.1.1–8.1.15, new): पचतिपचति, ग्रामोग्रामः, उपर्युपरि, एकैकम्, पटुपटुः, अन्योऽन्यम्, with their accent (`DvirvacanaEngine`).
  An address said twice may end in a pluta vowel (चौरचौर३, 8.2.95; माणवक३माणवक, 8.2.103).
- **Feminine stems in ङी** lose their last अ, and सूर्य, अगस्त्य and मत्स्य their य too: सौरी, आगस्ती, मत्सी (6.4.149, 6.4.148).
- **The accent of a sentence** (8.1.17–8.1.74, new): `SentenceAccent` says where a verb or a vocative loses its accent and where it keeps it, and gives वाम्, नौ, वः, नः, ते, मे,
  त्वा, मा for युष्मद् and अस्मद्. It replaces `WordAccent.sentence`. 6.1.120 and 6.1.121 take their accent from it: रुद्रेभ्यो अवपथाः, but यद्रुद्रेभ्योऽवपथाः.
- **Stems known by name**: सुधी, स्वभू, गोपा, दिश्, सम्राज्, गिर्, पुर्, अप् (अद्भिः, 7.4.48), stems in तृ and ईयस् now decline as they should without being told their affix;
  अमुमुयङ्, अदमुयङ्, अदद्र्यङ्. New desideratives: ऊषिषते, ईषिषते, अचिक्षिषति, ऋचिक्षयिषति. **Fixed:** ऋक्षि keeps its इ (ऋक्षिणोति).
- **IDEA plugin** (§15): debugging with breakpoints and steps; `भवेत्` checks in the test panel; running a program compiled; a tool window with the
  derivation, kārakas, forms and reading of what is at the caret, and a sūtra search; typing Devanāgarī with Roman letters; templates;
  errors that explain their code; warnings that can be settled in a comment; Go to Symbol; a settings page. Checks and hints are worked out
  in the background. *Reformat Code* now gives what `cli --format` gives, so sentences that share a line stay together.
  Alt+Enter changes a word's case, number, person or lakāra, turns a sentence passive or active, adds a kāraka its verb can take and
  imports a called procedure; *Extract Method*, *Inline* (also of a procedure with inputs, defaults or a stated result) and *Rename* work on sentences, procedures and values; breakpoints take
  conditions, values can be changed while a program is held and are shown beside the code; a test run marks the sentences it did
  not reach; a sūtra's number in a comment or in output is a link.
- **Passive sentences** (§6.3): अङ्कः एकेन वर्ध्यताम् and अङ्कात् एकम् अपनीयताम् change a name as the active does. Where an instruction
  declares its means, an instrumental beside it is the करण in the passive and the causative too, not the agent (1.4.42, 2.3.18). Agents joined by
  च are read as agents in the passive. Where nothing else tells an instrument from the agent the sentence may say it: रामेण यन्त्रेण करणेन फलं खाद्यते,
  or रामेण कर्त्रा (1.4.42, 1.4.54). An instruction may name its means the same way: अङ्कम् एकेन करणेन वर्धय.
- **`cli --test`** (§9.5) names every check that does not hold, with its line; before, it stopped at the first.
- **Faster derivations:** a sūtra that did not apply is asked again only when something it looked at has changed. In one measurement
  from a cold start verbs were derived 1.9 times and participles 2.8 times as fast, with the same steps.
- **Faster interpreter:** a loop to 1,000 went from 8.3 s to about 6 s, and a recursion of 2,000 calls from 33.9 s to 14.4 s, both
  with about 2.8 s of starting.
- **Fixed:** an error at the command line names its line in the file; before, it gave the number of the sentence; `क्त्वा` after several placings
  (`… च स्था + णिच् + क्त्वा …`) reads them all.
- **Whole numbers up to a thousand digits** (§7.16): arithmetic, comparison and sorting are exact past
  9,223,372,036,854,775,807, where they failed before.
- **A program's own errors** (§19.8, 2.3.25): `ऊनत्व + ङसिँ न सिध् + श्यन् + लट् + तिप्` fails with that cause, and
  `… अन्यथा ऊनत्व + ङसिँ …` handles it alone.
- **Values from another file** (§13): `उपकरण + ङसिँ सीमाङ्क + अम् आङ् + णीञ् …` brings a value the file sets once.
- **Several results by name** (§11.2.2): a procedure may declare `परिणाम + सुँ कोश + सुँ …`, and one sentence places several
  values in one owner: `कोश + ङस् लाभ + ङि त्रि + शस् व्यय + ङि एक + अम् च स्था + णिच् …` (§7.10.3).
- **Taking a key out of a kośa** (§7.10.3, 1.4.24): `आम्र + ङसिँ अर्घ + अम् निस् + हृ …`; from a kośa inside another it gives the whole outer one.
- **Deeper recursion:** an interpreted program has a stack of its own, so a recursion may go a thousand calls deep; it ended near a hundred.
- **The largest of one key** (§7.10.3): `वस्तु + ङस् अर्घ + सुप् अधिक + तमप् + अम्`. A superlative can now be stored in one
  sentence, and its group may be genitive (2.3.41).
- **Fixed:** a change inside `फल` gives a kośa, not a word; number words join अ + ए by 6.1.88: त्र्यधिकैकाधिकशतकोटि, before
  त्र्यधिककाधिकशतकोटि; and 8.2.39 and 6.1.101 apply at every place in a number word: 16430 is त्रिंशदधिकचतुःशताधिकषट्सहस्राधिकायुत,
  before …षष्सहस्र…. 93 and 94 keep their न (8.4.3): त्रयोनवतिः, चतुर्नवतिः. Readable text keeps the cause after `अन्यथा` and writes आनय, before आङ्नय.
- **Number words derived in full:** षोडश comes from षष् + दशन् (vārttika on 6.3.109), पञ्च and दश in a compound lose their न् by
  8.2.7, and 1.1.24 knows षट् by its ending; none is a stored word now. **Fixed:** 6.3.46–6.3.49 apply anywhere in a long number, so
  110000001 is एकाधिकैकादशकोटि, before …एकदशकोटि, and 230000001 एकाधिकत्रयोविंशतिकोटि, before …त्रिविंशतिकोटि.
- **चतुर् in number words** follows 8.3.15 and the rules after it in every form and place: 434 is चतुस्त्रिंशदधिकचतुःशतम्, before
  …चतुर्शतम्, and the 34th चतुस्त्रिंशः. Before क and प it takes ष् (8.3.41), so 54 prints as चतुष्पञ्चाशत्, before चतुःपञ्चाशत्. 7.1.21 now gives
  अष्टौ only to the stem with आ (7.2.84); without it the word is अष्ट.
- **Nested data** (§7.10.3, 2.3.50): `गृह-कोश + ङस् राम + ङस् अर्घ + अम्` reads a kośa inside a kośa at any depth;
  `… अर्घ + ङि नवन् + शस् स्था + णिच् …` gives the whole outer value with that place changed; and `वृध्`, `अप + नी` and `भवतु`
  change a place inside a name. `वस्तु + ङस् अर्घ + शस्` is one key of every member of a list.
- **Kośas and records as inputs** (§11.2.2): `घटक + सुँ नाम मान + सुँ कोश + सुँ …`, or a schema's name for `कोश`.
- **Faster interpreter:** in one measurement a loop of 400 rounds took 0.6 s, before 2.6 s, and a recursion 40 deep 0.08 s,
  before 2.6 s; its time now grows evenly with depth.
- **Fixed:** reading inside `फल` in a later `ततः` stage works in the interpreter; `फल + अम्` given to a procedure in a `ततः`
  stage is one input in compiled code; a number past the largest is a failure `अन्यथा` can catch in compiled code too; placing
  into a list of lists returns the whole list, not the changed row.
- **`वा` between conditions** (§9.3) and **`यदा यदा … तदा तदा …`** (§9.2.1): either clause may hold; and a standing rule acts
  after each change that leaves its condition true.
- **`राशि + सुँ सङ्ख्या + साति भू + लोट् + तिप्`** (§4.2.1, 5.4.52) reads a whole list as numbers or words, and
  **`कोश + क्यङ्`** reads a document's `key: value` lines as a kośa, which `लिख्` now writes that way (§8.2).
- **`अङ्क + चरट्`** (§19.16, 5.3.53) is a name's former value, in a contract the value at the call, and
  **`अङ्क + सुँ किम् + तसिल् असँ + लट् + तिप्`** (§19.17) prints the sentence that set it.
- **`त्रि + तयप्`** (§7.19, 5.2.42) states a list's size, and **`पिहित + च्वि डुकृञ् …`** (§19.18, 5.4.50) is a change that fails
  where nothing would change.
- **Asking the grammar** (§4.3): `राम + ङस् तृतीया + अम्` is रामेण, and a word's syllables, light or heavy, and mātrās can be
  listed and counted. Before, the case form ignored राम and the mātrā count was always one.
- **Fixed:** a range written from the larger bound stops with `REVERSED_RANGE` instead of a stack trace; in the interpreter a
  second update in a `ततः` chain no longer takes the first one's result as a further amount; a contract's message shows an
  input by its name.
- **New sūtras:** 4.1.15 टिड्ढाणञ्… (पञ्चतयी, आढ्यचरी), 5.3.53 भूतपूर्वे चरट्, 5.4.50 कृभ्वस्तियोगे … च्विः, 5.4.52 विभाषा साति कार्त्स्न्ये, 7.4.26 च्वौ च, 7.4.32 अस्य च्वौ.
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
- **Reading a value as another kind** (§4.2, 3.1.11 कर्तुः क्यङ्, new): `पद + सुँ शब्द + क्यङ् + लोट् + त` (पदं शब्दायताम्) gives a number's word
  and `फल + सुँ सङ्ख्या + क्यङ् + लोट् + त` (फलं सङ्ख्यायताम्) reads a word as its number, in both backends; a word that is no number is
  `NOT_A_NUMBER`. `सूची + क्यङ्` reads a group or range as a list and `गण + क्यङ्` a list as a group. The engine derives the denominative (श्येनायते, सङ्ख्यायताम्) through 3.1.11, 7.4.25 and 3.1.32; 7.2.118 no longer gives
  vṛddhi before a sanādi affix.
- **Printed output compared in both backends**: every example now prints the same lines in the interpreter and the compiled program, checked
  by `ExampleParityTest` beside its last result.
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
- **क्विप्** (3.2.76, new; 3.2.178 with its vārttikas): प्राट्, द्यूः, जूः, धूः, स्रत्, भृट्, भुत्, ध्रुक् or ध्रुट्, शान्, गत्, and joined to a word before it, परीतत्, उपानह्,
  मर्माविध्, उखास्रस्; दिद्युत्, जगत्, धी where the habit is stated. **नङ्** and **नन्** (3.3.90, 3.3.91, new): यज्ञ, यत्न, प्रश्न, स्वप्न.
- **मोक्षते** beside मुमुक्षते (7.4.57, new) where मुच् is stated to have no object (`AKARMAKA`); **ऋतीययति** beside अर्तयति; **विष्वद्र्यङ्**, देवद्र्यङ्, तद्र्यङ् (6.3.92, new).
- **Verbs with माङ्** (6.4.74, new): with `MANG_YOGA` stated the engine leaves out the अट् or आट्: कार्षीत्, भूत्, ईहिष्ट.
- **More accents** (new): 6.1.169 (प॒र॒म॒वा॒चा), 6.1.170 and 6.1.222 (द॒धी॒चः, द॒धीचः॑), 6.1.187 (कार्ष्टा॑म् or का॒र्ष्टाम्), 6.1.195 (लूय॑ते or लू॒यते॑), and words with two or three
  accents: कर्त॒वै (6.1.200), अन्वे॑त॒वै (6.2.51), वन॒स्पतिः॑ (6.2.140), इन्द्रा॒वरु॑णौ but इ॒न्द्रा॒ग्नी (6.2.141, 6.2.142).
- **Prohibitions inside one sentence** (§19.14): `मा … भू + लुङ्` is now checked after every `ततः` stage, in both backends. A declared `सीमा` in a conversion
  is read as its range by the compiled program too.
- **खल्** (3.3.126, new): सुकर, दुष्कर, सुलभ, दुर्लभ with सु or दुस्; ईषत्कर and ईषल्लभ with ईषत् as an upapada compound (2.2.19); and
  सुप्रलम्भ, दुष्प्रलम्भ with सु or दुस् outside प्र (7.1.67 gives the नुम्).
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
