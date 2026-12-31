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

/**
 * Sūtra 6.3.46: आन्महतः समानाधिकरणजातीययोः.
 * Prescribes substitution of mahā for mahat before co-referential or jātīya terms.
 * Example: महाराजः (mahārājaḥ), महापुरुषः (mahāpuruṣaḥ).
 *
 * Vārttika: `GhasakaravishishteshuVartika`, `AshtanahKapaleHavishiVartika`, `GaviCaYukteVartika`.
 */
object MahatahSamanadhikaranaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.46",
    text = "आन्महतः समानाधिकरणजातीययोः",
    hindiExplanation = "समानाधिकरण उत्तरपद तथा जातीयर् प्रत्यय परे होने पर महत् पूर्वपद को 'महा' (आकार) आदेश होता है (उदा. महाराजः, महापुरुषः)।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630046,
    role = SutraRole.Niyama,
    action = SutraAction.NIYAMA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.KARMADHARAYA,
    samasaPriority = 10,
), SamasaSutra, dev.panini.sutra.UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        val first = context.padas.first().upadesha
        // समानाधिकरणे: a बहुव्रीहि's members are in one case too (Kāśikā: महाबाहुः, महाबलः), a षष्ठीतत्पुरुष's are not (महत्पुत्रः).
        return context.samasaType in setOf(SamasaType.KARMADHARAYA, SamasaType.BAHUVRIHI) &&
            (first == "महत्" || first == "महान्")
    }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val replacement = listOf(Vyanjana.MA, Svara.A, Vyanjana.HA, Svara.AA)
        val compoundStem = (replacement + context.padas.drop(1).flatMap { it.varnas }).toDevanagari()
        return SamasaRuleResult.Formed(
            compoundStem = compoundStem,
            explanation = "6.3.46 substitutes mahā for mahat in '$compoundStem'.",
            memberEdits = mapOf(0 to replacement.toDevanagari()),
        )
    }
}
