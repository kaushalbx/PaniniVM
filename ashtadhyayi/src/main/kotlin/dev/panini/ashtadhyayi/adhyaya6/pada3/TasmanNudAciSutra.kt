package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.3.74: तस्मान्नुडचि. */
object TasmanNudAciSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.74",
    text = "तस्मान्नुडचि",
    hindiExplanation = "लुप्तनकार नञ् से परे अजादि उत्तरपद में नुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630074,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.NAN_TATPURUSA,
    samasaPriority = 20,
), SamasaSutra, dev.panini.sutra.UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        nanContext(context) &&
        context.uttaraPada.varnas.firstOrNull() is Svara &&
        context.uttaraPada.upadesha !in prakrtiUttara
    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val stem = (listOf(Svara.A, Vyanjana.NA) + context.uttaraPada.varnas).toDevanagari()
        return SamasaRuleResult.Formed(stem, "6.3.73 and 6.3.74 yield नुट् before a vowel-initial uttarapada.", // In a bahuvrīhi a samāsānta may still shape the last member.
            memberEdits = if (context.samasaType == SamasaType.BAHUVRIHI) mapOf(0 to "अन्") else mapOf(0 to stem, 1 to ""))
    }
}
