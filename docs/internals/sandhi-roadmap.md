# Sandhi roadmap

A long-term plan for the sandhi sūtras still missing from the engine. Vedic-only sūtras (छन्दसि) are out of scope. Each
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
  abhyāsa between: समस्करोत्, संचस्कार) is not reached, as the join takes the finished verb.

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
- Accent (udātta, svarita, anudātta pluta) is not modelled.

## Phase 4: ṇatva across padas (8.4.3–8.4.16, 8.4.48 done)

- 8.4.3–8.4.10: न् to ण् from a prior member of a compound.
- 8.4.11–8.4.13: a stem-final न्, नुम् or ending न् of the later member (माषवापिणौ/माषवापिनौ, वृत्रहणौ, वस्त्रयुगिणौ).
  The later member says where its stem ends with `DerivationTerm.completedStem`; without it these do not act. The
  vārttika युवादीनां प्रतिषेधः (आर्ययूना, प्रपक्वानि) is in. `padaFromDerivation` fills it from a derived nominal (the terms before the sup).
- 8.4.16 आनि लोट्; 8.4.48 नादिन्याक्रोशे पुत्रस्य.

## Still open

- Nothing from Phases 3–4. 6.4.12–6.4.13 (niyamas on 6.4.8) were added on the way: दण्डिनौ, not दण्डीनौ.
- 6.4.14 अत्वसन्तस्य चाधातोः is in: सुमनाः, अप्सराः, and for a stem whose `sourceSuffixUpadeshas` records मतुँप्,
  क्तवतुँ or डवतुँ, गोमान्, कृतवान्, भवान् (7.1.70 reads the same record). A bare गोमत् is not taken as अतु.
- 7.2.56 उदितो वा (शमित्वा/शान्त्वा) and 6.4.18 क्रमश्च क्त्वि (क्रमित्वा/क्रान्त्वा/क्रन्त्वा); `KrdantaEngine.deriveAll` lists the
  options. Still to do near here: 6.4.17 तनोतेर्विभाषा (needs सन् with optional इट्, 7.2.49).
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
  Open: 6.4.19–21 before क्वि and nasals; व्यच् as कुटादि (विचिता).
- 7.3.86 now acts before शप् (बोधति, वर्तते; it had been missing for every भ्वादि root), giving way to 7.3.75 and 7.3.78.
  7.3.82 (मेद्यति), 6.4.89 (गूहति), 8.2.18 (कल्पते), 6.4.109 (कुर्यात्, inside 6.4.108), 7.4.77 (पिपर्ति), 7.4.12 (शश्रुः/शशरुः), and
  in लुट्/लृट् the णिच् of चुरादि before इट् (चोरयिता) and guṇa for जुहोत्यादि (होता). `VerbStemGunaTest`.
- Dhātupāṭha audit (stored form against upadeśa): शॄ and दॄ were stored with ऋ, गुर्दँ 10.0180 as गूद्, and 18 roots with the
  lengthening of 8.2.78, now a sūtra (मूर्छति). Left as stored, since nothing wrong follows: नुम् and nasal forms (बन्ध्, रञ्ज्)
  and the तुक् of छ् roots (म्लेच्छ्).
- 1.2.26 (लिखित्वा/लेखित्वा) and 7.2.28 (रुष्ट/रुषित, तूर्ण/त्वरित) are optional branches. The sup ids read by 6.4.134, 6.4.138–139
  and 7.1.53 were misspelt, so राज्ञोः and राज्ञाम् were missed.
- `AncuStems` recognises an अञ्चु stem from a list of first members, so प्राच् and प्रत्यच् need no provenance from the caller; तिरश्चः too.
  Open: 6.4.19–21 before क्वि (the kṛt engine offers no क्विप्); पिपॄयात् for पिपूर्यात्; विष्वद्र्यच् (6.3.92).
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

## Source

The pluta (8.2.83–8.2.108) and ṇatva (8.4.11–8.4.13) sūtras were checked against the Kāśikā text served by
ashtadhyayi.com (data repository ashtadhyayi-com/data, `sutraani/kashika.txt`). From it: 8.2.94 is optional
(विभाषा), 8.2.95 takes the vārttika भर्त्सने पर्यायेण (चौरचौर३ or चौर३चौर), and 8.2.107 is limited to the five
listed situations.

Kāśikā points not modelled:
- 8.2.83: the vārttikas on women (गार्गि), on the envious, and भोराजन्यविशां वा.
- 8.2.84: the pluta stands only where the sentence ends with the vocative.
