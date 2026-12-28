package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara

/** The root before the kit यासुट् of āśīrliṅ (3.4.104), ending in आ. */
internal fun aFinalRootBeforeKitLing(context: DerivationState): DerivationTerm? {
    if (!context.effectiveContext.isAshirling) return null
    if (context.terms.none { it.id == "yasut" && it.hasEffectiveMarker(ItMarker.KIT) }) return null
    val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    return root.takeIf { it.varnas.lastOrNull() == Svara.AA && context.yasutAfter(it) != null } // not पिपास्यात्
}

internal fun upadeshaOf(root: DerivationTerm) =
    root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha

internal fun toE(context: DerivationState, root: DerivationTerm, sutra: String, why: String) = DerivationChange(
    context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.E), sutra), why)

// पा is the bhvādi पा पाने (01.1074), not the adādi पा रक्षणे; गै and सो are आ-final by 6.1.45. धेट् is घु (1.1.20).
internal val ghumasthadi = setOf("मा", "माङ्", "मेङ्", "ष्ठा", "स्थाञँ", "गै", "गाङ्", "ओँहाक्", "षो", "धेट्")

/** The roots of 6.4.66 घुमास्थागापाजहातिसाम्. */
internal fun isGhumasthadi(root: DerivationTerm, context: DerivationState) =
    SamjnaAssignment(root.id, Samjna.GHU) in context.samjnas || upadeshaOf(root) in ghumasthadi || upadeshaOf(root) in dev.panini.ashtadhyayi.adhyaya1.pada1.GhuSutra.ghuRootUpadeshas || root.sourceDhatuId in setOf("01.1074", "03.0026")
