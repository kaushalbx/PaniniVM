package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.84: औ for the last sound of the noun दिव् before सु; the इ then becomes य् (6.1.77): द्यौः. The root दिव् has a marker and is not meant (अक्षद्यूः).
 */
object DivaAutSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.84",
    text = "दिव औत्",
    hindiExplanation = "सु परे दिव् के अन्त्य को औ आदेश होता है: द्यौः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710084,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.1.68", "6.1.131"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return stem.upadesha == "दिव्" && stem.sourceDhatuId == null && stem.varnas.lastOrNull() == Vyanjana.VA && sup.sourceSupAffix == SupAffix.SU && context.isStrongSup(sup)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.replaceTermVarnaRange(stem.id, stem.varnas.lastIndex - 1, 2, listOf(Vyanjana.YA, Svara.AU), emptyMap(), sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.1.84 puts औ for the व् of दिव्, and 6.1.77 turns its इ into य्.")
    }
}
