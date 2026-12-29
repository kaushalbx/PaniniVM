package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.14 मात्रोपज्ञोपक्रमच्छाये नपुंसके: भि॒क्षामा॑त्रम्, पा॒णि॒नोप॑ज्ञम् (Kāśikā).
 */
object MatropajnopakramacchayeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.14",
    text = "मात्रोपज्ञोपक्रमच्छाये नपुंसके",
    hindiExplanation = "नपुंसक तत्पुरुष में मात्र, उपज्ञा, उपक्रम और छाया से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620014,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second in setOf("मात्र", "उपज्ञा", "उपक्रम", "छाया") && SamasaSense.NAPUMSAKA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.14: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
