package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.121 कूलतीरतूलमूलशालाक्षसममव्ययीभावे: उ॒प॒कूल॑म्, उ॒प॒मूल॑म्; but उ॒प॒कु॒म्भम् (Kāśikā).
 */
object KulatiratulaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.121",
    text = "कूलतीरतूलमूलशालाक्षसममव्ययीभावे",
    hindiExplanation = "अव्ययीभाव में कूल, तीर, तूल, मूल, शाला, अक्ष और सम आदि में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620121,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.avyayibhava && s.second in setOf("कूल", "तीर", "तूल", "मूल", "शाल", "शाला", "अक्ष", "सम")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.121: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
