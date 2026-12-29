package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.85: आ for the last sound of पथिन्, मथिन् and ऋभुक्षिन् before सु, in address too: पन्थाः, मन्थाः, ऋभुक्षाः.
 */
object PathimathyrbhuksamAtSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.85",
    text = "पथिमथ्यृभुक्षामात्",
    hindiExplanation = "सु परे पथिन्, मथिन् और ऋभुक्षिन् के अन्त्य को आ आदेश होता है: पन्थाः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710085,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.1.68", "6.4.8", "8.2.7"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        // After 7.1.86 has put अ for the इ, so that the two vowels join by 6.1.101.
        return stem.upadesha in pathyadi && stem.varnas.takeLast(2) == listOf(Svara.A, Vyanjana.NA) && sup.sourceSupAffix == SupAffix.SU && context.isStrongSup(sup)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        val changed = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.AA), sutra)
        val current = changed.terms.single { it.id == stem.id }
        return DerivationChange(changed.replaceTerm(stem.id, current.copy(pendingBaseComposition = PendingBaseComposition(current.varnas.lastIndex - 1, current.varnas.takeLast(2), sutra)))
            .copy(stage = DerivationStage.ANGAKARYA), "7.1.85 puts आ for the न् of ${stem.upadesha} before सु.")
    }
}
