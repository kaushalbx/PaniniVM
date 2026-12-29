package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.148 कारकाद्दत्तश्रुतयोरेवाशिषि: दे॒व॒द॒त्तः, may the gods give him, वि॒ष्णु॒श्रु॒तः (Kāśikā).
 */
object KarakadDattashrutayorSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.148",
    text = "कारकाद्दत्तश्रुतयोरेवाशिषि",
    hindiExplanation = "आशीर्वाद से बने नाम में कारक से परे दत्त और श्रुत ही अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620148,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.SAMJNA in s.senses && SamasaSense.KTANTA in s.senses && s.second in setOf("दत्त", "श्रुत") && (SamasaSense.ASHIS in s.senses || s.purvapada == "AVYAYA")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.148: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
