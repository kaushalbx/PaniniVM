package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.30 नाञ्चेः पूजायाम्: अञ्चिता अस्य गुरवः; elsewhere उदक्तमुदकं कूपात्. */
object NancehPujayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.30", text = "नाञ्चेः पूजायाम्",
    hindiExplanation = "पूजा अर्थ में अञ्च् के न् का लोप नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640030,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun keeps(root: DerivationTerm, context: DerivationState) = root.sourceDhatuId in setOf("01.0215", "01.0998") && context.says(DerivationalEnvironment.PUJA)

    /** 6.4.24 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.30 acts through 6.4.24.")
}
