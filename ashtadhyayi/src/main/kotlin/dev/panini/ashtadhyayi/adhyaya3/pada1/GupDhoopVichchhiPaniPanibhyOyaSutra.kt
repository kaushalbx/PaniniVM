package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.28 गुपूधूपविच्छिपणिपनिभ्य आयः: गोपायति, धूपायति, विच्छायति, पणायति, पनायति. पण् takes it only in the sense of praising, which the speaker states; buying and selling,
 * it is शतस्य पणते. A stem in आय has no ātmanepada (Kāśikā).
 */
object GupDhoopVichchhiPaniPanibhyOyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.28",
    text = "गुपूधूपविच्छिपणिपनिभ्य आयः",
    hindiExplanation = "गुप्, धूप्, विच्छ्, पण् (स्तुति में) और पन् से आय प्रत्यय होता है: गोपायति।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310028,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        // विच्छ् takes it before the श of its gaṇa can come in.
        val root = context.rootForAyadi("01.0461", "01.0462", "01.0507", "01.0508") ?: context.rootForAyadi("06.0159", atLakara = true) ?: return null
        val atmanepada = context.effectiveContext.rupa.pada == PadaType.ATMANEPADA
        return root.takeIf { (!atmanepada || context.isBhavaKarman() || context.effectiveContext.requestedSanadi == setOf("णिच्")) && (it.sourceDhatuId != "01.0507" || DerivationalEnvironment.STUTI in context.effectiveContext.environments) }
    }

    /** The bare root with आय, for a noun of action. */
    private fun bhava(context: DerivationState) = context.context.requestedKrt.isEmpty() && context.effectiveContext.rupa.lakara == null &&
        context.effectiveContext.requestedMeaning == DerivationalMeaning.BHAVA &&
        context.allEffectiveTerms.any { it.upadesha in named || it.surface in named } && context.allEffectiveTerms.none { it.upadesha == "आय" }

    private val named = setOf("गुप्", "धूप", "धूप्", "विच्छ्", "पण्", "पन्")

    override val appliesByDefault = false

    override fun matches(context: DerivationState) = bhava(context) || root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        // णिच् goes on the finished stem, as गोपाय has lost its अ before it: गोपाययति, अजुगोपायत्.
        if (!bhava(context) && context.effectiveContext.requestedSanadi == setOf("णिच्")) {
            val root = requireNotNull(root(context))
            val guna = if (root.varnas.size == 3 && root.varnas[1] == Svara.U) root.varnas.toMutableList().also { it[1] = Svara.O } else root.varnas
            val stem = guna + listOf(Svara.AA, Vyanjana.YA)
            return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, stem, emptyMap(), sutra).withoutAyadi(root.sourceDhatuId!!),
                "3.1.28 gives the root आय; with the guṇa of 7.3.86, and without its अ before णिच् (6.4.48), the stem is ${stem.toDevanagari()}.")
        }
        val aya = DerivationTerm("aya", "आय", TermKind.PRATYAYA, upadesha = "आय", createdBySutra = sutra)
        return DerivationChange(if (bhava(context)) context.addTerm(aya) else context.insertBeforeTingOrLingAugment(aya), "3.1.28 gives the root आय.")
    }

    /** 3.1.31 आयादय आर्धधातुके वा: before an ārdhadhātuka the affix is optional; the form without it is given first. */
    override fun applyAll(state: DerivationState): List<DerivationChange> = if (state.ayadiBeforeSanPending())
        listOf(apply(state), DerivationChange(state.withoutAyadi("01.0461", "01.0462", "01.0507", "01.0508", "06.0159"), "3.1.31: the affix is left out before सन्."))
    else listOfNotNull(apply(state),
        DerivationChange(state, "3.1.31: the affix is optional before an ārdhadhātuka.", applied = false).takeIf { !bhava(state) && state.ayadiOptional() && (state.isBhavaKarman() || root(state)?.sourceDhatuId !in setOf("01.0507", "01.0508")) })
}
