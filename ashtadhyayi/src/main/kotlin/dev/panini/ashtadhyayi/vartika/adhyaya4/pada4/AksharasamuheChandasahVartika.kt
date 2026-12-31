package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.140: छन्दस्, a number of syllables, takes यत् with no sense of its own: छन्दस्य. */
object AksharasamuheChandasahVartika : TaddhitaAffixSutra(
    "vartika:4.4.140:akshara-samuhe", "अक्षरसमूहे छन्दसः स्वार्थ उपसंख्यानम्",
    "अक्षरों के समूह के वाचक छन्दस् से स्वार्थ में यत् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("यत्"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("छन्दस्")
}
