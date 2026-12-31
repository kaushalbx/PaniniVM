package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.58 अजादी गुणवचनादेव: पटीयस्, पटिष्ठ, beside पटुतर, पटुतम. That the word names a quality is stated; प्रशस्य, वृद्ध, अन्तिक, बाढ, युवन् and अल्प have them by 5.3.60–5.3.64. */
object AjadiGunavacanadEvaSutra : TaddhitaAffixSutra(
    "5.3.58", "अजादी गुणवचनादेव",
    "इष्ठन् और ईयसुन् गुणवाची से ही होते हैं।",
    setOf(DerivationalMeaning.VIBHAJYA, DerivationalMeaning.ATISHAYANA), listOf("इष्ठन्", "ईयसुँन्"), vibhasha = true, blocks = setOf("5.3.55", "5.3.57"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.GUNA_VACANA) || stem.isIn("प्रशस्य", "वृद्ध", "अन्तिक", "बाढ", "युवन्", "अल्प")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (state.context.requestedMeaning == DerivationalMeaning.ATISHAYANA) "इष्ठन्" else "ईयसुँन्")
}
