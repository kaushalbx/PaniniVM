package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.35 आहस्थः: the ह् of आह (3.4.84) becomes थ् before a झल्, in place of 8.2.31's ढ्. With 8.4.55 खरि च this
 * gives आत्थ.
 */
object AhasthahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.35", text = "आहस्थः",
    hindiExplanation = "झल् परे होने पर आह के हकार को थकार होता है, जैसे आत्थ।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820035,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.upadesha == "आह" }
        val root = context.terms.getOrNull(index) ?: return null
        if (root.varnas.lastOrNull() != Vyanjana.HA) return null
        val next = context.terms.drop(index + 1).flatMap { it.varnas }.firstOrNull() ?: return null
        return root.takeIf { next is Vyanjana && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, next) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.THA), sutra),
            "8.2.35 replaces the ह् of आह with थ् before a झल्.")
    }
}
