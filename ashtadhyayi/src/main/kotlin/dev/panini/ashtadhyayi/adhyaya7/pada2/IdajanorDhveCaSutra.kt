package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.78 ईडजनोर्ध्वे च: ईडिषे, ईडिष्व, ईडिध्वे, ईडिध्वम् (Kāśikā). Not in लङ्. जन् has it in the Veda, once 2.4.73 has taken its श्यन्: जनिषे,
 * जनिष्व, जनिध्वे, जनिध्वम्; its अ stays (6.4.98).
 */
object IdajanorDhveCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.78",
    text = "ईडजनोर्ध्वे च",
    hindiExplanation = "ईड् और (वेद में) जन् से परे से, स्व और ध्वे को इट् होता है: ईडिषे, ईडिध्वे।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720078,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun affix(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.appliedSutras.none { it == "2.4.72" || it == "2.4.73" } || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        if (context.effectiveContext.rupa.lakara !in setOf(Lakara.LAT, Lakara.LOT)) return null
        val affix = context.terms.last().takeIf { it.sourceTingAffix != null && !it.itProcessingPending } ?: return null
        val root = context.terms.getOrNull(context.terms.lastIndex - 1)?.takeIf { it.sourceDhatuId == "02.0009" || it.sourceDhatuId == "04.0044" && "2.4.73" in context.appliedSutras } ?: return null
        return affix.takeIf { root.varnas.isNotEmpty() && it.varnas in setOf("से".toVarnas(), "स्व".toVarnas(), "ध्वे".toVarnas(), "ध्वम्".toVarnas()) }
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(affix(context))
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Svara.I, affix.varnas.first()), sutra), "7.2.78 adds इट् to the ending.")
    }
}
