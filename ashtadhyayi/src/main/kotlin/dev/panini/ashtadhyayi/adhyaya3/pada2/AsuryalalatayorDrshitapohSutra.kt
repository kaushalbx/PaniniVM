package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.36 असूर्यललाटयोर्दृशितपोः: असूर्यम्पश्य, ललाटन्तप. */
object AsuryalalatayorDrshitapohSutra : KrtAffixSutra(
    "3.2.36", "असूर्यललाटयोर्दृशितपोः",
    "असूर्य रहते दृश् से और ललाट रहते तप् से खश् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"),
) {
    override fun applies(it: KrtAsk) = it.karman && (it.up("असूर्य") && it.root("दृश्") || it.up("ललाट") && it.root("तप्") && !it.nic)
}
