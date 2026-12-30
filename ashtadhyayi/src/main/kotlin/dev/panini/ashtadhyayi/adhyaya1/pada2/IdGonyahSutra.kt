package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.50 इद्गोण्याः: गोणी has इ in place of that elision: पञ्चगोणि. */
object IdGonyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.50", text = "इद्गोण्याः",
    hindiExplanation = "तद्धित का लुक् होने पर गोणी के ई को इ होता है।",
    type = SutraType.APAVADA, chapter = 1, pada = 2, optional = false, kramaValue = 120050,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("1.2.49"),
), DerivationSutra {
    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { stem -> stem.kind == TermKind.PRATIPADIKA && state.appliedSutras.any { it in TaddhitaLuk.byLuk } &&
        state.context.rupa.vibhakti == null && stem.endsWith("गोणी") }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { DerivationChange(context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.I), sutra), "1.2.50 gives ${it.surface} इ.") }
}
