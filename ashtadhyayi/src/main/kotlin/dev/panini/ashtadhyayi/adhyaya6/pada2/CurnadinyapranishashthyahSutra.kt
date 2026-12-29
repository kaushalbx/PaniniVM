package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.134 चूर्णादीन्यप्राणिषष्ठ्याः: मु॒द्ग॒चूर्ण॑म्; but म॒त्स्य॒चू॒र्णम् (Kāśikā).
 */
object CurnadinyapranishashthyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.134",
    text = "चूर्णादीन्यप्राणिषष्ठ्याः",
    hindiExplanation = "अप्राणिवाची षष्ठ्यन्त से परे चूर्ण आदि आद्युदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620134,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.APRANI_SHASHTHI in s.senses && s.second in setOf("चूर्ण", "करिप", "करिव", "शाकिन", "शाकट", "द्राक्षा", "तूस्त", "कुन्दम", "दलप", "चमसी", "चक्कन", "चौल")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.134: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
