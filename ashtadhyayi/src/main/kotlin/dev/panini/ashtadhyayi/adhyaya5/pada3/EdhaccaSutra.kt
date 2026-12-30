package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.46 एधाच्च: द्वेधा, त्रेधा. */
object EdhaccaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.46", text = "एधाच्च",
    hindiExplanation = "धा के स्थान पर विकल्प से एधाच् होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530046,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.dhaAfter("द्वि", "त्रि") != null

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.dhaBecomes(requireNotNull(context.dhaAfter("द्वि", "त्रि")), "एधाच्", sutra), "5.3.46 puts एधाच् for धा.")
}
