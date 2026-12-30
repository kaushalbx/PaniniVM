package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.63 वञ्चेर्गतौ: वञ्च्यं वञ्चन्ति वणिजः; elsewhere वङ्कं काष्ठम्. */
object VancerGatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.63", text = "वञ्चेर्गतौ",
    hindiExplanation = "गति अर्थ में वञ्च् को कुत्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730063,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(root: DerivationTerm, context: DerivationState) = root.sourceDhatuId == "01.0216" && context.says(DerivationalEnvironment.GATI_ARTHA)

    /** 7.3.52 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.63 acts through 7.3.52.")
}
