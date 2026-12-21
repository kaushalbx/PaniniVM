package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.100 अदः सर्वेषाम्: आदत्, आदः, but अत्ति, अत्सि (Kāśikā).
 */
object AdahSarveshamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.100",
    text = "अदः सर्वेषाम्",
    hindiExplanation = "अद् के बाद अपृक्त सार्वधातुक को अट् आगम होता है: आदत्, आदः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730100,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun ending(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "2.4.72" !in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LANG) return null
        val index = context.terms.indexOfFirst { it.sourceDhatuId == "02.0001" }
        val ending = context.terms.getOrNull(index + 1)?.takeIf { index >= 0 && index + 1 == context.terms.lastIndex && !it.itProcessingPending } ?: return null
        return ending.takeIf { it.sourceTingAffix in setOf(TingAffix.TIP, TingAffix.SIP) && it.varnas.size == 1 }
    }

    override fun matches(context: DerivationState) = ending(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val ending = requireNotNull(ending(context))
        return DerivationChange(context.replaceTermVarna(ending.id, 0, listOf(Svara.A, ending.varnas.first()), sutra), "7.3.100 adds अट् to the ending of one consonant.")
    }
}
