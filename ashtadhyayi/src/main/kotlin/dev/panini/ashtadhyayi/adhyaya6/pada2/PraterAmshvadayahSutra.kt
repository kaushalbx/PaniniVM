package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.193 प्रतेरंश्वादयस्तत्पुरुषे: प्र॒त्यं॒शुः, प्र॒ति॒ज॒नः (Kāśikā).
 */
object PraterAmshvadayahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.193",
    text = "प्रतेरंश्वादयस्तत्पुरुषे",
    hindiExplanation = "तत्पुरुष में प्रति से परे अंशु आदि अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620193,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "प्रति" && s.second in setOf("अंशु", "जन", "राजन्", "उष्ट्र", "खेटक", "अजिर", "आर्द्रा", "श्रवण", "कृत्तिका", "अर्ध", "पुर")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.193: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
