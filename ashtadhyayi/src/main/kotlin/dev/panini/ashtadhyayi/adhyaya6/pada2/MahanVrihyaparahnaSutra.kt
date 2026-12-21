package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.38 महान् व्रीह्यपराह्णगृष्टीष्वासजाबालभारभारतहैलिहिलरौरवप्रवृद्धेषु: म॒हाव्री॑हिः, म॒हाभा॑रतः; but म॒ह॒द्व्री॒हिः as a genitive compound (Kāśikā).
 */
object MahanVrihyaparahnaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.38",
    text = "महान् व्रीह्यपराह्णगृष्टीष्वासजाबालभारभारतहैलिहिलरौरवप्रवृद्धेषु",
    hindiExplanation = "व्रीहि, अपराह्ण, भारत आदि से पहले महत् अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620038,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && s.first == "महत्" && s.second in setOf("व्रीहि", "अपराह्ण", "गृष्टि", "इष्वास", "जाबाल", "भार", "भारत", "हैलिहिल", "रौरव", "प्रवृद्ध")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.38: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
