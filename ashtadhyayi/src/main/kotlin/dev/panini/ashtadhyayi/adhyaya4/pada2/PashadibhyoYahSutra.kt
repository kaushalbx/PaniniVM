package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.49 पाशादिभ्यो यः: पाश्या, तृण्या, धूम्या; the word is feminine. */
object PashadibhyoYahSutra : TaddhitaAffixSutra(
    "4.2.49", "पाशादिभ्यो यः",
    "समूह के अर्थ में पाशादि प्रातिपदिकों से य प्रत्यय होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("य"), blocks = setOf("4.2.47"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(74)
    override val feminine get() = true
}
