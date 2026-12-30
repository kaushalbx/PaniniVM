package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.4.12 अमु च च्छन्दसि: प्रतरम् beside प्रतराम् in the Veda. */
object AmuCaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.12", text = "अमु च च्छन्दसि",
    hindiExplanation = "वेद में उन्हीं से अमु भी होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 4, optional = true, kramaValue = 540012,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.4.11"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && KimettinavyayaghadSutra.gha(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.addTerm(DerivationTerm("taddhita_am", "अमुँ", TermKind.PRATYAYA, upadesha = "अमुँ", createdBySutra = sutra,
        itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "5.4.12 adds अमु after तर or तम.")
}
