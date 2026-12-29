package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.14 आयुधाच्छ च: आयुधीय, आयुधिक. */
object AyudhacchaCaSutra : TaddhitaAffixSutra(
    "4.4.14", "आयुधाच्छ च",
    "आयुध से प्रकृत अर्थ में छ और ठन् होता है।",
    setOf(DerivationalMeaning.JIVATI), listOf("छ", "ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आयुध")
}
