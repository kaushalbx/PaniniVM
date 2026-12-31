package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.49: वर्णसंघाट beside वर्णसंघात. */
object KarmaniSamiCaVartika : KrtAffixSutra(
    "vartika:3.2.49:karmani-sami-ca", "कर्मणि समि च",
    "कर्म उपपद रहते सम्-हन् से अण् होता है और अन्त्य को ट् विकल्प से होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अण्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("हन्") && it.pre == "सम्"

    override fun rootForms(ask: KrtAsk, affix: String): List<String?> = listOf("घट्", null)
}
