package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.111 झयः: an avyayībhāva ending in a झय् sound optionally takes टच्. उपसमिधम् / उपसमित्. */
object JhayahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.111",
    text = "झयः",
    hindiExplanation = "झय्-अन्त अव्ययीभाव से टच् विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540111,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.AVYAYIBHAVA,
    samasaPriority = 10,
), SamasaSutra {
    private val jhay = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.CA, Vyanjana.CHA, Vyanjana.JA, Vyanjana.JHA, Vyanjana.TTA, Vyanjana.TTHA, Vyanjana.DDA, Vyanjana.DDHA, Vyanjana.TA, Vyanjana.THA, Vyanjana.DA, Vyanjana.DHA, Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA)

    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        return context.uttaraPada.varnas.lastOrNull() in jhay
    }

    override fun apply(context: SamasaRuleContext) = formedWithSuffix(context, listOf(Svara.A))
}
