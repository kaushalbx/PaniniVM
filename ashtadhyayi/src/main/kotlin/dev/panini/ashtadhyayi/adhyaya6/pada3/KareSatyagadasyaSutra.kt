package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/**
 * 6.3.70: कारे सत्यागदस्य.
 *
 * Vārttikas: `AstusatyagadasyaKaraVartika`, `BhrashtragnyorIndheVartika`, `DhenorBhavyayamVartika`, `DuhituhPutradVaVartika`, `GilagileCaVartika`, `GileGilasyaVartika`, `ItyeNabhyashasyaVartika`, `LokasyaPrneVartika`, `UshnabhadrayohKaraneVartika`.
 */
object KareSatyagadasyaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.70",
    text = "कारे सत्यागदस्य",
    hindiExplanation = "कार उत्तरपद होने पर सत्य और अगद को मुम् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630070,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("सत्य", "अगद") &&
        context.uttaraPada.upadesha == "कार"
    override fun apply(context: SamasaRuleContext) = withMum(context, "6.3.70")
}
