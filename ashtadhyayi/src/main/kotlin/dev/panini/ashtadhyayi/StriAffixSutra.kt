package dev.panini.ashtadhyayi

import dev.panini.core.Linga
import dev.panini.derivation.*
import dev.panini.ganapatha.GanaPatha
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * A sūtra of 4.1.3 स्त्रियाम् that gives a feminine affix. The speaker either names the affix, and the sūtra then only licenses it, or states what is so of
 * the word (an age, a kind, the wife of a man …) and leaves the affix to the sūtras ([Samjna.STRI_PRATYAYA]).
 */
abstract class StriAffixSutra(
    number: String, text: String, hindi: String,
    private val affix: String,
    blocks: Set<String> = emptySet(),
    vibhasha: Boolean = false,
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi, type = if (vibhasha) SutraType.VIBHASHA else SutraType.APAVADA,
    chapter = 4, pada = 1, optional = vibhasha, kramaValue = 410000 + number.substringAfterLast('.').toInt(),
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = blocks, stage = SutraStage.PRATYAYA_SELECTION,
), DerivationSutra {
    /** Whether the sūtra is about this stem. */
    protected abstract fun applies(stem: DerivationTerm, state: DerivationState): Boolean

    internal fun teaches(stem: DerivationTerm, state: DerivationState) = applies(stem, state)

    /** Whether the option is open to this stem: where a vārttika makes the affix constant for some. */
    protected open fun declinable(stem: DerivationTerm, state: DerivationState): Boolean = true

    /** A change the sūtra makes to the stem along with giving the affix. */
    protected open fun shape(state: DerivationState, stem: DerivationTerm): DerivationState = state

    protected fun DerivationState.stemBecomes(stem: DerivationTerm, sounds: List<Varna>) =
        replaceTermVarnaRange(stem.id, 0, stem.varnas.size, sounds, emptyMap(), sutra)

    /** The last sound gives place to [sounds] (अन्तादेश). */
    protected fun DerivationState.finalBecomes(stem: DerivationTerm, vararg sounds: Varna) = stemBecomes(stem, stem.varnas.dropLast(1) + sounds)

    private fun stem(state: DerivationState) = state.feminineStem(requested.getValue(affix))?.takeIf { applies(it, state) }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        val term = DerivationTerm("stri_pratyaya", affix, TermKind.PRATYAYA, upadesha = affix, createdBySutra = number, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(shape(context, stem).addTerm(term).copy(stage = DerivationStage.PRATYAYA_SELECTED), "$number introduces $affix after ${stem.surface}.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> = requireNotNull(stem(state)).let { stem ->
        listOf(apply(state)) + if (optional && declinable(stem, state)) listOf(DerivationChange(state, "$number declined.", applied = false)) else emptyList()
    }

    private companion object {
        val requested = mapOf("टाप्" to Samjna.TAP, "डाप्" to Samjna.DAP, "चाप्" to Samjna.CAP, "ङीप्" to Samjna.NIP, "ङीष्" to Samjna.NIS, "ङीन्" to Samjna.NIN,
            "ऊङ्" to Samjna.UNG, "ति" to Samjna.TI_PRATYAYA, "ष्फ" to Samjna.STRI_PRATYAYA, "ष्यङ्" to Samjna.STRI_PRATYAYA)
    }
}

/** A sūtra of 4.1.3 that keeps other sūtras' affixes from a stem. */
abstract class StriNishedhaSutra(number: String, text: String, hindi: String, private val forbids: Set<String>, vibhasha: Boolean = false, type: SutraType = SutraType.NISHEDHA) :
    Sutra<DerivationState, DerivationChange>(
        number = number, text = text, hindiExplanation = hindi, type = type,
        chapter = 4, pada = 1, optional = vibhasha, kramaValue = 410000 + number.substringAfterLast('.').toInt(),
        role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION,
        priority = SutraPriority.APAVADA, blocks = forbids, stage = SutraStage.PRATYAYA_SELECTION,
    ), DerivationSutra, StandingNishedha {
    protected abstract fun applies(stem: DerivationTerm, state: DerivationState): Boolean

    internal fun teaches(stem: DerivationTerm, state: DerivationState) = applies(stem, state)

    override fun matches(context: DerivationState) = context.feminineStem(null)?.let { applies(it, context) } == true

    override fun apply(context: DerivationState) = DerivationChange((forbids - context.blockedSutras.keys).fold(context) { state, other -> state.blockSutra(other, number) },
        "$number keeps ${forbids.joinToString()} from ${context.terms.first().surface}.")
}

/** The feminine stem that waits for its affix: [named], or whichever the sūtras choose. With null any request will do. */
internal fun DerivationState.feminineStem(named: Samjna?): DerivationTerm? {
    if (stage != DerivationStage.INITIAL && stage != DerivationStage.PRATYAYA_SELECTED || context.rupa.linga != Linga.STRI) return null
    val stem = terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA } ?: return null
    return stem.takeIf { it.asksFor(named, this) }
}

private val feminineRequests = setOf(Samjna.TAP, Samjna.DAP, Samjna.CAP, Samjna.NIP, Samjna.NIS, Samjna.NIN, Samjna.UNG, Samjna.TI_PRATYAYA, Samjna.STRI_PRATYAYA)

/** The speaker names this affix, or leaves it to the sūtras. */
internal fun DerivationTerm.asksFor(named: Samjna?, state: DerivationState) = BlockedOperationDomain.STRI_PRATYAYA_SELECTION !in state.blockedOperations && state.samjnas.any {
    it.targetId == id && (it.samjna == Samjna.STRI_PRATYAYA || if (named == null) it.samjna in feminineRequests else it.samjna == named) }

/** The speaker names some other affix than [own]. */
internal fun DerivationState.namesOtherThan(own: Samjna) = samjnas.any { it.samjna in feminineRequests && it.samjna != own && it.samjna != Samjna.STRI_PRATYAYA }

internal fun DerivationTerm.endsInA() = varnas.lastOrNull() == Svara.A
internal fun DerivationTerm.headIs(vararg members: String) = compoundHeadUpadesha in members
internal fun DerivationTerm.madeWith(vararg affixes: String) = sourceSuffixUpadeshas.any { it in affixes }

/** The sound before the last. */
internal fun DerivationTerm.upadha(): Varna? = varnas.getOrNull(varnas.size - 2)

private val ajadi: Set<List<Varna>> by lazy { requireNotNull(GanaPatha.get(45)).members.mapTo(mutableSetOf<List<Varna>>()) { it.text.toVarnas() }.apply { add("होढा".toVarnas()) } }

/** The अजादि of 4.1.4, which the gaṇa lists with their टाप्: अज, and the consonant stems क्रुञ्च्, उष्णिह्, देवविश्. */
internal fun DerivationTerm.isAjadi() = (if (endsInA()) varnas.dropLast(1) + Svara.AA else varnas + Svara.AA) in ajadi || when (compoundHeadUpadesha) {
    "फल" -> purvapadaUpadesha in setOf("सम्", "भस्त्रा", "अजिन", "शण", "पिण्ड", "त्रि")
    "पुष्प" -> purvapadaUpadesha in setOf("सत्", "प्राच्", "काण्ड", "प्रान्त", "शत", "एक")
    "मूल" -> purvapadaUpadesha == "नञ्"
    else -> false
}

/** Before ई of ङीप्, ङीष्, ङीन् the stem is भ (1.4.18): प्राची, द्विपदी, प्रष्ठौही. */
internal fun DerivationState.bhaBeforeNgi(): TaddhitaJunction? = terms.takeLast(2).takeIf {
    it.size == 2 && it[0].kind == TermKind.PRATIPADIKA && it[1].upadesha in setOf("ङीप्", "ङीष्", "ङीन्") && !it[1].itProcessingPending && hasSamjna(it[0], Samjna.BHA)
}?.let { (stem, affix) -> TaddhitaJunction(stem, affix) }
