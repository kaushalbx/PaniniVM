package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.3.35 तसिलादिष्वाकृत्वसुचः: before त्र, तस्, तर, तम, चर, जातीय, कल्प, देश्य, देशीय, रूप, पाश and तिल् a feminine with a masculine of its own is as in the masculine: पटुतरा, दर्शनीयतमा; and, by the vārttikas, before शस्, त्व, तल् and the ending of a भ stem other than ढ.
 *
 * Vārttikas: `BhasyadheTaddhiteVartika`, `ThakchasoshCaVartika`.
 */
object TasiladishvakrtvasucahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.35", text = "तसिलादिष्वाकृत्वसुचः",
    hindiExplanation = "तसिल् से कृत्वसुच् से पहले तक के प्रत्ययों में भाषितपुंस्क स्त्रीलिङ्ग शब्द पुंवत् होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = 630035,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148", "6.1.77", "6.3.43"),
), DerivationSutra {
    private val affixes = setOf("त्रल्", "तसिल्", "तरप्", "तमप्", "चरट्", "जातीयर्", "कल्पप्", "देश्य", "देशीयर्", "रूपप्", "पाशप्", "थमु", "थाल्", "तिल्", "तातिल्", "त्व", "तल्")

    private fun stem(context: DerivationState): DerivationTerm? {
        if (!context.says(DerivationalEnvironment.STRYANTA)) return null
        val (stem, affix) = context.newTaddhita() ?: return null
        return stem.takeIf { affix.upadesha in affixes && !affix.itProcessingPending && inMasculine(it.varnas) != it.varnas }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, inMasculine(stem.varnas), emptyMap(), sutra), "6.3.35 puts ${stem.surface} as in the masculine.")
    }
}
