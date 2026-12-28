package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.164 इनण्यनपत्ये: a stem in इन् stays before अण् that does not mean a descendant: स्राग्विण. */
object InanyanapatyePrakrtyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.164", text = "इनण्यनपत्ये",
    hindiExplanation = "अपत्य से भिन्न अण् परे इन्-अन्त प्रकृति से रहता है।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640164,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.144"),
), DerivationSutra {
    private val apatya = setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA)

    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha == "अण्" && state.context.requestedMeaning !in apatya &&
        it.stem.varnas.takeLast(2) == listOf(Svara.I, Vyanjana.NA) && !state.forbidden(it, "6.4.144") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.forbid(at, "6.4.144", sutra), "6.4.164 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
