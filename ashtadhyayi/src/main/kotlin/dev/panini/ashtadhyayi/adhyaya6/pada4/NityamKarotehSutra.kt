package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.108: नित्यं करोतेः. The u of kṛ + u is always lost before m or v: kurvaḥ, kurmaḥ. */
object NityamKarotehSutra : Sutra<DerivationState, DerivationChange>(
    "6.4.108",
    "नित्यं करोतेः",
    "करोति के उकार का मकार और वकार आदि प्रत्यय परे रहते नित्य लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640108,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun u(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.PRATYAYA && it.upadesha == "उ" && it.varnas == listOf(Svara.U) }
    override fun matches(context: DerivationState): Boolean {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        val suffix = u(context) ?: return false
        val next = context.terms.drop(context.terms.indexOf(suffix) + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return false
        return (root.varnas == listOf(Vyanjana.KA, Svara.U, Vyanjana.RA) || root.varnas == listOf(Vyanjana.KA, Svara.A, Vyanjana.RA)) &&
            // 6.4.109 ये च: and before the य् of यासुट्: कुर्यात्.
            ((next.id == "yasut" && next.varnas.first() == Vyanjana.YA && !next.itProcessingPending) ||
                // In लिङ् only the यासुट् is there to drop it: कुर्यात्, but कुर्वीवहि.
                context.effectiveContext.rupa.lakara != dev.panini.core.Lakara.LING && next.varnas.first() in setOf(Vyanjana.MA, Vyanjana.VA) && isKngitSarvadhatuka(context, suffix))
    }
    override fun apply(context: DerivationState): DerivationChange {
        val suffix = requireNotNull(u(context))
        return DerivationChange(context.deleteTermVarnas(suffix.id, 0, 1, sutra), "6.4.108 drops the u of kṛ + u before m or v.")
    }
}
