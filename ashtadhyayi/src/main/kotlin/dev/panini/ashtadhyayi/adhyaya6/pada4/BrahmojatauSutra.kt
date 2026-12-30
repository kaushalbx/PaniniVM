package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.171 ब्राह्मोऽजातौ: ब्राह्मो गर्भः, ब्राह्ममस्त्रम्, ब्राह्मो नारदः; of the class ब्राह्मणः. */
object BrahmojatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.171", text = "ब्राह्मोऽजातौ",
    hindiExplanation = "जाति से अन्यत्र अण् परे ब्राह्म होता है।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640171,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val apatya = setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA)

    /** 6.4.167 may not keep the stem, and its टि goes by 6.4.144. */
    internal fun forbids(at: TaddhitaJunction, state: DerivationState) = at.stem.upadesha == "ब्रह्मन्" && !(state.context.requestedMeaning in apatya && state.says(DerivationalEnvironment.JATI))

    /** 6.4.167 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.171 acts through 6.4.167.")
}
