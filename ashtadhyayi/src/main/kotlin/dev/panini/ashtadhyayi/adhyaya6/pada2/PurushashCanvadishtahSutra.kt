package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.190 पुरुषश्चान्वादिष्टः: अ॒नु॒पु॒रु॒षः; but अनु॑पुरुषः (Kāśikā).
 */
object PurushashCanvadishtahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.190",
    text = "पुरुषश्चान्वादिष्टः",
    hindiExplanation = "अनु से परे, पीछे जोड़कर कहे गये अर्थ में, पुरुष अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620190,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "अनु" && s.second == "पुरुष" && SamasaSense.ANVADISHTA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.190: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
