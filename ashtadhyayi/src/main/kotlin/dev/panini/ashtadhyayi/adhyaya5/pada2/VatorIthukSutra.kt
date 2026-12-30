package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.2.53 वतोरिथुक्: यावतिथ, तावतिथ, एतावतिथ. */
object VatorIthukSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.2.53", text = "वतोरिथुक्",
    hindiExplanation = "वतु-प्रत्ययान्त को डट् परे इथुक् आगम होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 2, optional = false, kramaValue = 520053,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.2.48"),
), DerivationSutra {
    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { state.samjnas.any { s -> s.samjna == Samjna.PURANA } && it.isIn("यावत्", "तावत्", "एतावत्", "कियत्", "इयत्") }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.withPurana(stem, "इथुँक्", sutra), "5.2.53 gives डट् the augment इथुक् after ${stem.surface}.")
    }
}
