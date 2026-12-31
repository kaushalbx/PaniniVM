package dev.panini.ashtadhyayi.vartika.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.3.101: जागरा, जागर्या. */
object JagarterAkaroVaVartika : KrtAffixSutra(
    "vartika:3.3.101:jagarter-akaro-va", "जागर्तेरकारो वा",
    "जागृ से स्त्रीलिङ्ग भाव में अ विकल्प से होता है, पक्ष में श और यक्।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("अ", "श"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("जागृ")

    override fun rootForm(ask: KrtAsk, affix: String): String? = if (affix == "श") "जागर्य्" else null
}
