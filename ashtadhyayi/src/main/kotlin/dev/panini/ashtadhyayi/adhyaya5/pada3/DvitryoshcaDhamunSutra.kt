package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.45 द्वित्र्योश्च धमुञ्: द्वैधम्, त्रैधम् beside द्विधा, त्रिधा. */
object DvitryoshcaDhamunSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.45", text = "द्वित्र्योश्च धमुञ्",
    hindiExplanation = "धा के स्थान पर विकल्प से धमुञ् होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530045,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.dhaAfter("द्वि", "त्रि") != null

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.dhaBecomes(requireNotNull(context.dhaAfter("द्वि", "त्रि")), "धमुँञ्", sutra), "5.3.45 puts धमुञ् for धा.")
}
