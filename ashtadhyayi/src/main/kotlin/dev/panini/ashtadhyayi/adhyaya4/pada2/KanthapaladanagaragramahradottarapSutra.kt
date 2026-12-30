package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.142 कन्थापलदनगरग्रामह्रदोत्तरपदात्: दाक्षिकन्थीय, दाक्षिपलदीय, दाक्षिनगरीय, दाक्षिह्रदीय. */
object KanthapaladanagaragramahradottarapSutra : TaddhitaAffixSutra(
    "4.2.142", "कन्थापलदनगरग्रामह्रदोत्तरपदात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), blocks = setOf("4.2.117", "4.2.123", "4.2.124", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem() && listOf("कन्था", "पलद", "नगर", "ग्राम", "ह्रद").any(stem::endsWith)
}
