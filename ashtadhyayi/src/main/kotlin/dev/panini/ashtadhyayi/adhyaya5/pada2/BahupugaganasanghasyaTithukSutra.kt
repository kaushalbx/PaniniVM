package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.2.52 बहुपूगगणसंघस्य तिथुक्: बहुतिथ, पूगतिथ, गणतिथ, संघतिथ. */
object BahupugaganasanghasyaTithukSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.2.52", text = "बहुपूगगणसंघस्य तिथुक्",
    hindiExplanation = "बहु, पूग, गण, संघ को डट् परे तिथुक् आगम होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 2, optional = false, kramaValue = 520052,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.2.48"),
), DerivationSutra {
    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { state.samjnas.any { s -> s.samjna == Samjna.PURANA } && it.isIn("बहु", "पूग", "गण", "संघ") }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.withPurana(stem, "तिथुँक्", sutra), "5.2.52 gives डट् the augment तिथुक् after ${stem.surface}.")
    }
}
