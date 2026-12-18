package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** The दा-form घु root right after a vowel-final upasarga, before a त-initial kit affix (7.4.47's context). */
internal fun acUpasargatDaRoot(context: DerivationState): DerivationTerm? {
    val index = context.terms.indexOfFirst {
        it.kind == TermKind.DHATU && it.id != "abhyasa" &&
            (it.sourceDhatuId?.let { id -> DhatuPatha.find(id)?.upadesha } ?: it.upadesha) in
            setOf("डुदाञ्", "दाण्", "देङ्") && it.varnas == listOf(Vyanjana.DA, Svara.AA)
    }
    if (index < 1) return null
    val prior = context.terms[index - 1]
    if (SamjnaAssignment(prior.id, Samjna.UPASARGA) !in context.samjnas) return null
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
    stage = SutraStage.ANGAKARYA,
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
