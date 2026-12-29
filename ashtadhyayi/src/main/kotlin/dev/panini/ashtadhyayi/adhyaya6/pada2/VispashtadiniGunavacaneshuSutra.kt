package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.24 विस्पष्टादीनि गुणवचनेषु: विस्प॑ष्टकटुकम्, विचि॑त्रलवणम् (Kāśikā).
 */
object VispashtadiniGunavacaneshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.24",
    text = "विस्पष्टादीनि गुणवचनेषु",
    hindiExplanation = "गुणवाची पद से पहले विस्पष्ट आदि अपना स्वर रखते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620024,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.GUNAVACANA in s.senses && s.first in setOf("विस्पष्ट", "विचित्र", "व्यक्त", "संपन्न", "पटु", "पण्डित", "कुशल", "चपल", "निपुण")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.24: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
