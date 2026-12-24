package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya8.pada2.daIsInitial
import dev.panini.ashtadhyayi.adhyaya8.pada2.kvibantaHa
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.2.32: दादेर्धातोर्घः. A द-initial root's final ह् becomes घ् before झल्: दोग्धि, दहति stays. */
object DaderDhatorGhahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.32",
    text = "दादेर्धातोर्घः",
    hindiExplanation = "दकारादि धातु के ह् को झल् परे घ् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820032,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.kvibantaHa()?.daIsInitial() == true) return true
        val root = context.verbalRoot() ?: return false
        val next = context.terms.getOrNull(context.terms.indexOf(root) + 1) ?: return false
        return root.varnas.firstOrNull() == Vyanjana.DA && root.varnas.lastOrNull() == Vyanjana.HA &&
            next.varnas.firstOrNull() in setOf(Vyanjana.TA, Vyanjana.THA, Vyanjana.SA, Vyanjana.DHA)
    }

    // 8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: द्रुह् may instead take the ढ् of 8.2.31 (द्रोग्धा, द्रोढा).
    override val hasAlternatives = true

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = state.kvibantaHa() ?: requireNotNull(state.verbalRoot())
        val gha = DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.GHA), sutra),
            "8.2.32 replaces the final ह् of a द-initial root with घ् before झल्.")
        val upadesha = root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha != "द्रुहँ") return listOf(gha)
        return listOf(gha, DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.DDHA), "8.2.33"),
            "8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: the final ह् of द्रुह् becomes ढ् (the other option)."))
    }
}
