package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.70 शेश्छन्दसि बहुलम्: in the Veda शि may be dropped: या क्षेत्रा, यानि वनानि. */
object ShesChandasiBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.70", text = "शेश्छन्दसि बहुलम्",
    hindiExplanation = "वेद में शि का बहुल करके लोप होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610070,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    /** The word is still a pada, whose carrier is now the stem: its न् goes by 8.2.7. */
    private fun dropped(context: DerivationState): DerivationState {
        val shi = requireNotNull(site(context)); val stem = context.terms[context.terms.lastIndex - 1]
        return context.removeTerm(shi.id, sutra).withSamjnas(context.samjnas.filter { it.targetId == shi.id && it.samjna == Samjna.PADA }.map { it.copy(targetId = stem.id) }.toSet())
    }

    /** शि after a stem that has its नुम् and its long vowel. */
    private fun site(context: DerivationState) = context.terms.lastOrNull()?.takeIf { "7.1.20" in context.appliedSutras && it.varnas == listOf(Svara.I) &&
        context.terms.dropLast(1).flatMap { term -> term.varnas }.takeLast(2) == listOf(Svara.AA, Vyanjana.NA) }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(dropped(context), "6.1.70 drops शि in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.1.70 declined.", applied = false))
}
