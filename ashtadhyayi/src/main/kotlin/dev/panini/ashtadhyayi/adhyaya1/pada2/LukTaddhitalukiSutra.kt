package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.49 लुक् तद्धितलुकि: when a taddhita has gone by लुक्, the feminine affix of the stem goes too: आमलक, the fruit of the आमलकी. */
object LukTaddhitalukiSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.49", text = "लुक् तद्धितलुकि",
    hindiExplanation = "तद्धित का लुक् होने पर उपसर्जन स्त्रीप्रत्यय का भी लुक् होता है।",
    type = SutraType.NITYA, chapter = 1, pada = 2, optional = false, kramaValue = 120049,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { stem -> stem.kind == TermKind.PRATIPADIKA && state.appliedSutras.any { it in TaddhitaLuk.byLuk } &&
        state.context.rupa.vibhakti == null && stem.sourceSuffixUpadeshas.any(striAffixes::contains) && shortened.containsKey(stem.varnas.lastOrNull()) }

    /** The stem as it was before the affix: 6.4.148 had dropped its अ before ई. */
    private val shortened = mapOf<Varna?, Varna>(Svara.AA to Svara.A, Svara.II to Svara.A, Svara.UU to Svara.U)

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { DerivationChange(context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(shortened.getValue(it.varnas.last())), sutra),
        "1.2.49 takes the feminine affix from ${it.surface}.") }
}
