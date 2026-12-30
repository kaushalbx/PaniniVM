package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.140 ज्वलितिकसन्तेभ्यो णः: ज्वालः, ज्वलः; चालः, चलः. By the vārttika तन् after अव: अवतानः. */
object JvalitikasantebhyoNahSutra : KrtAffixSutra(
    "3.1.140", "ज्वलितिकसन्तेभ्यो णः",
    "उपसर्गरहित ज्वल् से कस् तक की धातुओं से विकल्प से ण होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण", "अच्"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && !it.nic && (it.pres.isEmpty() && it.isJvaladi || it.root("तन्") && it.pre == "अव")
    override fun affixesFor(ask: KrtAsk) = if (ask.root("तन्")) listOf("ण") else affixes
}
