package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.146 संज्ञायामनाचितादीनाम्: सं॒भू॒तो रामायणः, ध॒नु॒ष्खा॒ता नदी; but दे॒वपा॑लितः by 6.2.148 (Kāśikā).
 */
object SamjnayamAnacitadinamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.146",
    text = "संज्ञायामनाचितादीनाम्",
    hindiExplanation = "संज्ञा में गति, कारक या उपपद से परे क्तान्त अन्तोदात्त होता है, आचित आदि को छोड़कर।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620146,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    /** The gaṇa as the Kāśikā gives it. */
    internal val gana = setOf(
        "आ" to "चित", "परि" to "आचित", "आ" to "स्थापित", "परि" to "गृहीत",
        "निस्" to "उक्त", "निर्" to "उक्त", "प्रति" to "पन्न", "प्र" to "श्लिष्ट",
        "उप" to "हत", "उप" to "स्थित", "सम्" to "हिता",
    )

    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.SAMJNA in s.senses && SamasaSense.KTANTA in s.senses && !(s.first to s.second in gana) && (s.purvapada == "AVYAYA" || !(SamasaSense.ASHIS in s.senses) && s.second !in setOf("दत्त", "श्रुत"))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.146: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
