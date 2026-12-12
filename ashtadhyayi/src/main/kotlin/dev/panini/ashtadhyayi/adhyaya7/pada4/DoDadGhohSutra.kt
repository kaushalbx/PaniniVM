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
import dev.panini.sutra.SutraType

/**
 * 7.4.46 दो दद् घोः (with 7.4.40 ति किति): the घु root दा becomes दद् before a त-initial kit affix:
 * दा + क्त → दत्त, दा + क्त्वा → दत्त्वा. दद् is anekāl, so it replaces the whole root (1.1.55).
 * Only the दा-form घु roots (1.1.20); दो takes 7.4.40 (दित) and धा takes 7.4.42 (हित).
 * The Kāśikā reads the substitute as त-final (दत्), so 8.2.42 निष्ठानत्व does not reach it: दत्त, not दन्न.
 * After a vowel-final upasarga 7.4.47 अच उपसर्गात्तः applies instead, so this rule stands aside there.
 */
object DoDadGhohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.46",
    text = "दो दद् घोः",
    hindiExplanation = "घुसंज्ञक दा धातु के स्थान पर तकारादि कित् प्रत्यय परे दद् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740046,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {
    private val daGhu = setOf("डुदाञ्", "दाण्", "देङ्")

    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst {
            it.kind == TermKind.DHATU && it.id != "abhyasa" && (it.sourceDhatuId?.let { id -> dev.panini.dhatupatha.DhatuPatha.find(id)?.upadesha } ?: it.upadesha) in daGhu &&
                it.varnas == listOf(Vyanjana.DA, Svara.AA)
        }
        if (index < 0) return null
        val prior = context.terms.getOrNull(index - 1)
        if (prior != null && dev.panini.derivation.SamjnaAssignment(prior.id, dev.panini.shiksha.Samjna.UPASARGA) in context.samjnas && prior.varnas.lastOrNull() is Svara) return null
        val next = context.terms.getOrNull(index + 1) ?: return null
        if (next.itProcessingPending || !next.hasEffectiveMarker(ItMarker.KIT)) return null
        if (next.varnas.firstOrNull() != Vyanjana.TA) return null
        return context.terms[index]
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, 2, listOf(Vyanjana.DA, Svara.A, Vyanjana.TA),
                mapOf(0 to 0, 1 to 1), sutra),
            "7.4.46 replaces the घु root दा with दत् (read त-final) before the त-initial kit affix.",
        )
    }
}

/** The दा-form घु root right after a vowel-final upasarga, before a त-initial kit affix (7.4.47's context). */
internal fun acUpasargatDaRoot(context: DerivationState): DerivationTerm? {
    val index = context.terms.indexOfFirst {
        it.kind == TermKind.DHATU && it.id != "abhyasa" &&
            (it.sourceDhatuId?.let { id -> dev.panini.dhatupatha.DhatuPatha.find(id)?.upadesha } ?: it.upadesha) in
            setOf("डुदाञ्", "दाण्", "देङ्") && it.varnas == listOf(Vyanjana.DA, Svara.AA)
    }
    if (index < 1) return null
    val prior = context.terms[index - 1]
    if (dev.panini.derivation.SamjnaAssignment(prior.id, dev.panini.shiksha.Samjna.UPASARGA) !in context.samjnas) return null
    if (prior.varnas.lastOrNull() !is Svara) return null
    val next = context.terms.getOrNull(index + 1) ?: return null
    if (next.itProcessingPending || !next.hasEffectiveMarker(ItMarker.KIT)) return null
    if (next.varnas.firstOrNull() != Vyanjana.TA) return null
    return context.terms[index]
}

/**
 * 7.4.47 अच उपसर्गात्तः: after a vowel-final upasarga the आ of the घु root दा becomes त before a त-initial kit
 * affix (7.4.46 is set aside): प्र + दा + क्त → प्र + द्त् + त → प्रत्त (8.4.55, 8.4.65), अव + दा → अवत्त.
 */
object AcaUpasargattahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.47",
    text = "अच उपसर्गात्तः",
    hindiExplanation = "अजन्त उपसर्ग से परे घुसंज्ञक दा के आकार को तकारादि कित् परे तकार आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740047,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState) = acUpasargatDaRoot(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(acUpasargatDaRoot(context))
        return DerivationChange(
            context.replaceTermVarna(root.id, 1, listOf(Vyanjana.TA), sutra),
            "7.4.47 replaces the आ of दा with त after a vowel-final upasarga.",
        )
    }
}
