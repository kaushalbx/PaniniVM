package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.6 शीङो रुट्: शेरते, शेरताम्, अशेरत (Kāśikā).
 */
object ShingoRutSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.6",
    text = "शीङो रुट्",
    hindiExplanation = "शीङ् के बाद झ के स्थान पर आए अत् को रुट् आगम होता है: शेरते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710006,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun ending(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "7.1.5" !in context.appliedSutras || context.terms.none { it.sourceDhatuId == "02.0026" && it.id != "abhyasa" }) return null
        if (context.effectiveContext.rupa.lakara !in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG)) return null
        return context.terms.last().takeIf { it.upadesha == "झ" && it.varnas.take(2) == listOf(Svara.A, Vyanjana.TA) }
    }

    override fun matches(context: DerivationState) = ending(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val ending = requireNotNull(ending(context))
        return DerivationChange(context.replaceTermVarna(ending.id, 0, listOf(Vyanjana.RA, Svara.A), sutra), "7.1.6 adds रुट् to the अत् that stands for झ.")
    }
}
