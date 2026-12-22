package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.hasCurrentAffix
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.79: सन्यतः.
 * Replaces short 'a' in the reduplicated syllable (abhyāsa) with 'i' before the desiderative 'सन्' suffix.
 */
object SanyAtaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.79",
    text = "सन्यतः",
    hindiExplanation = "सन् परे होने पर अभ्यास के अकार का इकार होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740079,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val isSan = context.terms.any { it.hasCurrentAffix(SanadiAffix.SAN) }
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return false
        // An abhyāsa of two vowels is first cut to one by 7.4.60: जिजागीर्षति.
        if (abhyasa.varnas.count { it is Svara } > 1 && HaladisSeshahSutra.matches(context)) return false
        return isSan && abhyasa.varnas.lastOrNull() == Svara.A
    }

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        val result = if (abhyasa.varnas.takeLast(2).let { it == listOf(Svara.A, Svara.A) || it == listOf(Svara.AA, Svara.A) })
            // च·अ, what 7.4.60 leaves of चकास्, is one अ (6.1.97) before it changes: चिचकासिषति.
            context.replaceTermVarnaRange(abhyasa.id, abhyasa.varnas.lastIndex - 1, 2, listOf(Svara.I), emptyMap(), sutra)
        else context.replaceTermVarna(abhyasa.id, abhyasa.varnas.lastIndex, listOf(Svara.I), sutra)
        return DerivationChange(
            state = result,
            explanation = "7.4.79 replaces short 'a' with 'i' in abhyāsa (${abhyasa.surface} → ${result.terms.first { it.id == abhyasa.id }.surface})."
        )
    }
}
