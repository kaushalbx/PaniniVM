package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.125 आदिश्चिहणादीनाम्: चिह॑णकन्थम्, मड॑रकन्थम् (Kāśikā).
 */
object AdishCihanadinamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.125",
    text = "आदिश्चिहणादीनाम्",
    hindiExplanation = "नपुंसक कन्थान्त तत्पुरुष में चिहण आदि का आदि उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620125,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "कन्था" && SamasaSense.NAPUMSAKA in s.senses && s.first in setOf("चिहण", "मडर", "मडुर", "मड्डर", "वैतुल", "पटत्क", "चैत्तालिकर्ण", "चैत्तालिकर्णि", "कुक्कुट", "चिक्कण", "चित्कण")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.125: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
