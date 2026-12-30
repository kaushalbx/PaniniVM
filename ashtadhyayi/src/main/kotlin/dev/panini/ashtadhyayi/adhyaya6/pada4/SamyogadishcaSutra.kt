package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.166 संयोगादिश्च: शाङ्खिनः, माद्रिणः, वाज्रिणः. */
object SamyogadishcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.166", text = "संयोगादिश्च",
    hindiExplanation = "संयोग के बाद का इन् अण् परे प्रकृति से रहता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640166,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.144"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha == "अण्" && !state.forbidden(it, "6.4.144") && it.stem.varnas.takeLast(2) == listOf(Svara.I, Vyanjana.NA) && it.stem.varnas.getOrNull(it.stem.varnas.size - 3) is Vyanjana && it.stem.varnas.getOrNull(it.stem.varnas.size - 4) is Vyanjana }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.forbid(requireNotNull(target(context)), "6.4.144", sutra), "6.4.166 keeps the stem as it is before अण्.")
}
