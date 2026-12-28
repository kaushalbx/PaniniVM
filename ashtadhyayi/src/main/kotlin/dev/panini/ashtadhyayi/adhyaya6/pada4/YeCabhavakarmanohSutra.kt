package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.168 ये चाभावकर्मणोः: and before a taddhita in य् that does not mean a state or work: सामन्य, कर्मण्य; but राज्य. */
object YeCabhavakarmanohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.168", text = "ये चाभावकर्मणोः",
    hindiExplanation = "भाव-कर्म से भिन्न अर्थ के यकारादि तद्धित परे अन् प्रकृति से रहता है।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640168,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.144"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.varnas.firstOrNull() == Vyanjana.YA && state.context.requestedMeaning != DerivationalMeaning.TASYA_BHAVA &&
        it.stem.varnas.takeLast(2) == an && !state.forbidden(it, "6.4.144") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.forbid(at, "6.4.144", sutra), "6.4.168 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
