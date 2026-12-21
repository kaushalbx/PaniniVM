package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.77 ईशः से: ईशिषे, ईशिष्व. The Kāśikā on 7.2.78 wants it before ध्वे too: ईशिध्वे, ईशिध्वम् (लोट्, not लङ्).
 */
object IshahSeSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.77",
    text = "ईशः से",
    hindiExplanation = "ईश् से परे से और स्व को इट् होता है: ईशिषे, ईशिष्व।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720077,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun affix(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "2.4.72" !in context.appliedSutras || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        if (context.effectiveContext.rupa.lakara !in setOf(Lakara.LAT, Lakara.LOT)) return null
        val affix = context.terms.last().takeIf { it.sourceTingAffix != null && !it.itProcessingPending } ?: return null
        val root = context.terms.getOrNull(context.terms.lastIndex - 1)?.takeIf { it.sourceDhatuId == "02.0010" } ?: return null
        return affix.takeIf { root.varnas.isNotEmpty() && it.varnas in setOf("से".toVarnas(), "स्व".toVarnas(), "ध्वे".toVarnas(), "ध्वम्".toVarnas()) }
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(affix(context))
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Svara.I, affix.varnas.first()), sutra), "7.2.77 adds इट् to the ending.")
    }
}
