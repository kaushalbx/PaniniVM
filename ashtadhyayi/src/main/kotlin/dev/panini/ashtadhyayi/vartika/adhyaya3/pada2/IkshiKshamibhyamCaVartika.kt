package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.1: सुखप्रतीक्ष, बहुक्षम. */
object IkshiKshamibhyamCaVartika : KrtAffixSutra(
    "vartika:3.2.1:ikshi-kshamibhyam-ca", "ईक्षिक्षमिभ्यां चेति वक्तव्यम्",
    "कर्म उपपद रहते ईक्ष् और क्षम् से ण होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण"),
) {
    override fun applies(it: KrtAsk) = it.karman && (it.root("ईक्ष्") && it.pre == "प्रति" || it.root("क्षम्") && it.pres.isEmpty())
}
