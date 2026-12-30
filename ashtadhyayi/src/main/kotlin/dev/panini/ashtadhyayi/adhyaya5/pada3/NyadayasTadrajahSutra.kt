package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.119 ञ्यादयस्तद्राजाः: the affixes of 5.3.112–5.3.118 are called तद्राज. */
object NyadayasTadrajahSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.119", text = "ञ्यादयस्तद्राजाः",
    hindiExplanation = "5.3.112 से यहाँ तक के प्रत्यय तद्राज कहलाते हैं।",
    type = SutraType.SAMJNA, chapter = 5, pada = 3, optional = false, kramaValue = 530119,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val taught = (112..118).map { "5.3.$it" }.toSet()

    private fun affix(state: DerivationState) = state.newTaddhita()?.second?.takeIf { it.createdBySutra in taught && !state.hasSamjna(it, Samjna.TADRAJA) }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) = requireNotNull(affix(context)).let {
        DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(it.id, Samjna.TADRAJA))), "5.3.119 calls ${it.upadesha} तद्राज.")
    }
}
