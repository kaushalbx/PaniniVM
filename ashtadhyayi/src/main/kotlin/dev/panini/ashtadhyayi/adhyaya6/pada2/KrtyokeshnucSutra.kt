package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.160 कृत्योकेष्णुच्चार्वादयश्च: अ॒क॒र्त॒व्यम्, अ॒ना॒गा॒मु॒कम्, अ॒चा॒रुः (Kāśikā).
 */
object KrtyokeshnucSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.160",
    text = "कृत्योकेष्णुच्चार्वादयश्च",
    hindiExplanation = "नञ् से परे कृत्य, उक और इष्णुच् प्रत्यय वाले तथा चारु आदि अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620160,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.type == dev.panini.core.SamasaType.NAN_TATPURUSA && (SamasaSense.KRTYOKESHNUC in s.senses || s.second in setOf("चारु", "साधु", "यौधिक", "अनङ्गमेजय", "वदान्य"))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.160: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
