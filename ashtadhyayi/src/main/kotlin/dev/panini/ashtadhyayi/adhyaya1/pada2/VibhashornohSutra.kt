package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 1.2.3 विभाषोर्णोः: after ऊर्णु an affix with इट् is optionally ṅit: प्रोर्णुविता or प्रोर्णविता (Kāśikā), ऊर्णुनुविथ or ऊर्णुनविथ.
 */
object VibhashornohSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.3",
    text = "विभाषोर्णोः",
    hindiExplanation = "ऊर्णु से परे इडादि प्रत्यय विकल्प से ङित् होता है: ऊर्णुविता, ऊर्णविता।",
    type = SutraType.VIBHASHA,
    chapter = 1,
    pada = 2,
    optional = true,
    kramaValue = 120003,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun affix(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "02.0034" }
        if (index < 0 || context.terms.getOrNull(index + 1)?.id != "it-agama") return null
        // A tiṅ ending still to be parted from the root by तास् or स्य, or replaced by थल् and the like, is not yet that affix.
        val settled = context.terms.getOrNull(index + 2)?.upadesha == "सन्" || context.effectiveContext.rupa.lakara != Lakara.LIT || "3.4.82" in context.appliedSutras || "3.4.79" in context.appliedSutras || "3.4.80" in context.appliedSutras
        return context.terms.getOrNull(index + 2)?.takeIf { settled && (it.sourceTingAffix == null || context.effectiveContext.rupa.lakara == Lakara.LIT) && !it.itProcessingPending && it.kind == TermKind.PRATYAYA &&
            Lakara.entries.none { lakara -> lakara.upadesha == it.upadesha } && ItMarker.NGIT !in it.itMarkerEffects }
    }

    internal fun makesNgit(affix: DerivationTerm) = sutra in affix.establishedBySutras

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(affix(context))
        return DerivationChange(context.replaceTerm(affix.id, affix.copy(establishedBySutras = affix.establishedBySutras + sutra)), "1.2.3 makes the affix ṅit after ऊर्णु.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "1.2.3 declined: the affix is not ṅit.", applied = false))
}
