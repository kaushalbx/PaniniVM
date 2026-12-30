package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.29 न बहुव्रीहौ: not in a bahuvrīhi: प्रियविश्वाय, द्व्यन्याय. */
object NaBahuvrihauSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.29", text = "न बहुव्रीहौ",
    hindiExplanation = "बहुव्रीहि में सर्व आदि सर्वनाम नहीं होते।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 1, optional = false, kramaValue = 110029,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(context: DerivationState) = context.effectiveContext.samasaType == SamasaType.BAHUVRIHI

    /** 1.1.27 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.29 acts through 1.1.27.")
}
