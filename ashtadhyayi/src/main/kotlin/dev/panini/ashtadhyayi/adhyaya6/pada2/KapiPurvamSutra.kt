package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.173 कपि पूर्वम्: अ॒कु॒मा॒रीकः॑, सु॒वृ॒ष॒लीकः॑ (Kāśikā).
 */
object KapiPurvamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.173",
    text = "कपि पूर्वम्",
    hindiExplanation = "नञ् और सु से परे, कप् रहते, उससे पहले का स्वर उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620173,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first in setOf("अ", "अन्", "न", "नञ्", "सु") && SamasaSense.KAP in s.senses &&
            // After a short vowel 6.2.174 alone speaks; where the member has no other vowel, the end is accented (अ॒ज्ञ॒कः, 6.2.172).
            s.second.toVarnas().filterIsInstance<Svara>().let { it.getOrNull(it.size - 2) } !in setOf(Svara.A, Svara.I, Svara.U, Svara.R)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last - 1, sutra), "6.2.173: the vowel before कप् is accented (${s.first} + ${s.second}).")
    }
}
