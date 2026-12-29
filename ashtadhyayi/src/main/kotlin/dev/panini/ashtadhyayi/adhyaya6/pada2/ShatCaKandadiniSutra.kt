package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.135 षट् च काण्डादीनि: द॒र्भ॒काण्ड॑म्, न॒दी॒कूल॑म्; but रा॒ज॒सू॒दः (Kāśikā).
 */
object ShatCaKandadiniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.135",
    text = "षट् च काण्डादीनि",
    hindiExplanation = "अप्राणिवाची षष्ठ्यन्त से परे काण्ड, चीर, पलल, सूप, शाक और कूल आद्युदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620135,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.APRANI_SHASHTHI in s.senses && s.second in setOf("काण्ड", "चीर", "पलल", "सूप", "शाक", "कूल")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.135: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
