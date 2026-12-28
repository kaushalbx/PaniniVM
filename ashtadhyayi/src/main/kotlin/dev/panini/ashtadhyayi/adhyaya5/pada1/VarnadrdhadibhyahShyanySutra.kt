package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.123 वर्णदृढादिभ्यः ष्यञ्च: शौक्ल्य, शुक्लिमन्; दार्ढ्य, द्रढिमन्. */
object VarnadrdhadibhyahShyanySutra : TaddhitaAffixSutra(
    "5.1.123", "वर्णदृढादिभ्यः ष्यञ्च",
    "वर्णवाची और दृढादि से भाव अर्थ में ष्यञ् और इमनिच् होते हैं।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("ष्यञ्", "इमनिँच्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.VARNA_VACANA) || stem.inGana(163) || stem.isIn("दृढ")
}
