# Module `:unadipatha`

Declarative Uṇādipāṭha subsystem performing suffix assignment and etymological stem analysis.

## Overview

The `:unadipatha` module implements:
- **Complete source catalog**: all 748 sūtras, in source order across all 5 Adhyāyas, with प्रत्यय and सिद्धान्तकौमुदी text from [ashtadhyayi.com/unaadi](https://ashtadhyayi.com/unaadi). Access it through `UnadiPatha.sourceSutras` or `UnadiPathaCatalog`.
- **A rule for every sūtra**: `UnadiPatha.sutras` holds all 748, one file each, in source order, with the number, wording and affix of the source. (`modeledSourceSutras` and `executableSutras` are the same list.)
- **The words**: each sūtra lists the words it makes, 1,803 in all. An `UnadiWord` gives the root, what the sūtra leaves of the root before the affix, the affix, any upapada, the gender and the sense. It also names the rules of the Aṣṭādhyāyī that do not apply to that word, by nipātana or by the बहुलम् of 3.3.1. Where the commentary does not say which rules those are, they were worked out from the finished word, and the word says so (`inferred`, 61 words). The sūtras of Adhyāya 1 also state each operation on the root (āgama, lopa, substitution) as data.
- **Every word is derived**: `UnadiWordsTest` puts the root and the affix through the Aṣṭādhyāyī and compares the result with the word.
- **The stored commentary has misprints**. Where the sūtra and its root settle the form, the word is given in that form: मीर for भीर (2.26), तृपत् for तृषत् (2.85), निषद्वर for निपद्वर (2.123), कुक्ष for उक्ष (3.68), गृत्स for गुत्स (3.69), मरत for मनत (3.110). The text on 2.13 breaks off, so its last words are given from the roots the sūtra names.
- **Missing roots**: Roots absent from the current Dhātupāṭha are retained explicitly as `rootReferences` instead of being discarded or guessed.
- **Reverse Etymological Lookup**: `(Dhātu, Pratyaya) → Saṁjñā` and nominal word decomposition.
- **`UnadiAnalyzer`**: Classifies stems into `RUDHI_PRATIPADIKA` (conventional noun e.g. `दारु`, `शारु`) vs `YAUGIKA_PRATIPADIKA` (derivational noun e.g. `कारु`, `पायु`).
