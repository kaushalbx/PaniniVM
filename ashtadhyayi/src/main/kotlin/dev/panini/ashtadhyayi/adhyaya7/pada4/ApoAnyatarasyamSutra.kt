package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.15 आपोऽन्यतरस्याम्: आप् may be shortened before कप्: बहुखट्वकः, बहुखट्वाकः. */
object ApoAnyatarasyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "7.4.15", text = "आपोऽन्यतरस्याम्",
    hindiExplanation = "कप् परे आप् को विकल्प से ह्रस्व होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 4, optional = true, kramaValue = 740015,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 4,
), SamasaSutra {
    override val takenByDefault = false

    override fun matches(context: SamasaRuleContext) = context.samasaType == SamasaType.BAHUVRIHI && context.padas.size >= 2 && NaKapiSutra.bars(context) &&
        context.uttaraPada.stemFormation == NominalStemFormation.AP

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val member = context.uttaraPada.varnas.let { it.dropLast(1) + (it.last() as Svara).toHrasva() }.toDevanagari()
        return SamasaRuleResult.Formed(context.padas.dropLast(1).joinToString("") { it.upadesha } + member, "7.4.15 shortens the आप् before कप्.", memberEdits = mapOf(context.padas.lastIndex to member))
    }
}
