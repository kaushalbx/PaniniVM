package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.119 आद्युदात्तं द्व्यच् छन्दसि: सु॒रथाः॑, स्वश्वः॑; but सु॒बा॒हुः (Kāśikā).
 */
object AdyudattamDvyacChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.119",
    text = "आद्युदात्तं द्व्यच् छन्दसि",
    hindiExplanation = "वेद में सु से परे आद्युदात्त दो स्वर वाला उत्तरपद आद्युदात्त ही रहता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620119,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first == "सु" && SamasaSense.CHANDASI in s.senses && s.secondVowels == 2 && s.uttaradi in s.secondAccents

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.119: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
