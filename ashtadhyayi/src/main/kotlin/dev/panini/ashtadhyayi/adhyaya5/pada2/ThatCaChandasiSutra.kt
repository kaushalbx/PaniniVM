package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.2.50 थट् च छन्दसि: पञ्चथ, सप्तथ beside पञ्चम in the Veda. */
object ThatCaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.2.50", text = "थट् च छन्दसि",
    hindiExplanation = "वेद में नकारान्त संख्या के बाद डट् को थट् आगम भी होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 2, optional = true, kramaValue = 520050,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.2.48", "5.2.49"),
), DerivationSutra {
    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { state.samjnas.any { s -> s.samjna == Samjna.PURANA } && it.upadeshaVarnas.lastOrNull() == Vyanjana.NA && state.says(DerivationalEnvironment.CHANDAS) && dev.panini.sankhya.SankhyaResolver.isSankhya(it.upadesha) }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.withPurana(stem, "थट्", sutra), "5.2.50 gives डट् the augment थट् after ${stem.surface}.")
    }
}
