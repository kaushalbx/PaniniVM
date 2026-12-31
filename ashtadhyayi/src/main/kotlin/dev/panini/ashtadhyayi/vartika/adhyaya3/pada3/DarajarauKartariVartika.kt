package dev.panini.ashtadhyayi.vartika.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.3.20: दाराः, a wife, and जाराः, a lover, of the agent; the णि of दारि and जारि goes. */
object DarajarauKartariVartika : KrtAffixSutra(
    "vartika:3.3.20:darajarau", "दारजारौ कर्तरि णिलुक् च",
    "दार और जार में कर्ता अर्थ में घञ् होता है और णि का लुक् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("घञ्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.nic && it.pres.isEmpty() && it.upapada == null && it.root("दॄ", "जॄ")

    override fun rootForm(ask: KrtAsk) = if (ask.root("दॄ")) "दार्" else "जार्"

    override fun give(state: DerivationState, affix: String, ask: KrtAsk?, form: String?) = super.give(state.withoutNic(), affix, ask, form)
}
