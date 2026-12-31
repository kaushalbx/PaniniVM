package dev.panini.ashtadhyayi.vartika.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.toVarnas

/** Vārttika on 6.4.149: अन्तितः beside अन्तिकतः. */
object AntikasyaTasiKadilopahVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.4.149:antikasya-tasi", text = "अन्तिकस्य तसि कादिलोप आद्युदात्तं च",
    hindiExplanation = "तसि परे अन्तिक के क से लेकर अन्त तक का लोप होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, kramaValue = 640149, optional = true,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override val source = SutraSource.Vartika("6.4.149", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.4.149.htm")
    override val appliesByDefault = false

    private fun stem(state: DerivationState) = state.takeIf { sutra !in it.appliedSutras && it.terms.size == 2 }?.terms?.let { (stem, affix) ->
        stem.takeIf { it.kind == TermKind.PRATIPADIKA && it.varnas == ANTIKA && affix.upadesha in setOf("तसिँ", "तसिल्") && !affix.itProcessingPending } }

    override fun matches(context: DerivationState) = stem(context) != null

    private fun cut(state: DerivationState, stem: DerivationTerm, sounds: Int) =
        DerivationChange(state.deleteTermVarnas(stem.id, stem.varnas.size - sounds, sounds, sutra), "$text: ${stem.surface} loses its last $sounds sounds.")

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState) = requireNotNull(stem(state)).let { stem ->
        listOf(cut(state, stem, 2), DerivationChange(state, "$number declined.", applied = false)) }

    private val ANTIKA = "अन्तिक".toVarnas()
}
