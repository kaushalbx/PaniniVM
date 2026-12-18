package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.4.34 शास इदङ्हलोः: the upadhā आ of शास् becomes इ before अङ् or a हलादि kit/ṅit: शिष्टः, शिष्ट्वा. */
object ShasaIdangHaloh : Sutra<DerivationState, DerivationChange>(
    number = "6.4.34",
    text = "शास इदङ्हलोः",
    hindiExplanation = "अङ् अथवा हलादि कित्-ङित् परे शास् की उपधा को इकार होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640034,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != "शासुँ") return null
        if (root.varnas.getOrNull(root.varnas.lastIndex - 1) != Svara.AA) return null
        val next = context.followingAffix(root) ?: return null
        return root.takeIf { next.firstVarna is Vyanjana && context.isKngit(next.affix) }
    }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.I), sutra),
            "6.4.34 replaces the upadhā आ of शास् with इ.")
    }
}
