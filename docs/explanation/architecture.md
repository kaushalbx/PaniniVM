# PaniniVM Architecture & Segmented ANTLR4 Parser Specification

## Overview

PaniniVM provides an execution runtime for Sanskrit utterances specified in Pāṇinian segmented form (`Prakṛti + Pratyaya`). The canonical ANTLR4 pair `VyakaranamLexer.g4` and `VyakaranamParser.g4` creates the grammar parse tree, and `VyakaranamAstBuilder` constructs the typed AST. `VyakaranamExecutionAdapter` binds that AST directly to dhātu invocations and an `ExecutionProgram`. `OperationResolver` selects a registered executable meaning from grammatical features and kāraka signatures, after which the internal pipeline plans and executes it.

```text
segmented utterance
    -> canonical vyākaraṇa AST
    -> direct execution binding
    -> registered dhātu-operation resolution
    -> planning and authority checks
    -> action execution
```

Executable meanings are registered in the execution package. Dhātupāṭha entries contain linguistic data only and do not depend on runtime actions.

Sentence rules use `SutraScope.VAKYA`; no separate kāraka-rule base class or parallel rule framework exists.

---

## 1. Centralized & Partitioned Pāṇinian Saṁjñās & Artha (`:core`)

All grammatical labels and meanings are centralized in `:core` under `dev.panini.shiksha`:

### Saṁjñā Partitioned Hierarchy (`dev.panini.shiksha.Samjna`)
- **`Unit`**: `DHATU`, `PRATYAYA`, `ANGA`, `PADA`, `PRATIPADIKA`, `SAMASA`, `AVAYAVA` (1.3.1, 1.4.13, 1.4.14).
- **`Affix`**: `KRT`, `UNADI`, `TADDHITA`, `SARVADHATUKA`, `ARDHADHATUKA`, `GHAN`, `NVUL`, `TRC`, `KTA`, `SHATRU`, `SHANAC`, `GHINUN`, `AN`, `IN`, `CHHA`, `MATUP`, `MAYAT`, `TAL`... (3.1.93, 3.3.1, 4.1.76).
- **`Phono`**: `VRDDHI`, `GUNA`, `IK`, `AC`, `HAL`, `SAMYOGA`, `ANUNASIKA`, `SAVARNA`, `IT`, `CONSONANT_STEM` (1.1.1, 1.1.2, 1.1.7).
- **`Stem`**: `NADI`, `GHI`, `BHA`, `GHU`, `PRAGRHYA`, `SARVANAMA`, `APRUKTA`, `SAMBUDDHI`, `SARVANAMASTHANA`, `ABHYASA` (1.4.3, 1.4.7, 1.4.18).
- **`Avyaya`**: `AVYAYA`, `NIPATA`, `GATI`, `UPASARGA` (1.1.37, 1.4.56, 1.4.59).
- **`Karaka`**: `KARTA`, `KARMA`, `KARANA`, `SAMPRADANA`, `APADANA`, `ADHIKARANA` (1.4.23 - 1.4.55).
- **`Rudhi`**: `data class Rudhi(val word: String)` (Conventional lexical names).

### Artha Partitioned Hierarchy (`dev.panini.shiksha.Artha`)
- **`Karaka`**: `KARTA`, `KARMA`, `KARANA`, `SAMPRADANA`, `APADANA`, `ADHIKARANA`, `BHAVA`.
- **`Dispositional`**: `TAATSIILYA`, `TADDHARMA`, `TATSADHUKARI`, `SHILPA`, `AASHIS`.
- **`Taddhita`**: `APATYA`, `RAGATA`, `SAMUHA`, `MATVARTHIYA`, `THAK`, `BHAVA_TADDHITA`.
- **`Rudhi`**: `data class Rudhi(val devanagari: String, val english: String?)`.
- **`Explanation`**: `data class Explanation(val hindi: String, val english: String?)`.

---

## 2. Declarative Uṇādipāṭha Subsystem (`:unadipatha`)

The Uṇādipāṭha module states the Uṇādi rules (Aṣṭādhyāyī 3.3.1 *उणादयो बहुलम्*) as data:

- **Source text**: all 748 sūtras are catalogued with their affix and the Siddhāntakaumudī on them (`UnadiPathaCatalog`).
- **Rules**: every sūtra has a rule that follows the source text (`UnadiPatha.sutras`) and lists the words it makes, 1,803 in all, each with its root, the form of the root before the affix, the affix, the gender and the sense. The exceptions a word needs are named with it; the 61 words whose exceptions were worked out from the finished word, and are not in the commentary, are marked `inferred`.

- **Suffix Assignment Only**: Performs suffix assignment without taking part directly in Sandhi or morpho-phonological rule applications.
- **Etymological Reverse Lookup**: Maps `(Dhātu, Pratyaya) → Saṁjñās` and nominal words to their underlying root + suffix breakdown.
- **Stem Classification**: `UnadiAnalyzer` classifies parsed nominal stems into `RUDHI_PRATIPADIKA` (conventional noun e.g. `दारु`, `शारु`) vs `YAUGIKA_PRATIPADIKA` (derivational noun e.g. `कारु`, `पायु`).
- **Derivation Bridge (`UnadiDerivationEngine`)**: Puts the root and the affix into a `DerivationState`, and the Aṣṭādhyāyī rules do the rest. Every word is derived this way and tested against the source (`UnadiWordsTest`), upapadas and ready-made forms (nipātana) included.
- **Lexicon and gender**: Derived stems whose gender the vṛtti gives go into the noun lexicon (`TaughtAdjectives`, `UnadiLingaAttestations`).
- **Kāraka**: A word taught in the sense of an instrument helps to tell the karaṇa from the kartā of a passive (`VoiceRoleConstruction`).
- **PVM**: `वा + उण् + सुँ` in a program is वायुः, by 1.1 (`UnadiWords`), and `डुकृञ् + उणादि(मनिन्) + सुँ` कर्म, by 4.144. `PlainUnadiAffixes` says which affixes need the marker. The editors offer these affixes and show their words.
- **Accent**: `WordAccent.unadi` gives the accent of a word from its affix (3.1.3, 6.1.163, 6.1.193, 6.1.197).

The **Phiṭsūtras** (`:phitsutra`, which needs only `:core`) are the matching rules of accent for words that have no root and affix: 87 sūtras in four pādas, one file each. `WordAccent.stem` asks them.
`SentenceAccents` (`:execution`) puts these together for a sentence of a program: the accents of its words, then `SentenceAccent` (8.1), then `PlutaAccent` (8.2) where an occasion is stated.

---

## 3. Executable Liṅgānuśāsanam Subsystem (`:linganushasanam`)

The `:linganushasanam` module provides an authentic Sūtra-by-Sūtra gender resolution engine modeling Pāṇini's *Liṅgānuśāsanam*:

- **Individual Sūtra Architecture**: Every rule is implemented as an individual `LinganushasanaSutra` object under `adhyaya1` (*Strīliṅgam*), `adhyaya2` (*Puṃliṅgam*), `adhyaya3` (*Napuṃsakaliṅgam*), `adhyaya4` (*Viśeṣyanighnaliṅgam*), and `adhyaya5` (*Samāsaliṅgam*).
- **Rule Registry & Engine**: `LinganushasanamRegistry` catalogs cataloged Sūtras, and `LinganushasanamEngine` evaluates gender queries against a structured `LingaRuleContext`.
- **Integration**: Dynamically drives compound final gender resolution in `SamasaEngine` (Sūtras 5.1 `परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः`, 5.2 `स नपुंसकम्`, 5.3 `अनेकमन्यपदार्थे`) and nominal stem gender determination in `SubantaEngine`.

---

## 4. Grammatical Form Specification (सुप्तिङन्तं पदम्)

In accordance with Pāṇini's definition *सुप्तिङन्तं पदम्* (1.4.14), every declinable nominal or conjugable verb must be explicitly segmented with its suffix:

### Nominal Subanta Padas (`subantaPada` / `sankhyaPada`)
- **Format**: `nominalBase (+ stem)* + supPratyaya`
- **Examples**:
  - `एक + अम्` (Numeral stem `एक` + 2nd Vibhakti singular `अम्`)
  - `द्वि + औट्` (Numeral stem `द्वि` + 2nd Vibhakti dual `औट्`)
  - `त्रि + शस्` (Numeral stem `त्रि` + 2nd Vibhakti plural `शस्`)
  - `द्वि + तीय + अम्` (Ordinal stem `द्वि + तीय` + 2nd Vibhakti singular `अम्`)
  - `त्रि + तीय + अंश + अम्` (Fraction stem `त्रि + तीय + अंश` + 2nd Vibhakti singular `अम्`)
  - `सार्ध + द्वि + औट्` (Rational fraction `सार्ध + द्वि` = 2.5 + 2nd Vibhakti singular `अम्`)
  - `अभि + अधिक + शत + अम्` (Modifier stem `अभि + अधिक + शत` = 100 + 2nd Vibhakti singular `अम्`)
  - `ज्या + नवति + अम्` (Trigonometric stem `ज्या + नवति` = $\sin(90^\circ)$ + 2nd Vibhakti singular `अम्`)
  - `यन्त्र + सुँ` (Nominal stem `यन्त्र` + 1st Vibhakti singular `सुँ`)
  - `फल + अम्` (Result reference `फल` + 2nd Vibhakti singular `अम्`)
  - `युज् + ल्युट् + ङस् पूर्व + अम् फल + अम्` (`योजनस्य पूर्वं फलम्`, the previous result of addition)
  - `युज् + ल्युट् + ङस् द्वि + तीय + अम् फल + अम्` (`योजनस्य द्वितीयं फलम्`, the second result of addition)

---

## 4. Syncretic Sup Endings and Kāraka Resolution

A sup surface may represent more than one slot. In particular:

```text
भ्याम् → {तृतीया-द्विवचन, चतुर्थी-द्विवचन, पञ्चमी-द्विवचन}
```

`PadaAnalyzer` preserves all candidates. The sentence analyzer then applies semantic dhātu-valency facts and ordered sūtras:

```text
राम + भ्याम् … दा
  → 1.4.32 सम्प्रदान
  → 2.3.13 चतुर्थी

लेखनी + भ्याम् … लिख्
  → 1.4.42 करण
  → 2.3.18 तृतीया

राम + भ्याम् … पलाय्
  → 1.4.24 अपादान
  → 2.3.28 पञ्चमी
```

The currently registered sentence rules are stored in `adhyaya1/pada4/*Sutra.kt` and `adhyaya2/pada3/*Sutra.kt`.

---

## 5. `.pvm` Script File Format & `PvmUktiSadhaka` Engine

`.pvm` (PaniniVM) files store sequential Pāṇinian grammatical and semantic program instructions.

### First-class Saṃjñā-Kriyā Definitions

Reusable operations are declared as saṃjñā blocks and registered as semantic
procedures. Their bodies execute in isolated child scopes and may invoke other
definitions, including definitions loaded from sibling `.pvm` files.

The signature compiler recognizes named `मान` declarations with individual
`सङ्ख्या`, `शब्द`, or `सूची` types and either a primitive or named structured
`परिणाम`. Calls support positional कर्म terms and named ṣaṣṭhī/dvitīyā pairs.
Dispatch combines अधिकार domains, visibility, precedence, and अन्तरतम typed
overload matching.

Pipeline execution transports `SanskritValue` instances, not rendered strings,
between saṃjñā stages. `SanskritValue.Rupa` represents a named structured result
and preserves typed fields through the sūtra codec and persistent-state codec.
`SamjnaScriptValidator` checks declarations, calls, pipeline compatibility, and
schema references without running the program.

### `PvmUktiSadhaka` (Pāṇinian Grammatical Rūpa-Siddhi)
The `PvmUktiSadhaka` engine evaluates parsed AST nodes to perform full `rūpa-siddhi` (रूपसिद्धि) on segmented `.pvm` script lines:
- **`sadhayaSubanta(subantaPada)`**: Binds `MūlaPrātipadika`, `KṛdantaPrātipadika`, `UṇādyantaPrātipadika`, or `SamāsaPrātipadika` with `SupAffix` via `SubantaEngine` to derive exact declension surfaces.
- **`sadhayaTinganta(tingantaPada)`**: Binds Dhātu root, `Upasarga` prefixes, Lakāra mode, and `TingAffix` via `TingantaEngine` to derive exact verbal conjugation surfaces.

---

## 6. Nominal Sentence (NamaVakya) Execution

For nominal sentences (statements lacking an explicit verb, i.e. `NamaVakya`), the engine implicitly maps the action to the copular root **`असँ`** (`AsDhatu` / "to be / to exist"). Grammatical case roles are resolved directly from parsed case suffixes:
- **PRATHAMA (`सुँ`)** maps to `Karaka.KARTR` (Agent).
- **DVITIYA (`अम्`)** maps to `Karaka.KARMAN` (Object).

---

## 7. Purely Semantic Positional Reference Resolution

Positional reference terms (such as `अन्तिम`/`चरम` - last, and `उपान्तिम`/`उपान्त` - penultimate) are resolved as purely semantic references to step results or history in the execution context rather than opaque variable names:
- **Value Lookup**: Maps to the last (`resultHistory.last()`) or penultimate (`resultHistory[size-2]`) step outputs.
- **Assignment Compatibility**: If a positional term is the target of an active assignment (e.g. maps to `SAMPRADANA` of the verb `दा`), the compiler treats it as a local variable declaration to ensure loop assignments function correctly without environment collisions.

---

## 8. Verification

Run the full test suite:
```powershell
./gradlew test --no-daemon
```
