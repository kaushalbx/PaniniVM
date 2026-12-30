package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.44 एकाद्धो ध्यमुञन्यतरस्याम्: ऐकध्यम् beside एकधा. */
object EkadDhoDhyamunSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.44", text = "एकाद्धो ध्यमुञन्यतरस्याम्",
    hindiExplanation = "धा के स्थान पर विकल्प से ध्यमुञ् होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530044,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.dhaAfter("एक") != null

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.dhaBecomes(requireNotNull(context.dhaAfter("एक")), "ध्यमुँञ्", sutra), "5.3.44 puts ध्यमुञ् for धा.")
}
