package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.58 इदितो नुम् धातोः: कुडि: कुण्डिता, कुण्डितुम्; हुडि: हुण्डिता; the नुम् is there from the teaching of the root on, so 3.3.103 gives कुण्डा. */
object IditoNumDhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.58", text = "इदितो नुम् धातोः",
    hindiExplanation = "इदित् धातु को नुम् आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 1, optional = false, kramaValue = 710058,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The root as taught has an इ for its it. */
    fun names(upadesha: String) = upadesha.endsWith("िँ")

    /** नुम् after the last vowel (1.1.47), as the Dhātupāṭha hands the root over: कुड् is कुण्ड्. */
    fun withNum(root: List<Varna>): List<Varna> = root.indexOfLast { it is Svara }.let { root.take(it + 1) + Vyanjana.NA + root.drop(it + 1) }

    /** the Dhātupāṭha, whose roots already have the नुम्, and 6.4.24 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.1.58 acts through the Dhātupāṭha, whose roots already have the नुम्, and 6.4.24.")
}
