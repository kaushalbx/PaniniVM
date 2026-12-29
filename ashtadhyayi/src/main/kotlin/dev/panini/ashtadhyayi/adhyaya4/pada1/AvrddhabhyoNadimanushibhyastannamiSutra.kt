package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.113 अवृद्धाभ्यो नदीमानुषीभ्यस्तन्नामिकाभ्यः: यामुन, ऐरावत, नार्मद. */
object AvrddhabhyoNadimanushibhyastannamiSutra : TaddhitaAffixSutra(
    "4.1.113", "अवृद्धाभ्यो नदीमानुषीभ्यस्तन्नामिकाभ्यः",
    "यमुना, इरावती, वितस्ता, नर्मदा आदि से प्रकृत अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अण्"), blocks = setOf("4.1.120"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("यमुना", "इरावती", "वितस्ता", "नर्मदा", "शिक्षिता", "चिन्तिता")
}
