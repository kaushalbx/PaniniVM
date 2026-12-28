package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.151 आपत्यस्य च तद्धितेऽनाति: the य् of a descent affix after a consonant goes before a taddhita that does not begin with आ: गार्गीय, गार्गक; but गार्ग्यायण. The stem says which affix it ends in. */
object ApatyasyaCaTaddhiteSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.151", text = "आपत्यस्य च तद्धितेऽनाति",
    hindiExplanation = "हल् के बाद अपत्य-प्रत्यय के यकार का लोप होता है, आकारादि से भिन्न तद्धित परे।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640151,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.148"),
), DerivationSutra {
    private val descent = setOf("यञ्", "ण्य", "ञ्य", "ण्यत्")

    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf {
        val sounds = it.stem.varnas
        it.stem.sourceSuffixUpadeshas.any(descent::contains) && sounds.takeLast(2) == listOf(Vyanjana.YA, Svara.A) &&
            sounds.getOrNull(sounds.size - 3) is Vyanjana && it.affix.varnas.firstOrNull() != Svara.AA }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(at.stem.id, at.stem.varnas.size - 2, 1, sutra), "6.4.151 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
