package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.adhyaya7.pada3.verbalRoot
import dev.panini.ashtadhyayi.adhyaya8.pada2.isNah
import dev.panini.ashtadhyayi.adhyaya8.pada2.kvibantaHa
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.2.34 नहो धः: the final ह् of नह् becomes ध् before झल् or at the end of the pada: नद्धः, उपानत्. */
object NahoDhahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.34",
    text = "नहो धः",
    hindiExplanation = "झल् परे अथवा पदान्त में नह् धातु के हकार को धकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820034,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.kvibantaHa()?.isNah() == true) return true
        val root = context.verbalRoot() ?: return false
        // नाह् is नह् with the vṛddhi of 7.2.3: अनात्सीत्.
        if (root.varnas.size != 3 || root.varnas[0] != Vyanjana.NA || root.varnas[1] !in setOf(Svara.A, Svara.AA) || root.varnas[2] != Vyanjana.HA) return false
        val next = context.terms.drop(context.terms.indexOf(root) + 1).flatMap { it.varnas }.firstOrNull()
        return next == null || (next is Vyanjana && Ashtadhyayi.pratyaharaEngine.contains(
            Pratyahara.JHAL, next))
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.kvibantaHa() ?: requireNotNull(context.verbalRoot())
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.DHA), sutra),
            "8.2.34 replaces the final ह् of नह् with ध्.")
    }
}
