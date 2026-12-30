package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SamasaRuleContext
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.14 न कपि: no shortening before कप्, by 7.4.13 or by 1.2.48: बहुकुमारीकः, बहुवधूकः. */
object NaKapiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.14", text = "न कपि",
    hindiExplanation = "कप् परे अण् को ह्रस्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 4, optional = false, kramaValue = 740014,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(affix: DerivationTerm) = affix.upadesha == "कप्"

    /** The bahuvrīhi takes कप् by 5.4.153, or by the choice of 5.4.154. */
    fun bars(context: SamasaRuleContext) = dev.panini.ashtadhyayi.adhyaya5.pada4.NadyrtaschaSutra.matches(context) ||
        dev.panini.ashtadhyayi.adhyaya5.pada4.SesadVibhasaCanonicalSutra.matches(context)

    /** 1.2.48, 7.4.13 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.4.14 acts through 1.2.48, 7.4.13.")
}
