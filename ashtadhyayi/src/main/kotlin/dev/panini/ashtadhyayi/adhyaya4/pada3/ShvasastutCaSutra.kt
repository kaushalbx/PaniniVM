package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.3.15 श्वसस्तुट् च: शौवस्तिक. */
object ShvasastutCaSutra : TaddhitaAffixSutra(
    "4.3.15", "श्वसस्तुट् च",
    "श्वस् से शैषिक अर्थ में ठञ् विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), vibhasha = true, blocks = setOf("4.3.23", "6.4.148", "4.2.114", "4.3.11", "4.3.16", "4.3.25"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("श्वस्")

    /** तुट्, once 7.3.50 has made इक of the affix. */
    private fun awaitsTut(state: DerivationState) = state.taddhitaJunction()?.affix?.takeIf {
        it.upadesha == "ठञ्" && it.createdBySutra == number && it.varnas == listOf(Svara.I, Vyanjana.KA, Svara.A) }

    override fun matches(context: DerivationState) = awaitsTut(context) != null || super.matches(context)

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val affix = awaitsTut(state) ?: return super.applyAll(state)
        return listOf(DerivationChange(state.replaceTermVarnaRange(affix.id, 0, 1, listOf(Vyanjana.TA, Svara.I), mapOf(1 to 0), sutra)
            .let { it.copy(samjnas = it.samjnas.filterNot { s -> s.samjna == Samjna.BHA }.toSet()) }, "4.3.15 gives the affix तुट्."))
    }
}
