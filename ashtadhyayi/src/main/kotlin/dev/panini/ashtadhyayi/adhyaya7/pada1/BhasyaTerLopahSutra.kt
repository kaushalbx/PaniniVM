package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.88: पथिन्, मथिन् and ऋभुक्षिन् lose their last vowel and what follows it when they are भ: पथः, पथा, ऋभुक्षे.
 */
object BhasyaTerLopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.88",
    text = "भस्य टेर्लोपः",
    hindiExplanation = "भसंज्ञक पथिन्, मथिन् और ऋभुक्षिन् की टि का लोप होता है: पथः, पथा।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710088,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return stem.upadesha in pathyadi && stem.varnas.takeLast(2) == listOf(Svara.I, Vyanjana.NA) && isWeakVowelSup(sup)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.deleteTermVarnas(stem.id, stem.varnas.size - 2, 2, sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.1.88 drops the टि (इन्) of ${stem.upadesha}, which is भ here.")
    }
}
