# Open sandhi modeling gaps

These are unresolved findings, not supported derivations. Passing the executable
benchmark corpus does not establish complete sandhi coverage.

## Ghi nominal endings: source and rendering audit

The 2026-10-10 XERJ-assisted lookup located `GherNgasyoSutra` and
`GherAuoSutra`; direct source inspection found repository identifiers 7.3.125
and 7.3.123 respectively. The [primary sutra text listing](https://ashtadhyayi.github.io/suutra/7.3/)
ends this pada at 7.3.120. These identifiers must not be treated as verified
Paninian sutras simply because existing declension tests pass.

The former `GherNgasyoSutra` appended visarga and inserted avagraha after every qualifying
guna vowel, then replaces the survivor's orthographic-sign list. This both
bypasses the intermediate affix/sandhi lifecycle and risks losing existing
annotations. The [Kashika text for 7.3.111](https://sa.wikisource.org/wiki/काशिका_(पदमञ्जरीव्याख्यासहिता)/सप्तमोऽध्यायः/तृतीयः_पादः)
gives अग्नेरागच्छति, वायोरागच्छति, अग्नेः स्वम् and वायोः स्वम्, not an
obligatory avagraha between the guna vowel and visarga.

The masculine singular shortcut has now been removed. `SupAffix.NGASI`
retains its compatibility identity but starts from annotated ङसिँ, so 1.3.2
can designate the final nasal vowel instead of leaving an erroneous इ behind.
The existing 6.1.110, 8.2.66 and 8.3.15 pipeline produces अग्नेः and वायोः;
`GhiDerivationTest` asserts those intermediate rule identities for both
ablative and genitive. The 6.1.110 mutation now uses exact Varna deletion
without introducing avagraha. Corrected paradigm expectations are कवेः,
ऋषेः and भानोः, not their formerly avagraha-bearing spellings.

The dual shortcut has also been removed. Short i/u before typed AU/AUT now
uses 6.1.102, with exact stem-vowel replacement, suffix-vowel deletion and
annotation-preserving term composition. The [Kashika on 6.1.102](https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.1.102.htm)
explicitly gives अग्नी and वायू. `PurvasavarnaDualTest` checks both first and
second vibhakti duals and the canonical rule trace. Other ik cases and the
exceptions to purvasavarna still require a complete applicability audit;
following-word provenance is not established by these isolated-form tests.

## Completed-pada visarga provenance

The initial 2026-10-10 benchmark audit reproduced these failures through the string-input
`SandhiEngine.join` API:

| Inputs | Required result | Observed result | Observed rules |
| --- | --- | --- | --- |
| हरिः + रम्यः | हरीरम्यः | हरियरम्यः | 8.3.17 |
| शम्भुः + राजते | शम्भूराजते | शम्भुयराजते | 8.3.17, 8.3.24, 8.4.58 |

The [commentary on ढ्रलोपे पूर्वस्य दीर्घोऽणः](https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.3.111.htm)
derives the examples from s-final underlying forms, through rutva and r-lopa.
Executable cases SANDHI_286–287 therefore use हरिस् and शम्भुस् and require
8.2.66, 8.3.14, and the repository's 6.3.111 identifier. They do **not** test or
repair the completed-pada visarga inputs above.

The active `BhoBhagoAghoApurvasyaYoshiSutra` now checks the lexical/a-purva domain,
requires rutva provenance for a final repha, and substitutes only consonantal y.
Regression tests reject the i/u-final visarga inputs above for this rule. The
table records the original diagnostic, not the output after that scope correction.
At that checkpoint the external-pada input model lacked explicit underlying
s/r identity for written visarga. The current model now has typed VisargaSource,
exact rutva occurrences and completed nominal derivation handoff; the shared
forward nominal index supplies source-backed candidates under a declared lexicon.
Rejecting incorrect yatva alone was not the completed solution. Unannotated
string inputs still do not establish a unique source on their own.
Do not infer a unique historical s/r identity from the
written sign, add output-specific substitutions, or silently treat these failures
as covered by the underlying-form benchmarks.

The source's displayed numbering varies between 6.3.110 and 6.3.111. This document
uses the existing executable repository identifier, without claiming the numbering
audit is complete.

### Guṇa composition and deferred इत् lifecycle

An exact-token replacement/deletion/composition trial for ordinary 6.1.87
passed the 291 sandhi benchmarks but failed `SubantaNumeralDeclensionTest`:
deleting the initial vowel of `sup-aut` invalidated a deferred it-designation.
That trial was withdrawn at the checkpoint. The later exact-position deferred
designation transfer implementation is described below and is now active in
ordinary guṇa; the withdrawn trial is historical evidence, not an open request
to implement the same migration again. Its lesson remains: do not bypass
designation checks, add a legacy fallback, or exclude the numeral context.
Focused vowel-sandhi tests alone do not cover this lifecycle requirement.

`deleteTermVarnas` now remaps surviving active/deferred designations through
exact token positions and reprojects their written spans. Its regression test
also requires rejection when the deleted range contains a designated token.
This addresses deletion bookkeeping only: composition of a still-deferred
affix and coalescence of a designated vowel still need explicit policies.

### Rutva-to-u intermediate representation

6.1.113 and 6.1.114 now replace the final rutva-derived repha only, retaining
the preceding short a. Their intermediate tokens are therefore a + u, not u
with an implicitly discarded a. The causal 6.1.87 follow-up coalesces that exact
pair into o and retains the preceding a's annotations. Regression tests check
both intermediate and final states, signs, term metadata, exact trace positions,
and rejection without 8.2.66 history. This does not solve arbitrary historical
position alignment or reconstruction of underlying s/r from written visarga.

Commentary evidence:
https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.1.113.htm
and https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.1.114.htm.

Benchmarks SANDHI_292–295 now require the explicit rutva/utva/guna sequence
for the commentary's vrksa atra and purusa yati/hasati/dadati examples, using
underlying s-final inputs. They exposed orchestration gaps: the post-tripadi
exception admitted guna after 6.1.114 but not 6.1.113, and did not admit the
causally subsequent purvarupa. The latter exception is now limited to consecutive
6.1.113 → 6.1.87 substitutions on the same target. Internal guna leaves the
state at PADA_FORMED so an exhausted external derivation reaches FINAL normally.

### Sarvanāmasthāna identity versus applicability

6.4.8 and 6.4.10 now select the five sup identities through a shared typed
helper, including retained source identity, rather than generated term IDs.
This is not a complete implementation of sarvanāmasthāna applicability:
gender restrictions, asambuddhi context, and the separate śi substitution
must still be audited against their designation rules. The helper deliberately
does not assert those conditions merely from an affix identity.

### Beginning-augment savarṇa composition

6.1.101 now lengthens the augment's final vowel, deletes the target's initial
coalescing vowel, and prepends the processed augment with annotated-token
insertion. The target retains its identity and metadata; the augment remains in
the dropped-term ledger. The shared composition operation validates adjacency,
the explicit 1.1.46 target relationship, and completed augment it-processing.
Its core test also verifies exact reprojection of a surviving target designation.
This removes the beginning-augment legacy merger from 6.1.101. The beginning-
augment branch of 6.1.87 now uses the same composition operation with its exact
guna replacement; tests cover e, o, and ar replacements while preserving target
identity, surviving nasal annotations, and orthographic signs. Ordinary 6.1.87
initially retained the legacy merger until the deferred-designation transfer
policy below was implemented.
General two-source accent/nasality coalescence and consumption of a designated
coalescing vowel still need explicit grammatical policies.

Ordinary 6.1.87 now uses exact replacement/deletion and annotated composition
with explicit transfer of surviving deferred suffix designations. The transfer
reprojects their written spans and token indices onto the surviving term, where
1.3.9 can perform exact lopa and record designation provenance. Composition still
rejects active designations and unfinished affix processing; the transfer is
opt-in rather than a fallback. Regression coverage includes the former numeral
failure and a direct guṇa → transferred-marker → 1.3.9 chain. The earlier failed
trial above records why the explicit transfer policy was needed.

## Sandhi sūtras added 2026-12-07, and those still open

Added, each checked against the Kāśikā (sanskritdocuments.org vyākhyā pages) and tested:

| Sūtra | Effect | Test |
| --- | --- | --- |
| 1.1.14 निपात एकाजनाङ् | a one-vowel nipāta other than आङ् is pragṛhya: इ इन्द्रम्, उ उत्तिष्ठ | `NipataPragrhyaSandhiTest` |
| 1.1.15 ओत् | an ओ-final nipāta is pragṛhya: अहो ईशाः | same |
| 1.1.16 सम्बुद्धौ शाकल्यस्येतावनार्षे | optional: विष्णो इति / विष्णविति / विष्ण इति | same |
| 1.1.17 उञः | optional: उ इति / विति (1.1.14 leaves उञ् before इति to it) | same |
| 6.1.104 नादिचि, 6.1.105 दीर्घाज्जसि च | now named prohibitions of 6.1.102 instead of inline checks: वृक्षौ, कुमार्यौ, कुमार्यः | `PurvasavarnaNishedhaTest` |
| 6.1.131 दिव उत् | apavāda of 6.1.66 for the pada दिव्: द्युभ्याम्, द्युभिः (was दिभ्याम्) | `DivaUtTest` |
| 8.2.68 अहन्, 8.2.69 रोऽसुपि | apavādas of 8.2.7: अहोभ्याम्, अहोभिः; अहः (after luk), अहर्ददाति, अहरहः | `AhanSandhiTest` |
| 8.3.21 उञि च पदे | obligatory y/v-lopa before the nipāta उ: स उ (8.3.19 no longer offers सयु) | `NipataPragrhyaSandhiTest` |
| 1.1.18 ऊँ | optional pragṛhya substitute ऊँ for उञ् before इति: ऊँ इति beside उ इति / विति | `NipataPragrhyaSandhiTest` |
| 6.1.98 अव्यक्तानुकरणस्यात इतौ | pararūpa of अत् + इ: पटिति (the pada carries the caller-supplied `AVYAKTANUKARANA` saṃjñā) | `AvyaktanukaranaSandhiTest` |
| 6.1.99 नाम्रेडितस्यान्त्यस्य तु वा | an āmreḍita imitation: optional पटत्पटेति, else पटत्पटदिति | same |
| 6.1.125 (pluta) | a pluta (caller-supplied `PLUTA` saṃjñā, written ३) stays apart before a vowel: अग्नी३ अत्र (a non-pragṛhya pluta also has the joined option of 6.1.130) | `AplutavadSandhiTest` |
| 6.1.129 अप्लुतवदुपस्थिते | a non-pragṛhya pluta before the upasthita इति is as if not pluta: सुश्लोकेति; अग्नी३ इति keeps its pluti | same |
| 6.1.130 ई३ चाक्रवर्मणस्य | optional for ई३ before any vowel: ही३ इदम् / हीदम्; with the Kāśikā's इष्टि, other plutas before a non-इति vowel too: वशा३ इयम् / वशेयम् | same |
| 1.1.19 ईदूतौ च सप्तम्यर्थे | an ई/ऊ-final pada whose rūpa is locative (after सुपां सुलुक्) is pragṛhya: गौरी अधि | `SaptamyarthePragrhyaTest` |
| 6.1.79, 6.1.80 धातोस्तन्निमित्तस्यैव | 6.1.79 now runs in kṛdanta derivations; a dhātu's ओ/औ takes अव्/आव् only when it is the guṇa/vṛddhi made before that y-affix: लव्य, पव्य | `YatVantadeshaTest` |
| 6.1.81 क्षय्यजय्यौ शक्यार्थे, 6.1.82 क्रय्यस्तदर्थे | with the requested meaning `SHAKYA` / `KRAYARTHA`: क्षय्य, जय्य, क्रय्य; otherwise क्षेय, जेय, क्रेय | same |
| 5.4.57, its vārttika डाचि द्वे, 6.1.100 नित्यमाम्रेडिते डाचि | डाच् after a doubled imitation in kriyāyoga: पटपटा, दमदमा (6.4.143 drops the ṭi अत्) | `DacAnukaranaTest` |
| 8.3.33 मय उञो वो वा | nipāta उ after a मय् before a vowel optionally व्: किमु उक्तम् / किम्वुक्तम्; needs the new sentence join of three padas | `MayaUnoSandhiTest` |
| 6.1.137–6.1.139, 8.3.5, भाष्य समो वा लोपमेके, 8.3.70 सुट् | सुट् before कृ in the listed senses: संस्स्करोति / सँस्स्करोति / संस्करोति / सँस्करोति, परिष्करोति, उपस्करोति | `SutKaratauTest` |
| 6.1.136 अडभ्यासव्यवायेऽपि, 8.3.71, vārttikas on 7.2.13 and 7.4.10 | सुट् across अट् or the abhyāsa: समस्करोत्, पर्यष्करोत् / पर्यस्करोत्, संचस्कार, परिचस्कार. The लिट् of कृ is asked for with `SASUTKA`, which gives संचस्करतुः, संचस्करिथ, संचस्करिव | `SutAcrossAugmentTest` |
| 6.1.134 सोऽचि लोपे चेत् पादपूरणम् | with `PADAPURANA`, stated for a verse: सैष दाशरथी रामः | same |
| 8.3.44 इसुसोः सामर्थ्ये | optional ष् after a word marked `ISI` or `USI` when the two words are construed (`SAMARTHYA`): सर्पिष्करोति / सर्पिः करोति, यजुष्करोति | same |
| 6.1.92 वा सुप्यापिशलेः | before a nāmadhātu (marked by the caller) 6.1.91's vṛddhi is optional: प्रार्षभीयति / प्रर्षभीयति | `VaSupyApishalehTest` |
| 8.2.107, 8.2.108 | a non-pragṛhya pluta एच् splits into आ३ + इ/उ, which becomes य्/व् before a vowel: अग्ना३यिन्द्रम्, पटा३वुदकम्; ३ is written after the pluta vowel | `PlutaEcTest` |
| 8.2.83, 8.2.84 | the last word of a sentence becomes pluta when answering a greeting or calling from afar (the caller names the situation); in calling from afar 8.2.107 does not split it: …देवदत्त३, …अग्निभूता३इ, …अग्निभूते३ | `PlutaSituationTest` |
| 8.4.5, 8.4.6, 8.4.7 | ṇatva from a prior compound member: इक्षुवणम्, प्रवणम्; शिरीषवणम् / शिरीषवनम् (herb or tree, two or three syllables); पूर्वाह्णः, अपराह्णः | `PurvapadaNatvaTest` |
| 8.4.3, 8.4.4, 8.4.8, 8.4.9, 8.4.10 | ṇatva across compound members by meaning (the caller names it): शूर्पणखा (a name), not after a ग-final member (ऋगयनम्); मिश्रकावणम्, अग्रेवणम्; इक्षुवाहणम्; क्षीरपाणाः (a country); क्षीरपाणम् / क्षीरपानम् (drinking) | `PurvapadaNatvaMeaningTest` |
| 8.4.16 आनि लोट् | the loṭ ending आनि after an upasarga with र्: प्रभवाणि, परिभवाणि, प्रयाणि | `AniLotTest` |
| 8.4.48 नादिन्याक्रोशे पुत्रस्य | in abuse, no doubling of the त् of पुत्र before आदिनी | `PutraAdiniTest` |
| 8.2.95, 8.2.97, 8.2.99, 8.2.100 | more situations that make the sentence-final ṭi pluta: a threat (चौर चौर३), weighing alternatives (…गृहा३इ), answering (…ददामि३), the end of a question (…अग्निभूता३इ); accent not modelled | `MorePlutaSituationTest` |
| 8.2.85, 8.2.94 | in a call from afar the है/हे itself is pluta (है३ देवदत्त, देवदत्त हे३) and 8.2.84 then leaves the last word; questioning to refute makes the last word pluta (…मात्थ३) | `MorePlutaSituationTest` |
| 8.2.93 | in answering a question the particle हि is optionally pluta: अकार्षं हि३ / अकार्षं हि | `PrshtaPrativacanaTest` |

Fixed alongside: 7.2.35 gave iṭ before y-initial affixes (लू + यत् → लविय); वल् excludes य्, so यत् and ण्यत् now take none.
The kṛdanta engine now accepts यत् (3.1.97). 6.1.88 वृद्धिरेचि ignored the 6.1.125 boundary block, so a pragṛhya merged before an ec
(माले + एते gave मालैते).

The nipāta saṃjñā is supplied with the pada (1.4.57 needs the meaning, असत्त्वे); it is never read from spelling.

Settled without a code change:

- 8.3.18 व्योर्लघुप्रयत्नतरः शाकटायनस्य: the lighter य्/व् is a matter of articulation with no distinct written form; the
  form in which 8.3.19 declines lopa (भोयत्र) already stands for it in writing.
- 8.4.50–52: an ācārya named in a sūtra marks an option (Siddhāntakaumudī, Bālamanoramā), and 8.4.51 सर्वत्र शाकल्यस्य
  denies doubling everywhere in Śākalya's view. So undoubled and doubled forms are both correct at every cluster, which the
  declined option of 8.4.46/8.4.47 already gives. The Nyāsa's obligatory reading of 8.4.50 and 8.4.52 is the minority view.
| 8.2.86–8.2.92 | a heavy vowel may carry the call (दे३वदत्त, देवद३त्त, कृष्णमि३त्र); ओ३म् opening a recitation; ये३ यजामहे; the praṇava for the ṭi (जिन्वतो३म्); the yājyā end (…ग्नया३इ); अनुब्रू३हि, श्रौ३षट्; ओ३ श्रा३वय | `MorePlutaTest` |
| 8.2.96, 8.2.98, 8.2.101–8.2.105 | अङ्ग कूज३ इदानीम्; अहिर्नु३ रज्जुर्नु (in the Veda both); अग्निचिद् भाया३त्; उपरि स्विदासी३त्; माणवक३ माणवक (optional); कटं कुरु३ ग्रामं च गच्छ; every word of a question or report | `MorePlutaTest` |
| 8.2.106 | settled without a code change: the written form of a pluta ऐ/औ does not change | — |
| 8.2.107 (narrowed) | splits a pluta एच् only in the Kāśikā's five situations | `MorePlutaTest` |
| 8.4.11–8.4.13 | ṇatva of the later member's stem-final न्, नुम् or ending न्, optional or (one vowel, k-class sound) obligatory; युवादि excepted | `StemEndingNatvaTest` |
