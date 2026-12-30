package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.16 पूर्वादिभ्यो नवभ्यो वा: पूर्वस्मात्, पूर्वात्; पूर्वस्मिन्, पूर्वे; स्वस्मात्, स्वात्; अन्तरस्मिन्, अन्तरे. */
object PurvadibhyoNavabhyoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.16", text = "पूर्वादिभ्यो नवभ्यो वा",
    hindiExplanation = "पूर्व आदि नौ सर्वनामों से ङसि, ङि को स्मात्, स्मिन् विकल्प से होते हैं।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710016,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.PRATYAYA, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.15"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.stemBeforeRawSup()?.takeIf { (stem, sup) -> stem.upadesha in setOf("पूर्व", "पर", "अवर", "दक्षिण", "उत्तर", "अपर", "अधर", "स्व", "अन्तर") }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null && NasinyohSmatsminauSutra.gives(context)

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "7.1.16 leaves the pronoun with the endings of a noun.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.16 declined.", applied = false))
}
