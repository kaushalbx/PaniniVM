package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.28 इट ईटि: सिच् drops between इट् and ईट्: अपठ्+इ+स्+ईत् → अपठ्+इ+ईत्. The vārttika सिज्लोप एकादेशे सिद्धो
 * वाच्यः lets 6.1.101 then see the two इ vowels together: अपठीत्.
 */
object ItaItiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.28",
    text = "इट ईटि",
    hindiExplanation = "इट् से परे सकार का ईट् परे होने पर लोप होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820028,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val index = context.liveSicIndex()
        if (index <= 0 || index == context.terms.lastIndex) return false
        if (context.angaWorkPending()) return false
        val before = context.terms[index - 1]
        val after = context.terms[index + 1]
        // After श्वि the इट् has joined the root by 6.1.78: अश्वयीत्.
        return (before.id == "it-agama" || before.varnas.lastOrNull() == Svara.I && context.droppedTerms.any { it.id == "it-agama" }) && after.varnas.firstOrNull() == Svara.II &&
            "7.3.96" in context.appliedSutras
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sic = context.terms[context.liveSicIndex()]
        return DerivationChange(context.removeTerm(sic.id, sutra),
            "8.2.28 drops सिच् between इट् and ईट्.")
    }
}
