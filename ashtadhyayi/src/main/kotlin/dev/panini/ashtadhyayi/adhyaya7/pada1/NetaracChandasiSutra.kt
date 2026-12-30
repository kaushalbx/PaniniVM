package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.26 नेतराच्छन्दसि: मृतमितरमाण्डमवापद्यत, वार्त्रघ्नमितरम्; elsewhere इतरत् काष्ठम्. */
object NetaracChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.26", text = "नेतराच्छन्दसि",
    hindiExplanation = "वेद में इतर से पर सु, अम् को अद्ड् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 1, optional = false, kramaValue = 710026,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(stem: DerivationTerm, context: DerivationState) = stem.upadesha == "इतर" && context.says(DerivationalEnvironment.CHANDAS)

    /** 7.1.25 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.1.26 acts through 7.1.25.")
}
