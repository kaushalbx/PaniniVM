package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.3.36 क्यङ्मानिनोश्च: before क्यङ् too, and before मानिन्: एनी, एतायते; श्येनी, श्येतायते; दर्शनीयमानी, who thinks her beautiful. */
object KyangmaninoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.36", text = "क्यङ्मानिनोश्च",
    hindiExplanation = "क्यङ् और मानिन् परे भी भाषितपुंस्क स्त्रीलिङ्ग शब्द पुंवत् होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = 630036,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.25"),
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? {
        val affix = context.terms.lastOrNull()?.takeIf { it.upadesha == "क्यङ्" && !it.itProcessingPending } ?: return null
        val stem = context.terms.dropLast(1).singleOrNull { it.kind == TermKind.PRATIPADIKA } ?: return null
        return stem.takeIf { affix.id != it.id && (context.says(DerivationalEnvironment.STRYANTA) || it.surface in setOf("एनी", "श्येनी")) && inMasculine(it.varnas) != it.varnas && staysFeminine(it, context) == null }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, inMasculine(stem.varnas), emptyMap(), sutra), "6.3.36 puts ${stem.surface} as in the masculine.")
    }
}
