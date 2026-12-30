package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.4.20 विभाषा बहोर्धाऽविप्रकृष्टकाले: बहुधा दिवसस्य भुङ्क्ते, beside बहुकृत्वः: many times at short intervals. */
object VibhashaBahorDhaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.20", text = "विभाषा बहोर्धाऽविप्रकृष्टकाले",
    hindiExplanation = "थोड़े समय में बार-बार होने पर बहु से विकल्प से धा होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 4, optional = true, kramaValue = 540020,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.4.17"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.requestsFrequency() && context.says(DerivationalEnvironment.AVIPRAKRSHTA_KALA) && context.terms.singleOrNull()?.upadesha == "बहु"

    override fun apply(context: DerivationState) = DerivationChange(
        context.copy(terms = context.terms + DerivationTerm("taddhita_dha", "धा", TermKind.PRATYAYA, upadesha = "धा", createdBySutra = sutra)), "5.4.20 adds धा after बहु.")
}
