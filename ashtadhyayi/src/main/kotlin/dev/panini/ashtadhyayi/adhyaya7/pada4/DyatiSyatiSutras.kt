package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

private fun lexicalUpadesha(term: DerivationTerm) =
    term.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: term.upadesha

/** The root named by [upadeshas], ending in आ, right before a त-initial kit affix (ति किति, 7.4.40). */
private fun rootBeforeTiKit(context: DerivationState, upadeshas: Set<String>): DerivationTerm? {
    val index = context.terms.indexOfFirst {
        it.kind == TermKind.DHATU && it.id != "abhyasa" && lexicalUpadesha(it) in upadeshas && it.varnas.lastOrNull() == Svara.AA
    }
    if (index < 0) return null
    val next = context.terms.getOrNull(index + 1) ?: return null
    if (next.itProcessingPending || !next.hasEffectiveMarker(ItMarker.KIT)) return null
    if (next.varnas.firstOrNull() != Vyanjana.TA) return null
    return context.terms[index]
}

/**
 * 7.4.40 द्यतिस्यतिमास्थाम् इत् ति किति: दो, षो, मा and स्था take इ for their final (1.1.52) before a त-initial kit
 * affix: दित, सित, मित, स्थित, स्थित्वा. मा covers every मा root (मा, माङ्, मेङ्).
 */
object DyatiSyatiMasthamItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.40",
    text = "द्यतिस्यतिमास्थाम् इत् ति किति",
    hindiExplanation = "दो, षो, मा और स्था के अन्त्य को तकारादि कित् प्रत्यय परे इकार आदेश होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740040,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val roots = setOf("दो", "षो", "मा", "माङ्", "मेङ्", "ष्ठा")

    override fun matches(context: DerivationState) = rootBeforeTiKit(context, roots) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(rootBeforeTiKit(context, roots))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.I), sutra),
            "7.4.40 replaces the final आ with इ before the त-initial kit affix.")
    }
}

/** 7.4.42 दधातेर्हिः: डुधाञ् becomes हि before a त-initial kit affix: हित, हित्वा (anekāl, so the whole root, 1.1.55). */
object DadhaterHihSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.42",
    text = "दधातेर्हिः",
    hindiExplanation = "डुधाञ् धातु को तकारादि कित् प्रत्यय परे हि आदेश होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740042,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val roots = setOf("डुधाञ्")

    override fun matches(context: DerivationState) = rootBeforeTiKit(context, roots) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(rootBeforeTiKit(context, roots))
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, listOf(Vyanjana.HA, Svara.I), mapOf(1 to root.varnas.lastIndex), sutra),
            "7.4.42 replaces डुधाञ् with हि before the त-initial kit affix.")
    }
}

/** 7.4.43 जहातेश्च क्त्वि: ओँहाक् becomes हि before क्त्वा: हित्वा (anekāl, so the whole root, 1.1.55). */
object JahatesCaKtviSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.43",
    text = "जहातेश्च क्त्वि",
    hindiExplanation = "ओहाक् धातु को क्त्वा प्रत्यय परे हि आदेश होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740043,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val root = rootBeforeTiKit(context, setOf("ओँहाक्")) ?: return null
        val next = context.terms[context.terms.indexOf(root) + 1]
        return root.takeIf { next.upadesha == "क्त्वा" }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, listOf(Vyanjana.HA, Svara.I), mapOf(1 to root.varnas.lastIndex), sutra),
            "7.4.43 replaces ओहाक् with हि before क्त्वा.")
    }
}
