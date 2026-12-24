package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya8.pada2.isNah
import dev.panini.ashtadhyayi.adhyaya8.pada2.daIsInitial
import dev.panini.ashtadhyayi.adhyaya8.pada2.kvibantaHa
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.31 हो ढः: a root's final ह् becomes ढ् before झल् or at the end of the pada: लेढि, लीढः, अलेट्. 8.2.32 (दादि
 * roots: दोग्धि) and 8.2.34 नहो धः are its exceptions; for द्रुह्, मुह्, ष्णुह्, ष्णिह् 8.2.33 makes घ् an alternative,
 * and ढ् is the form given here. The आह of 3.4.84 takes थ् instead (8.2.35).
 */
object HoDhahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.31",
    text = "हो ढः",
    hindiExplanation = "झल् परे अथवा पदान्त में हकार को ढकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820031,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // मधुलिट्, पर्णघुट्; the roots in द् take 8.2.32 and नह् 8.2.34.
        context.kvibantaHa()?.let { return !it.daIsInitial() && !it.isNah() }
        val root = context.verbalRoot() ?: return false
        if (root.varnas.lastOrNull() != Vyanjana.HA || root.varnas.firstOrNull() == Vyanjana.DA) return false
        if (root.upadesha == "आह") return false // 8.2.35 आहस्थः
        if (root.varnas.size >= 3 && root.varnas[0] == Vyanjana.NA && root.varnas[1] in setOf(Svara.A, Svara.AA) && root.varnas.size == 3) return false // नह्
        val next = context.terms.drop(context.terms.indexOf(root) + 1).flatMap { it.varnas }.firstOrNull()
        return next == null || (next is Vyanjana && Ashtadhyayi.pratyaharaEngine.contains(
            Pratyahara.JHAL, next))
    }

    // 8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: for these four roots घ् is the other option (Kāśikā: द्रोग्धा/द्रोढा, मुग्धः/मूढः).
    override val hasAlternatives = true

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = state.kvibantaHa() ?: requireNotNull(state.verbalRoot())
        val dha = DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.DDHA), sutra),
            "8.2.31 replaces the root's final ह् with ढ् before झल् or at the end of the pada.")
        val upadesha = root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha !in setOf("द्रुहँ", "मुहँ", "ष्णुहँ", "ष्णिहँ")) return listOf(dha)
        return listOf(dha, DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.GHA), "8.2.33"),
            "8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: the final ह् of this root becomes घ् (the other option)."))
    }
}
