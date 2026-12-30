package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.20 परावरयोगे च: अप्राप्य नदीं पर्वतः स्थितः, अतिक्रम्य पर्वतं नदी स्थिता. */
object ParavarayogeCaSutra : KrtAffixSutra(
    "3.4.20", "परावरयोगे च",
    "पर या अवर के योग में क्त्वा होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("क्त्वा"),
) {
    override fun applies(it: KrtAsk) = it.upapada in setOf(null, "नञ्") && it.says(DerivationalEnvironment.PARAVARA)
    override fun affixesFor(ask: KrtAsk) = if (ask.pres.isEmpty()) affixes else listOf("ल्यप्")
}
