package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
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

    /** Before these 6.3.43–6.3.45 speak of a feminine in ई or ऊ first: ब्राह्मणितरा, पट्वितरा, स्त्रितरा. */
    private val gha = setOf("तरप्", "तमप्", "रूपप्", "कल्पप्")

    /** 6.3.42 पुंवत् कर्मधारयजातीयदेशीयेषु: before these two none of 6.3.37–6.3.41 holds (पाचकजातीया). */
    private val always = setOf("जातीयर्", "देशीयर्")

    private fun stem(context: DerivationState): DerivationTerm? {
        if (!context.says(DerivationalEnvironment.STRYANTA)) return null
        val (stem, affix) = context.newTaddhita() ?: return null
        return stem.takeIf { affix.upadesha in affixes && (affix.upadesha in always || affix.upadesha in gha && beforeGha(it.varnas) != null || staysFeminine(it, context) == null) && !affix.itProcessingPending && (inMasculine(it.varnas) != it.varnas || affix.upadesha in gha && beforeGha(it.varnas) != null) && sutra !in context.appliedSutras }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = requireNotNull(stem(state))
        val forms = beforeGha(stem.varnas)?.takeIf { requireNotNull(state.newTaddhita()).second.upadesha in gha } ?: return listOf(masculine(state, stem))
        return forms.map { (sounds, rule) -> DerivationChange(
            (if (sounds == stem.varnas) state else state.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, sounds, emptyMap(), rule)).retaining(sutra), "$rule gives ${sounds.toDevanagari()} for ${stem.surface}.") }
    }

    override fun apply(context: DerivationState) = applyAll(context).first()

    private fun masculine(context: DerivationState, stem: DerivationTerm) =
        DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, inMasculine(stem.varnas), emptyMap(), sutra), "6.3.35 puts ${stem.surface} as in the masculine.")
}
