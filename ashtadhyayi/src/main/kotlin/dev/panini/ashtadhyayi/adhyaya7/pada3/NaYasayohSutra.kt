package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.45 न यासयोः: यका, सका; by the vārttikas उपत्यका, अधित्यका. */
object NaYasayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.45", text = "न यासयोः",
    hindiExplanation = "यद्, तद् के यका, सका में अ को इ नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730045,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(stem: DerivationTerm) = stem.surface in setOf("यक", "सक", "उपत्यक", "अधित्यक")

    /** 7.3.44 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.45 acts through 7.3.44.")
}
