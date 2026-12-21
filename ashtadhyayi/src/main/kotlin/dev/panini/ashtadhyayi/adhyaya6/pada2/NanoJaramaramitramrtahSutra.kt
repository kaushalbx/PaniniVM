package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.116 नञो जरमरमित्रमृताः: अ॒जरः॑, अ॒मरः॑, अ॒मित्रः॑, अ॒मृतः॑; but अ॒श॒त्रुः (Kāśikā).
 */
object NanoJaramaramitramrtahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.116",
    text = "नञो जरमरमित्रमृताः",
    hindiExplanation = "बहुव्रीहि में नञ् के बाद जर, मर, मित्र और मृत आदि में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620116,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first in setOf("अ", "नञ्") && s.second in setOf("जर", "मर", "मित्र", "मृत")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.116: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
