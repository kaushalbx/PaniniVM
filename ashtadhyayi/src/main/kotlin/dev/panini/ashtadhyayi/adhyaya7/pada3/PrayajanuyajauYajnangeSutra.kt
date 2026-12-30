package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.62 प्रयाजानुयाजौ यज्ञाङ्गे: पञ्च प्रयाजाः, अनुयाजाः, उपयाजाः; elsewhere प्रयागः, अनुयागः. */
object PrayajanuyajauYajnangeSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.62", text = "प्रयाजानुयाजौ यज्ञाङ्गे",
    hindiExplanation = "यज्ञ के अङ्ग अर्थ में प्रयाज, अनुयाज में कुत्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730062,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(root: DerivationTerm, context: DerivationState) = root.sourceDhatuId == "01.1157" && context.says(DerivationalEnvironment.YAJNANGA)

    /** 7.3.52 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.62 acts through 7.3.52.")
}
