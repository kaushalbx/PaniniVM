package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.30 अपथं नपुंसकम्: अपथम्, once 5.4.72 has given पथिन् its अ; otherwise अपन्थाः. */
object ApathamNapumsakamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "2.4.30", text = "अपथं नपुंसकम्",
    hindiExplanation = "अपथ शब्द नपुंसक होता है।",
    type = SutraType.NITYA, chapter = 2, pada = 4, optional = false, kramaValue = 240030,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.NAN_TATPURUSA, samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.samasaType == SamasaType.NAN_TATPURUSA && context.uttaraPada.upadesha == "पथिन्"

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.Formed(context.padas.joinToString("") { it.upadesha }, "2.4.30: अपथ is neuter.")
}
