package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.69 भोज्यं भक्ष्ये: भोज्य ओदनः, भोज्या यवागूः; elsewhere भोग्यः कम्बलः. */
object BhojyamBhakshyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.69", text = "भोज्यं भक्ष्ये",
    hindiExplanation = "खाने योग्य अर्थ में भोज्य में कुत्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730069,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(root: DerivationTerm, affix: DerivationTerm, context: DerivationState) = root.sourceDhatuId == "07.0017" && affix.matchesAffix(KrtAffix.NYAT) &&
        context.says(DerivationalEnvironment.BHAKSHYA_ARTHA)

    /** 7.3.52 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.69 acts through 7.3.52.")
}
