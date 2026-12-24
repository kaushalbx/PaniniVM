package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.4.52 विभाषा साति कार्त्स्न्ये: साति after what a thing wholly turns into, beside कृ, भू or अस्: अग्निसाद् भवति शस्त्रम्. Its स् never
 * becomes ष् (8.3.111). The speaker asks for it by name ([Samjna.SATI]).
 */
object VibhashaSatiKartsnyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.52",
    text = "विभाषा साति कार्त्स्न्ये",
    hindiExplanation = "अभूततद्भाव में, कृत्स्नता गम्यमान होने पर, कृ-भू-अस् के योग में विकल्प से साति प्रत्यय होता है, जैसे अग्निसाद् भवति।",
    type = SutraType.UTSARGA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540052,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.samjnas.any { it.samjna == Samjna.SATI } && context.terms.any { it.kind == TermKind.PRATIPADIKA } &&
            context.terms.none { it.kind == TermKind.PRATYAYA }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.copy(terms = context.terms + DerivationTerm("taddhita_sati", "सात्", TermKind.PRATYAYA, upadesha = "साति",
            createdBySutra = sutra), stage = DerivationStage.FINAL),
        "$sutra adds साति.")
}
