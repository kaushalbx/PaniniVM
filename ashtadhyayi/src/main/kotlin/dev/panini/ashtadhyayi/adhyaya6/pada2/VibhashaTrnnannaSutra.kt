package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.161 विभाषा तृन्नन्नतीक्ष्णशुचिषु: अ॒शु॒चिः, अशु॑चिः; अ॒न॒न्नम्, अन॑न्नम् (Kāśikā).
 */
object VibhashaTrnnannaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.161",
    text = "विभाषा तृन्नन्नतीक्ष्णशुचिषु",
    hindiExplanation = "नञ् से परे तृन्-प्रत्ययान्त, अन्न, तीक्ष्ण और शुचि विकल्प से अन्तोदात्त होते हैं।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620161,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.type == dev.panini.core.SamasaType.NAN_TATPURUSA && (SamasaSense.TRNNANTA in s.senses || s.second in setOf("अन्न", "तीक्ष्ण", "शुचि"))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.161: the compound is accented at its end (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.161 is optional.", applied = false))
}
