package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.4.11 किमेत्तिङव्ययघादाम्वद्रव्यप्रकर्षे: किन्तराम्, पूर्वाह्णेतराम्, पचतितराम्, उच्चैस्तराम्; उच्चैस्तर of a thing. */
object KimettinavyayaghadSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.11", text = "किमेत्तिङव्ययघादाम्वद्रव्यप्रकर्षे",
    hindiExplanation = "किम्, एकारान्त, तिङन्त और अव्यय के बाद के तर, तम से आमु होता है, यदि द्रव्य का प्रकर्ष न हो।",
    type = SutraType.UTSARGA, chapter = 5, pada = 4, optional = false, kramaValue = 540011,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val taught = setOf("5.4.11", "5.4.12")

    internal fun gha(state: DerivationState): DerivationTerm? = state.terms.takeIf { it.size == 2 && taught.none { rule -> rule in state.appliedSutras } && it[1].upadesha in setOf("तरप्", "तमप्") && !it[1].itProcessingPending && !state.says(DerivationalEnvironment.DRAVYA_PRAKARSHA) }
        ?.takeIf { (stem, _) -> stem.isIn("किम्") || stem.upadeshaVarnas.last() == Svara.E || state.says(DerivationalEnvironment.TINGANTA) || dev.panini.ganapatha.SvaradiGana.contains(stem.upadesha ?: stem.surface) || stem.isIn("प्र") }?.last()

    override fun matches(context: DerivationState) = gha(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.addTerm(DerivationTerm("taddhita_am", "आमुँ", TermKind.PRATYAYA, upadesha = "आमुँ", createdBySutra = sutra,
        itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "5.4.11 adds आमु after तर or तम.")
}
