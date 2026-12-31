# Sandhi roadmap

A long-term plan for the sandhi sūtras still missing from the engine. The Vedic-only sūtras (छन्दसि) of 6.1 and 8.3 are done too. Each
phase ends with tests and an entry in [sandhi-modeling-gaps.md](sandhi-modeling-gaps.md).

## Phase 1: sentences of more than two padas (done)

- `SandhiEngine.joinAll(padas)` joins any number of padas in one derivation; `render` separates only the boundaries that
  stay apart.
- 8.3.33 मय उञो वो वा: the nipāta उ after a मय् and before a vowel optionally becomes व्: किमु उक्तम् / किम्वुक्तम्.
  It needs a third pada, so it waits for the sentence join.

## Phase 2: upasarga and dhātu joins (done)

- 6.1.92 वा सुप्यापिशलेः: an a-final upasarga before an ऋ-initial nāmadhātu takes vṛddhi optionally (प्रार्षभीयति /
  प्रर्षभीयति). Needs the nāmadhātu marked as such. Done: the caller marks it with the NAMADHATU environment.
- 6.1.135–6.1.139 सुट्: सम्, परि, उप + कृ in the sense of adorning and the like (संस्करोति, परिष्करोति, उपस्करोति), then the
  8.3.5–8.3.7 rutva that follows सम्. Done, with the Mahābhāṣya option समो वा लोपमेके. 6.1.136 (with अट् or the
  abhyāsa between: समस्करोत्, संचस्कार) is done too: the finished verb says how long its अट् or abhyāsa is.

## Phase 3: pluta and its sandhi (8.2.83–8.2.108 done)

- 8.2.83–8.2.105: pluta from the speech situation, given by the caller as a DerivationalEnvironment (PRATYABHIVADA,
  DURAD_DHUTA, YAJNAKARMA, BHARTSANA, KOPA, PRAISHA, AKHYANA and the rest). A vowel inside a word (दे३वदत्त, 8.2.86;
  अनुब्रू३हि, 8.2.91; श्रा३वय, 8.2.92) is marked `id@-k`, counted from the word's end.
- The pluta-making sūtras run in the vowel-sandhi phase and block 6.1.77/78/87/88/101/109, since 6.1.125 names the
  pluta: अङ्ग कूज३ इदानीम्.
- 8.2.107 splits a pluta एच् only in the five situations the Kāśikā lists (question, praise, weighing, answering a
  greeting, end of a yājyā); not in a threat (विष्णुभूते३), a call from afar, or ये३ यजामहे.
- 8.2.106 प्लुतावैच इदुतौ is settled without a code change: it says which part of a pluta ऐ/औ carries the length
  (ऐ३तिकायन, औ३पमन्यव); the written form is the same.
- The accent of the pluta vowel (udātta of 8.2.83–8.2.99 and by 8.2.82, anudātta of 8.2.100–8.2.102, svarita of 8.2.103–8.2.105) is given by `PlutaAccent`, which
  reads it from the sūtra that made the vowel long.

## Phase 4: ṇatva across padas (8.4.3–8.4.16, 8.4.48 done)

- 8.4.3–8.4.10: न् to ण् from a prior member of a compound.
- 8.4.11–8.4.13: a stem-final न्, नुम् or ending न् of the later member (माषवापिणौ/माषवापिनौ, वृत्रहणौ, वस्त्रयुगिणौ).
  The later member says where its stem ends with `DerivationTerm.completedStem`; without it these do not act. The
  vārttika युवादीनां प्रतिषेधः (आर्ययूना, प्रपक्वानि) is in. `padaFromDerivation` fills it from a derived nominal (the terms before the sup).
- 8.4.16 आनि लोट्; 8.4.48 नादिन्याक्रोशे पुत्रस्य.

## Phase 5: ṣatva, सुट्, vatva, niṣṭhā, ṇatva and the abhyāsa of सन्/यङ् (done)

Each sūtra is its own file. A sense the sūtra names is applied only when the caller states it as a
`DerivationalEnvironment` (or `KrdantaDerivationRequest.environments`); it is never read from the form.

- ṣatva 8.3.55–8.3.118, all of it. The prohibitions 8.3.61, 62, 75 and 110–118 are checked by every ṣatva vidhi
  (`shatvaForbidden`). 8.3.106 is optional (Kāśikā: एकेषामिति च); सुषामादि (8.3.98) is the Kāśikā's full list.
  8.3.59 also finds the स् of a सिप् merged into the verb: ब्रवीषि. `ShatvaSutrasTest`.
- सुट् 6.1.140–6.1.157: उपस्किरति, प्रतिस्कीर्णम्, अपस्किरते for कॄ, and the stated forms (आश्चर्य, गोष्पद, विष्किर/विकिर,
  हरिश्चन्द्र, मस्कर, तस्कर, बृहस्पति, वनस्पति, प्रायश्चित्त …). `SutNipatanaTest`.
- मतुप् → वत् 8.2.9–8.2.16 with यवादि split by the sūtra each word escapes (Kāśikā on 8.2.9). The मतुप् path runs
  1.4.17, 8.2.7, 8.2.76 and ṇatva after vatva: राजन्वत्, गीर्वत् (with the stem's root recorded), अक्षण्वत् (नुट् is
  परादि, so its न is not pada-final: Padamañjarī), अस्थन्वत्. `MatupVatvaTest`.
- niṣṭhā 8.2.46–8.2.60, with 6.1.23, 6.1.24 and 6.4.60 that feed them: क्षीणवत्, शीन/शीत/श्यान, अक्न, द्यून/द्यूत, निर्वाण,
  प्रस्तीम/प्रस्तीत, फुल्ल, क्षीब, कृश, वित्त, भित्त, ऋण. 8.2.57–8.2.59 keep the त even though they come after 8.2.42.
  `NisthaSutrasTest`.
- ṇatva 8.4.29–8.4.39: the checks that lived inside 8.4.2 are now 8.4.29, 34, 35, 37 and 39; 8.4.32, 36 and 38 are new.
  The old "न before a dental" check is 8.3.24's work, not 8.4.35's. `NatvaSutrasTest`.
- 8.2: 8.2.20 (जेगिल्यते), 8.2.21 (गिलति/गिरति), 8.2.64 (प्रशान्), 8.2.73–8.2.75 (अचकात्, अचकाः/अचकात्, अभिनः/अभिनत्),
  8.2.79 as its own prohibition, and the headings 8.2.1, 8.2.2, 8.2.3, 8.2.82. `Pada82GapsTest`.
- सन् and यङ् on any consonant-initial root (यङ् needs one vowel, 3.1.22). 6.1.9 copies the whole root and 7.4.59 ff.
  shape the abhyāsa. Added: इट् before सन् (7.2.35 with 7.2.12), 1.2.8, 1.2.9, guṇa before a seṭ सन् with the 1.2.26
  option, 7.4.25 before यङ्, 7.4.63, 7.4.80, 7.4.83–7.4.86 (पापच्यते, पनीपत्यते, जङ्गम्यते, यंयम्यते, दन्दह्यते).
  `SanYangShatvaTest`.

- Finished from the open list: 3.4.84 with 8.2.35 (आह, आहतुः, आहुः, आत्थ, आहथुः beside ब्रवीति); 7.2.74 and the
  1.1.59 order (guṇa before an इट्-सन् waits for doubling: पिपविषते via 7.4.80, सिस्मयिषते); 6.1.2 with 6.1.3 for
  vowel-initial roots whose सन् takes इट् (अटिटिषति, अरिरिषति, उन्दिदिषति, अर्चिचिषति, ईचिक्षिषते, एदिधिषते); 7.4.90
  रीक् (चरीकृष्यते, वरीवृत्यते — these were wrong before) and Vedic 7.4.64 (करीकृष्यते); 8.2.17 (सुपथिन्तरः, and तरप्/तमप्
  now take 1.4.17 and 8.2.7: राजतर, which was राजन्तर); 8.2.22 (पलिघः, पल्यङ्कः, पलियोगः as options); 8.2.61
  (निषत्त, सूर्त, प्रतूर्त, गूर्त …); 8.2.63 (जीवनक्/जीवनट्; 8.2.36 now reads क्विबन्त stems, which gave नच् before);
  8.2.65; 8.2.67 (हे अवयाः, हे पुरोडाः, हे उक्थशाः); 8.2.70–71 (ऊधरेव, भुवरेव). `TingantaDerivationRequest.chandas`,
  `MAHAVYAHRTI` and `NAN_PURVA` are senses the speaker states. `OpenWorkTest`.

- Then the rest of that list:
  - Accents: `AccentedSandhi` carries accents the speaker states through sandhi, with 6.1.174, 8.2.4, 8.2.5, 8.2.6 and
    8.4.66/67: कुमार्यौ॑, अग्नी, वी॑क्षते/वीक्ष॑ते, वसुको॑ऽसि/वसुकोऽसि॑. Word accents came in Phase 6.
  - यङ्लुक् in लट् (`yangLuk`): 2.4.74, 7.3.87, 7.3.94, 7.4.91, 7.4.92: लालपीति, बोभोति, चर्कर्ति, नर्नर्ति. Its जङ्गन्मि is
    8.2.65 in common speech. 7.4.65's eighteen words are given whole by `DadhartiDardhartiSutra`, with the Kāśikā's note of
    what is irregular in each.
  - क्वसु (3.2.107, with लिट्'s doubling): 7.2.67, 7.2.68, 8.2.72, 6.4.131: जगन्वान्/जग्मिवान्, पेचिवान्, जग्मुषा,
    जग्मिवद्भ्याम्. 3.2.106 and 3.2.107 had each other's numbers and wrong wording.
  - 6.4.120 now covers every root it names, not only लभ् (पेचतुः was पपचतुः). 7.4.27 and 7.4.30 before यङ् (चेक्रीयते,
    सास्मर्यते). 7.4.90 reads the vārttika रीगृत्वतः (परीपृच्छ्यते).
  - उख् + सन् is ओचिखिषति: no तुक्, by अभ्यासजश्त्वचर्त्वे एत्वतुकोः सिद्धे (vārttika, Kāśikā on 8.2.3).
  - निषण्ण, क्षुण्ण (8.4.2 no longer takes न् for a झल्; 8.4.41 counts ण् as ष्टु) and उक्थशाः.

## Phase 6: लिट्, the doubled stems, यङ्लुक् and word accents (done)

Each new sūtra was read against the Kāśikā before it was written, and its examples are the tests.

- **लिट्.** The इट् of every ending follows 7.2.13 (only the krādi roots go without), 7.2.61–7.2.63 before थल्, and the new 7.2.64 (Vedic
  बभूथ, ववर्थ, ततन्थ, जगृभ्म) and 7.2.65: बबन्धिम, बिभेदिथ, सस्रष्ठ/ससर्जिथ. Also new: 7.4.10 (सस्मरतुः), 6.4.121–6.4.126 (पेचिथ, तेरतुः, भेजे,
  त्रेपे, रेजतुः, विशशसतुः), 6.1.29, 30, 33, 39, 40, 46 (पिप्ये, शुशाव/शिश्वाय, जुहाव, ऊवतुः, ववौ, विव्याय), 6.1.50, 51 (ममौ), 6.4.63 (दिदीये), 7.3.56,
  58, 85 (जिघाय, चिकाय, जजागरतुः), 7.4.9, 68, 69 (दिग्ये, विव्यथे, ईयतुः), 3.1.37, 39 (दयाञ्चक्रे, बिभयाञ्चकार), 7.1.61, 62 (ररन्ध). 6.1.45 now
  comes before the doubling (जग्लौ was जिग्लौ); 3.1.38 is optional and names जागृ (its text was wrong); 7.4.76 is kept to श्लु (बभार was
  बिभार); चुरादि roots take आम् (चोरयाञ्चकार); ऊर्णु doubles its second syllable (ऊर्णुनाव); 8.3.78 and 8.3.79 cover लिट् and लुङ् (चकृढ्वे,
  अनेढ्वम्). All 2,095 distinct roots give a well-shaped लिट् paradigm.
- **Root substitutes in the ārdhadhātuka** (2.4.35): 2.4.37, 40, 41, 45–49, 52–56: जघास, उवाय, अगात्, जिगमिषति, अधिजिगांसते, जगे, भविता for अस्, वक्ता,
  चख्यौ/चचक्षे, विवाय. अद् and इण् now go before सन्. 7.4.49 (वत्स्यति, जिघत्सति), 7.2.58 before सन्, and the हन्/गम् half of 6.4.16.
- **Optional इट् and अम्**: 7.2.44 (गोपिता/गोप्ता), 7.2.45 before तास् and स्य, 6.1.59 (त्रप्ता/तर्प्ता). 1.2.1 (कुटिता, चुकुटिथ) and 1.2.3.
- **Doubled stems**: 6.1.6 (जाग्रति was जाग्रन्ति), 6.4.114–6.4.118 (दरिद्रितः, बिभितः, जहितः/जहीतः, जह्यात्), 6.4.113 for abhyasta roots and 7.4.76 for
  माङ् and ओहाङ् (मिमीते, जिहीते), 7.4.75 (नेनेक्ति), 7.4.77 for ऋ (इयर्ति), 3.4.109 for विद् (अविदुः). रुदादि: 7.2.76, 7.3.98 with 7.3.99 (रोदिति, अरोदीत्/अरोदत्).
- **यङ्लुक्** in लोट्, लङ् and विधिलिङ् too: लालपीतु, लालब्धि, अलालपुः, लालप्यात्. The नुक् of 7.4.85 counts as pada-final (vārttika), so यंयम्यते stands beside
  यय्ँयम्यते.
- **Small gaps**: the bha forms of every क्वसु stem (निन्युषा, शिश्रियुषा, जग्मुषा from जगन्वस्); the vārttikas on 8.2.17 (भूरिदावत्तरः, रथीतरः) and 8.2.70
  (प्रचेता राजन्, अहर्पतिः).
- **Word accents.** `SvaraSteps` reads the root, sanādi affix, vikaraṇa and ending (or kṛt affix) off a finished word, and `SvaraWalk` lets the accent sūtras
  settle it step by step, the later accent prevailing (सतिशिष्टस्वरबलीयस्त्वम्). New: 6.1.159, 161–163, 168, 177, 179, 180, 185, 186, 189, 190, 192, 193, 196,
  198, 213, 217, 223; 6.2.1, 2, 49, 50, 139, 144, 172; 8.1.19, 28 (the rest of 8.1 has come since, in `SentenceAccent` and `DvirvacanaEngine`). `WordAccent` gives verbs, kṛt words, case forms, compounds and the words of
  a sentence, and writes them as the texts do: पच॑ति, चि॒नु॒तः, क॒र॒णीयः॑, वा॒ग्भिः, प॒ञ्चा॒नाम्. 6.1.197 had put its udātta on the affix and read ṇit and ṅit; it
  accents the first vowel of the word, for ञ् and न्.
- **Paradigms on demand.** `OnDemandParadigms` holds only the stems and derives a paradigm when a word could belong to it, so the 3,002 kṛt stems of
  `KrdantaBhavaPratipadikas` are now in the SandhiKosh lexicon. PVM source takes `क्वसुँ`: `गम् + क्वसुँ + टा` is जग्मुषा, and the feminine जग्मुषी.

Tests: `VerbFormTableTest`, `WordAccentTest`, `SmallGapsTest`, `OnDemandParadigmsTest`, `KvasuRenderingTest`.

## Phase 7: every lakāra checked, aorist substitutes, taddhita and compound accents (done)

Each new sūtra was read against the Kāśikā first. Its examples are the tests.

- **A check against published tables.** The forms of all ten lakāras were compared with the verb tables of ashtadhyayi.com (data repository
  ashtadhyayi-com/data, `dhatu/`), which another engine generated. For 2,103 roots of the Dhātupāṭha that is 233,145 forms: 211,321 have
  exactly the same set of forms, 18,817 lack a form the tables list (nearly all of them the optional णिच् named under "Open" below), 94 have one more, and 2,913 differ.
  825 forms have no entry to compare. The run was made in stages while errors were being fixed; the roots whose rules had changed were derived again with the corrected rules,
  and so was a sample of the others. The 210 most common roots had been compared before that: 22,740 of 23,670 forms are the same. Where the two differ the Kāśikā decides. The tables are not in this repository.
- **The लुङ् substitutes**: 3.1.49, 52–54, 56–58, 60, 61, the vārttika on 3.1.44 (अकार्क्षीत्, अक्राक्षीत् beside अकृक्षत्), all of पुषादि in 3.1.55, 2.4.78, 79, 7.3.72, 73
  (अधुक्षन्त, अदुग्ध), 7.4.16–7.4.20 (अदर्शत्, आस्थत्, अश्वत्, अपप्तत्, अवोचत्), and चङ् before ātmanepada endings (अचूचुरेताम्).
- **Vikaraṇas and endings**: 3.1.70 (क्राम्यति), 71 (यसति), 74 (शृणोति), 75, 76 (अक्ष्णोति, तक्ष्णोति), 80 (कृणोति), 82 (स्तभ्नोति), 3.1.28–3.1.31 (गोपायति, कामयते; optional in the ārdhadhātuka), 3.1.41 (विदाङ्कुर्वन्तु), 3.4.83 (वेद),
  3.4.111, 112 (अयुः, अद्विषुः), 7.1.6, 7.2.114 (मार्ष्टि), 6.1.54 (चापयति), 7.3.71 (श्यति), 90–92 (तृणेढि), 95, 100, 7.4.28 before श (म्रियते), 7.1.101 (कीर्तयति), 6.4.23 (भङ्क्तः), 26 (रजति), 35, 43, 107,
  and the vārttika on 6.4.114 (दरिद्र्यात्).
- **ङित् by rule**: 1.2.2 (विजिता), and 1.2.1 now also bars vṛddhi and guṇa before सिच् and सीयुट् (अकुटीत्, अनुवीत्, गुरिषीष्ट).
- **Vowel-initial roots before चङ्**: 6.1.2 doubles the second syllable, and the आट् joins after it (आर्चिचत्, ऐरिरत्). A stem that has lost its अ keeps its vowel
  (मृगयते, अचिकेतत्). 7.4.7 gives अचीकृतत् beside अचिकीर्तत्, and 7.4.95 gives अपस्पशत्.
- **Optional इट्**: 7.2.42 as an option, 43, 48, 57, 71 (आञ्जीत्), 72, 77, 78 (ईशिषे, ईडिध्वे); 7.2.44 and 7.2.45 also before सिच् and सीयुट्.
- **आशीर्लिङ्**: सुट् inside आताम् and आथाम् (3.4.107), and the rules that its kit यासुट् conditions (बध्यात्, पृच्छ्यात्, कीर्यात्, चोर्यात्). 8.3.78 and 8.3.79 ask for an इण् sound before
  षीध्वम् (लविषीढ्वम्, but एधिषीध्वम्).
- **यङ्लुक्** in लिट्, लुट्, लृट्, लृङ्, लुङ् and आशीर्लिङ् (लालपाञ्चकार, बोभविता). Before an affix that could take इट् only seṭ roots are derived: the Kāśikā does not say whether 7.2.10
  still bars it after an aniṭ root.
- **Accents.** `WordAccent.taddhita` reads the its of a taddhita affix (6.1.164, 165, 176); 6.1.166, 171–173 and 188 cover weak cases and स्वप॑न्ति. `WordAccent.compound` now takes
  both members and the sense the speaker states, for 91 sūtras of 6.2. An optional rule that is declined leaves the word to the next one that applies.
- **Lexicon.** `PrefixedKrdantas` derives kṛt stems with an upasarga (उपस्थितः, व्याप्तिः) and participles when a word could be one.

Tests: `VerbFormTableTest`, `WordAccentTest`, `CompoundAccentTest`, `OnDemandParadigmsTest`, `VerbTableCliTest`.

Points where we follow the Kāśikā and the tables do not: असरत् for both roots सृ; आद्ध्वे and चकाद्धि (8.2.25 is for सिच् alone); no second form for the ऊदित् and रधादि roots in
लिट् (7.2.13, 7.2.45); चकासाञ्चकार and दरिद्राञ्चकार. Forms that need a stated sense (धावति, अश्लिक्षत्, अञ्च्यात्, and the benedictive भवतात्) are given only when it is stated.

Open from this phase:
- Done since: तातङ् (7.1.35: जीवतात्, with a stated blessing) and the optional णिच् of the roots the gaṇasūtras आस्वदः सकर्मकात्
  and आधृषाद्वा cover (10.0279–10.0388: बर्हति, युयोज). Still open: the optional णिच् the tables also give some other चुरादि
  roots (यन्त्रति, 10.0003), for which no rule was found in the Kāśikā or the Dhātupāṭha; the क्शा of 2.4.54; the यासुट् with
  7.3.95 (स्तुवीयात्).
- The Vedic forms of the जुहोत्यादि roots भस्, धन्, जन् and गा (बब्धः, जिगाति); the optional guṇa of क्षेणोति.
- Done since: the सन् of 3.1.5 and 3.1.6 in its stated sense (जुगुप्सते, चिकित्सति, मीमांसते, बीभत्सते), not ārdhadhātuka. The
  tables give these forms for the plain root; we give them only when the sense is stated, as the Kāśikā asks.
- Done since: the सन् and यङ् stems in लुट्, लृट् and लुङ् (बुभूषिता, अबुभूषीत्, अजिघत्सीत्, बोभूयिता), with the new 1.2.10.
- Done since: the passive in every lakāra, the causatives of 7.3.36–7.3.43, and the सन् and यङ् tables. All five kinds of table (the
  root's own, `--nic`, `--karmani`, सन्, यङ्) were compared for a sample of 414 roots. Where they still differ we follow the Kāśikā:
  no चङ् or अङ् in the passive (3.1.48 and 3.1.52 say कर्तरि), so अकमिषाताम् and अवक्षाताम्; घानिषीष्ट beside वधिषीष्ट; वाययति of
  वेञ्; शाय्यात् of शी + णिच्; ख्यायते, since यक् is ārdhadhātuka; शामिष्यते of the मित् roots. Our 01.0601 is the PVM's
  स्मृँ आध्याने, where the Dhātupāṭha numbering has शील्, and इङ् is given without its अधि.
- Done since: the plain युज्, रिच्, शिष् and ज्रि of the आधृषीय group are aniṭ (योक्ता), by the अनिट् kārikās on 7.2.10. No rule was
  found for the optional णिच् the tables give to चुरादि roots outside the two gaṇasūtras.
- Done since: सन् after णिच्, आय and णिङ् (चुचोरयिषति, जुगोपायिषति, चिकामयिषते), every root of 7.2.49 with 7.4.55, 7.4.56 and 6.4.17, 7.2.41, 7.4.81,
  and यङ् of अट्, ऋ, अश् and ऊर्णु. A root in उ, ऊ or ऋ that is वेट् by 7.2.44 takes no इट् before सन् (सुसूषते): 7.2.12 withholds it, and
  7.2.49 would not need to name स्वृ otherwise. Done since: 7.4.57 (मोक्षते, where the
  speaker states that मुच् has no object). Done since: सन् of उङ्, ईङ्, ऋक्षि and अक्षूँ
  (6.1.2; `TaughtStemsTest`). Still open: the क्शा of चक्ष् before सन्.
- Done since: the pada of सन् stems (1.3.57–62), 7.2.59–60, and यङ् of सूच्, सूत्र् and मूत्र्. सन् compared for the remaining 1,800 roots.
- Done since: the kṛdantas of every root compared with the published tables (तृच्, तुमुन्, क्त्वा, ल्यप्, क्त, क्तिन्, घञ् and the rest). Still different on
  purpose: गुप्, तिज्, मान् and their like without सन् unless the sense is stated; ष्वक्क्, whose ष् stays; क्तिन् after ल्वादि (रीणि), by the vārttika on 8.2.44.
- Done since: a stem stated with its affix: तृच् (कर्तारौ), मतुप् (धीमान्), ईयसुन् (गरीयान्), क्विन् (दिक्, दिग्भिः), and क्विप् of राज् (सम्राट्). Done since: root-final stems
  before a vowel ending (6.4.77, 6.4.82, 6.4.83, 6.4.85, 6.4.140, 1.4.4–1.4.6), 7.1.74 with a stated sense, खल् with सु and दुस्, and two upasargas in
  the kṛt lexicon. Done since: खल् with ईषत् (ईषत्कर, ईषल्लभ) and with a second upasarga (सुप्रलम्भ). The noun list the lexicon is drawn from
  names no affix, so such stems join the lexicon only once a source gives their formation.
- Declension: compared for samples of a published noun list. Right for stems in अ, इ, उ, इन् and अन् and feminines in आ and ई. Done since: root nouns
  (सुधी, स्वभू, गोपा), agent nouns (कर्तारौ), stems in ईयस्, दिश्, दृश्, सम्राज्, गिर्, पुर् and अप्, known by name in `TaughtStems`. `derive` must be told the affix
  of a stem in मत् or वत्; without it `SubantaEngine.readings` gives each way (धावन्, धावान्). Open: root nouns that `TaughtStems` does not name, and the एन forms of 2.4.34.
- Done since: causative and यङ् compared for the remaining 1,814 roots, with 6.1.21, 6.1.31, 6.1.32, 6.1.49, 6.4.90, 6.4.91, 7.3.41, 7.4.96 and
  7.4.97 added. Still different on purpose: the stem of 3.1.5–3.1.6 roots (गोपयति without a stated sense), ष्वक्क्, a मित् root's long vowel only where
  the Dhātupāṭha's gaṇasūtras allow it (फणयति, ध्वनयति), the abhyāsa of जागृ-like stems (अददरिद्रत्), and the anusvāra spelling of the नुक् of 7.4.87.
  Done since: ईयङ् before णिच् (ऋतीययति beside अर्तयति). Open: the अट्ट् group.
- Done since: 7.3.39, 6.1.55 and 7.1.65–7.1.67. सन् of उङ्, ईङ्, ऋक्षि and अक्षूँ
  follows from 6.1.2, 6.4.16 and 7.4.79 (ऊषिषते, ऋचिक्षयिषति).
- The लुङ् of a यङ्लुक् stem of भू, and यङ्लुक् of aniṭ roots before वलादि affixes.
- Accents: underived stems need theirs stated (the Uṇādi and Phiṭsūtra accents are not here). Done since: 6.1.169, 170, 187 (with 6.4.74), 195, 200 and 222, and
  words with two or three accents (6.2.51, 140–142). Not modelled: stems in आय, ईयङ् and णिङ्, and the sūtras of 6.2 not named above.
- 6.4.14's bha stems for 8.2.79 (धुर्यः).

## Still open

- Nothing from Phases 3–4. 6.4.12–6.4.13 (niyamas on 6.4.8) were added on the way: दण्डिनौ, not दण्डीनौ.
- 6.4.14 अत्वसन्तस्य चाधातोः is in: सुमनाः, अप्सराः, and for a stem whose `sourceSuffixUpadeshas` records मतुँप्,
  क्तवतुँ or डवतुँ, गोमान्, कृतवान्, भवान् (7.1.70 reads the same record). A bare गोमत् is not taken as अतु.
- 7.2.56 उदितो वा (शमित्वा/शान्त्वा) and 6.4.18 क्रमश्च क्त्वि (क्रमित्वा/क्रान्त्वा/क्रन्त्वा); `KrdantaEngine.deriveAll` lists the
  options. 6.4.17 तनोतेर्विभाषा is in too (तितांसति).
- 6.4.24 अनिदितां हल उपधायाः क्ङिति now covers kit kṛt affixes, not only श्ना: बद्ध, बद्ध्वा, स्रस्त, ध्वस्त, रक्त. Idit roots
  keep नुम् (नन्दित); सेट् क्त्वा is not kit (स्रंसित्वा); the नुम् of 7.1.59 stays (मुञ्चति). 6.4.10 now also takes the
  neuter नुम् of 7.1.72 and शि (1.1.42): मनांसि in the nominative and the accusative.
  6.4.31 (स्कन्द्, स्यन्द् keep the nasal before क्त्वा) and 6.4.32 जान्तनशां विभाषा (रङ्क्त्वा/रक्त्वा, भङ्क्त्वा/भक्त्वा) are
  modelled inside 6.4.24. 8.2.45 now reads an ओ-it written as a vowel sign (भन्जोँ → भग्न, भुजोँ → भुग्न; भुजँ → भुक्त).
  7.2.45 रधादिभ्यश्च (optional इट् after the eight रधादि roots before क्त्वा, तुमुन्, तृच्, तव्यत्: रधितृ/रद्धृ) and 7.1.60
  मस्जिनशोर्झलि for नश् (नंष्टुम्) complete the नश् half of 6.4.32: नशित्वा, नंष्ट्वा, नष्ट्वा; नष्ट.
  7.1.60 for मस्ज् gives मस्न्ज् (vārttika: मस्जेरन्त्यात् पूर्वं नुममिच्छन्ति), and
  8.2.29 now covers its झलि half for a root-final cluster: मङ्क्ता, मङ्क्तुम्, मग्न, मङ्क्त्वा/मक्त्वा; तष्ट.
  The Dhātupāṭha data stored भ्रस्ज्, लस्ज्, मस्ज् and सस्ज् with ज्ज्; they now keep their स्, and 8.4.40 + 8.4.53 (the former now
  also in the kṛt pipeline) give लज्जते, मज्जन; 8.2.29 gives लग्न.
  भ्रस्ज् now takes 6.1.16 (भृज्जति, भृष्ट), 8.2.36 (भ्रष्टा) and the optional रम् of 6.4.47 (भर्ष्टा, भर्जन).
  Not done: 7.2.45 before लिट् (the Kāśikā reports a dispute).
- The niṣṭhā न: 8.2.42 (भिन्न, शीर्ण), 8.2.43 (ग्लान), 8.2.44 (लून, जीन), 8.2.56 (नुन्न/नुत्त), with 8.2.57 and the kit iṭ
  prohibitions 7.2.11 (तीर्त्वा, युत) and 7.2.16 (मिन्न). 7.1.100 and 7.1.102 give ॠ its इर्/उर् before kit and ṅit affixes.
  8.4.1 and 8.4.2 now reach the kṛt pipeline's न (शीर्ण, द्राण). `NisthaTest`.
- 6.4.19 (पृष्ट, द्यूत), 6.4.20 (स्रूत), 6.4.21 (तूर्ण, मूर्त); 6.1.16 for ज्या, व्यध्, व्यच्, वश्, प्रच्छ्, व्रश्च् (now stored as व्रस्च्, its
  upadeśa); 8.2.36 for छ-final roots and व्रश्च् (प्रष्टा, वृक्ण); 7.3.80 (पुनाति, लुनाति, जिनाति); 8.2.77 for every
  र्/व्-final root (सीव्यति); seṭ क्त्वा is not kit for 7.3.86 (देवित्वा, वर्तित्वा).
  Done since: 6.4.19–21 before क्वि and nasals. Open: व्यच् as कुटादि (विचिता).
- 7.3.86 now acts before शप् (बोधति, वर्तते; it had been missing for every भ्वादि root), giving way to 7.3.75 and 7.3.78.
  7.3.82 (मेद्यति), 6.4.89 (गूहति), 8.2.18 (कल्पते), 6.4.109 (कुर्यात्, inside 6.4.108), 7.4.77 (पिपर्ति), 7.4.12 (शश्रुः/शशरुः), and
  in लुट्/लृट् the णिच् of चुरादि before इट् (चोरयिता) and guṇa for जुहोत्यादि (होता). `VerbStemGunaTest`.
- Dhātupāṭha audit (stored form against upadeśa): शॄ and दॄ were stored with ऋ, गुर्दँ 10.0180 as गूद्, and 18 roots with the
  lengthening of 8.2.78, now a sūtra (मूर्छति). Left as stored, since nothing wrong follows: नुम् and nasal forms (बन्ध्, रञ्ज्)
  and the तुक् of छ् roots (म्लेच्छ्).
- 1.2.26 (लिखित्वा/लेखित्वा) and 7.2.28 (रुष्ट/रुषित, तूर्ण/त्वरित) are optional branches. The sup ids read by 6.4.134, 6.4.138–139
  and 7.1.53 were misspelt, so राज्ञोः and राज्ञाम् were missed.
- `AncuStems` recognises an अञ्चु stem from a list of first members, so प्राच् and प्रत्यच् need no provenance from the caller; तिरश्चः too.
  Done since: क्विप् (3.2.76, 3.2.178 with its vārttikas) with 6.4.15, 6.4.19–21, 6.4.40 and 6.3.116 before it and the pada-final changes of 8.2
  after it; विष्वद्र्यच् (6.3.92). पिपूर्यात् stands: 7.1.102 gives पॄ its उर् before the ङित् यासुट्. अमुमुयङ्, अदमुयङ् and अदद्र्यङ्, the three views of the Kāśikā on 8.2.80 after 6.3.92. `KvipFormsTest`.
- 8.2.33 वा द्रुहमुहष्णुहष्णिहाम् (मूढ/मुग्ध, मोढृ/मोग्धृ, द्रोग्धृ/द्रोढृ) is a second branch of 8.2.31 and 8.2.32;
  `KrdantaEngine.deriveAll` now branches the final-consonant stage too.
- 8.3.63 प्राक्सितादड्व्यवायेऽपि and 8.3.71 सिवादीनां वाड्व्यवायेऽपि: the upasarga ṣatva across अट् (न्यषिञ्चत्,
  अभ्यषुणोत्, न्यषीदत्, पर्यषेवत; व्यषहत or व्यसहत). For this, 6.1.77 no longer fuses an upasarga with its verb
  into one term, so the root stays readable.
  A pada-final त् comes out as द् (न्यषिञ्चद्) by design: with speech continuing, 8.2.39 gives the jaś form
  (`PauseSandhiTest`), and the त् the Kāśikā cites is the pause form of 8.4.56. Not a bug.
- The अच् half of 7.1.70: `SubantaDerivationRequest.sourceDhatuId` records the stem's root, and a stem from अञ्चुँ
  (01.0215) ending in अच्/आच् takes नुम्: प्राञ्चौ, प्रत्यञ्चः, उदञ्चम्. त्वच् has no record and stays त्वचौ.
  8.2.62 क्विन्प्रत्ययस्य कुः (modelled for अञ्चुँ) gives प्राङ्, प्रत्यङ्, उदङ्; 6.4.139 उद ईत् gives उदीचः.
  6.4.138 अचः and 6.3.138 चौ: with `purvapadaUpadesha` (प्रति, दधि, मधु) recorded, प्रतीचः, दधीचा, मधूचे.
- विष्कभ्नाति: 8.4.39 क्षुभ्नादिषु च is an ākṛtigaṇa, and the Kāśikā cites विष्कभ्नाति under 8.3.77, so the श्ना's
  न after the भ् of क्षुभ्/स्कभ् stays. 8.3.77 now also reads the kryādi root स्कन्भुँ.

## Vedic sūtras (done)

6.1.83, 6.1.106, 6.1.115–6.1.121, 6.1.126, 6.1.133, 8.3.1, 8.3.3, 8.3.8, 8.3.9, 8.3.11, 8.3.49–8.3.54 and 8.3.119, with 4.4.110 for ह्रदय्या.
They act only where the speaker says so, never from the look of a word; 8.3.11, and the vārttika of 8.3.1 on भोः, भगोः and अघोः, need no such statement:

- `CHANDAS` for the Veda, `RK` for a ṛk, `YAJUSH` for a yajus, and `ANTAHPADA` where the words share a quarter of a ṛk (6.1.115, 6.1.116, 8.3.9).
  The engine does not scan the metre, so it cannot find the quarter itself.
- The accent of अ for 6.1.120 and 6.1.121, stated or worked out by `SentenceAccent` (8.1.28, 8.1.30) and passed on by `AccentedSandhi.join`; "above" for परि in 8.3.51 (`ADHYARTHA`), and the feminine for प्रवय्या in 6.1.83 (`STRIYAM`).
- Where the Kāśikā says बहुलम् (6.1.126, 6.1.133, 8.3.52), both forms are given; which one a Vedic text has is for the text to say.

Every Kāśikā example that tests a condition of its own is in `VedicSandhiTest`.

## Source

The pluta (8.2.83–8.2.108) and ṇatva (8.4.11–8.4.13) sūtras were checked against the Kāśikā text served by
ashtadhyayi.com (data repository ashtadhyayi-com/data, `sutraani/kashika.txt`). From it: 8.2.94 is optional
(विभाषा), 8.2.95 takes the vārttika भर्त्सने पर्यायेण (चौरचौर३ or चौर३चौर), and 8.2.107 is limited to the five
listed situations.

Kāśikā points not modelled:
- 8.2.83: the vārttikas on women (गार्गि), on the envious, and भोराजन्यविशां वा.
- 8.2.84: the pluta stands only where the sentence ends with the vocative.
