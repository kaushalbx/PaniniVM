package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.173 औक्षमनपत्ये: औक्षं पदम्; of a descendant औक्ष्णः. */
object AukshamAnapatyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.173", text = "औक्षमनपत्ये",
    hindiExplanation = "अपत्य से अन्यत्र उक्षन् से अण् परे औक्ष होता है।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640173,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val apatya = setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA)

    /** 6.4.167 may not keep the stem, and its टि goes by 6.4.144. */
    internal fun drops(at: TaddhitaJunction, state: DerivationState) = at.stem.upadesha == "उक्षन्" && state.context.requestedMeaning !in apatya

    /** 6.4.167 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.173 acts through 6.4.167.")
}
