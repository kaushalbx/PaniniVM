package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.1.174 ते तद्राजाः: the affixes of 4.1.168–4.1.173 are called तद्राज. */
object TeTadrajahSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.174", text = "ते तद्राजाः",
    hindiExplanation = "4.1.168 से 4.1.173 तक के प्रत्यय तद्राज कहलाते हैं।",
    type = SutraType.SAMJNA, chapter = 4, pada = 1, optional = false, kramaValue = 410174,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    // 4.1.176 and 4.1.177 read the name before the affix has done anything.
    blocks = TaddhitaLuk.stemRules,
), DerivationSutra {
    private val taught = (168..173).map { "4.1.$it" }.toSet()

    private fun affix(state: DerivationState) = state.newTaddhita()?.second?.takeIf { it.createdBySutra in taught && !state.hasSamjna(it, Samjna.TADRAJA) }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) = requireNotNull(affix(context)).let { DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(it.id, Samjna.TADRAJA))), "4.1.174 calls ${it.upadesha} तद्राज.") }
}
