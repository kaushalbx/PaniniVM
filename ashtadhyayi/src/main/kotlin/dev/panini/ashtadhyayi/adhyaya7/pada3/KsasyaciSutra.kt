package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.72 क्सस्याचि: अधुक्षाताम्, अधुक्षाथाम्, अधुक्षि, and with झ become अन्त (7.1.3) अधुक्षन्त.
 */
object KsasyaciSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.72",
    text = "क्सस्याचि",
    hindiExplanation = "अजादि प्रत्यय परे क्स के अकार का लोप होता है: अधुक्षाताम्, अधुक्षि।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730072,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun ksa(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "क्स" && it.varnas.lastOrNull() == Svara.A && !it.itProcessingPending }
        return context.terms.getOrNull(index)?.takeIf { context.terms.getOrNull(index + 1)?.varnas?.firstOrNull() is Svara }
    }

    override fun matches(context: DerivationState) = ksa(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val ksa = requireNotNull(ksa(context))
        return DerivationChange(context.deleteTermVarnas(ksa.id, ksa.varnas.lastIndex, 1, sutra), "7.3.72 drops the अ of क्स before a vowel.")
    }
}
