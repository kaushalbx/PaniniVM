package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 6.1.12: पाटूपट, of पाटि: the णि goes, the root is said twice, and the abhyāsa takes ऊक् and is long. */
object PaterNilukVartika : KrtAffixSutra(
    "vartika:6.1.12:pater-niluk", "पाटेर्णिलुक् चोक् च दीर्घश्चाभ्यासस्य",
    "पाटि से अच् में णि का लुक्, द्वित्व, अभ्यास को ऊक् और दीर्घ होता है: पाटूपट।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.nic && it.pres.isEmpty() && it.upapada == null && it.root("पट्")

    override fun rootForm(ask: KrtAsk) = "पाटूपट्"

    override fun give(state: DerivationState, affix: String, ask: KrtAsk?, form: String?) = super.give(state.withoutNic(), affix, ask, form)
}
