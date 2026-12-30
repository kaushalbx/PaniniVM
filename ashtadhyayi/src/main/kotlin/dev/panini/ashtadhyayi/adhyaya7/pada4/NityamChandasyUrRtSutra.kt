package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.8 नित्यं छन्दसि: in the Veda the ऋ of 7.4.7 is no option: अवीवृधत्. */
object NityamChandasyUrRtSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.8", text = "नित्यं छन्दसि",
    hindiExplanation = "वेद में णि चङ् परे उपधा के ऋवर्ण को नित्य ऋ होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740008,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun binds(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS)

    fun keep(change: DerivationChange) = change.copy(state = change.state.retaining(sutra), explanation = "7.4.8 keeps the root's vowel as ऋ always in the Veda.")

    /** 7.4.7 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.4.8 acts through 7.4.7.")
}
