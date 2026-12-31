package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.ashtadhyayi.adhyaya5.pada3.dhaAfter
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/**
 * Vārttika on 6.3.109: before the affix धा षष् may take उ for its final, and the ध् becomes ढ्: षोढा or षड्धा. By its plural the vārttika means
 * the धा of 5.3.42 and 5.3.43, not the root in षड् दधाति (Kāśikā).
 */
object DhasuVaShashaUtvamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.3.109:dhasu", text = "धासु वा षष उत्वं भवत्युत्तरपदादेश्च ष्टुत्वम्",
    hindiExplanation = "धा प्रत्यय परे षष् के अन्त्य को विकल्प से उ और धकार को ढकार होता है: षोढा, षड्धा।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 3, optional = true, kramaValue = 630109,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override val source = SutraSource.Vartika("6.3.109", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.3.109.htm")
    override val appliesByDefault = false

    private val shash = listOf(Vyanjana.SSA, Svara.A, Vyanjana.SSA)

    private fun dha(context: DerivationState) = context.dhaAfter("षष्")?.takeIf { context.terms.first().varnas == shash && it.varnas == listOf(Vyanjana.DHA, Svara.AA) }

    override fun matches(context: DerivationState) = dha(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val dha = requireNotNull(dha(context))
        // The उ is put last: 6.1.87 joins the latest one with the अ before it.
        return DerivationChange(context.replaceTermVarna(dha.id, 0, listOf(Vyanjana.DDHA), sutra)
            .replaceTermVarna(context.terms.first().id, 2, listOf(Svara.U), sutra).copy(stage = DerivationStage.ANGAKARYA), "$text: षष् + धा → षउ + ढा.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$sutra declined: षड्धा.", applied = false))
}
