package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.6 न कर्मव्यतिहारे: व्यावक्रोशी, व्यावलेखी, व्यावहासी वर्तते. */
object NaKarmavyatihareSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.6", text = "न कर्मव्यतिहारे",
    hindiExplanation = "कर्मव्यतिहार में य्, व् से पूर्व ऐ, औ आगम नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730006,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(context: DerivationState) = context.says(DerivationalEnvironment.KARMAVYATIHARA_ARTHA)

    /** 7.3.3 and 7.3.4 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.6 acts through 7.3.3 and 7.3.4.")
}
