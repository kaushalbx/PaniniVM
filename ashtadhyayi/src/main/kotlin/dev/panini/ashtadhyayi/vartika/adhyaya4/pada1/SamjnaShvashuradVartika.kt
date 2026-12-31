package dev.panini.ashtadhyayi.vartika.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.1.96: श्वाशुरि, the son of a man named श्वशुर; श्वशुर्य is only from the
 * father-in-law (4.1.137). */
object SamjnaShvashuradVartika : TaddhitaAffixSutra(
    "vartika:4.1.96:samjna-shvashura", "सम्बन्धिशब्दानां तत्सदृशात् प्रतिषेधः",
    "श्वशुर जब किसी का नाम हो तब अपत्य अर्थ में इञ् होता है, यत् नहीं।",
    setOf(DerivationalMeaning.APATYA), listOf("इञ्"), blocks = setOf("4.1.137"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("श्वशुर") && state.says(DerivationalEnvironment.SAMJNA)
}
