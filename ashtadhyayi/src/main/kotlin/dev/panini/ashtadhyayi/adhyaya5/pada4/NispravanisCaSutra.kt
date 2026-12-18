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

/** 5.4.160 निष्प्रवाणिश्च: निष्प्रवाणि is given ready-made without कप्. निष्प्रवाणिः पटः. */
object NispravanisCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.160",
    text = "निष्प्रवाणिश्च",
    hindiExplanation = "निष्प्रवाणि शब्द में कप् का अभाव निपातित है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540160,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 90,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("निस्", "निष्") &&
        context.uttaraPada.upadesha == "प्रवाणी"

    override fun apply(context: SamasaRuleContext) =
        formedWithMembers(context, mapOf(0 to listOf(Vyanjana.NA, Svara.I, Vyanjana.SSA), context.padas.lastIndex to (context.uttaraPada.varnas.dropLast(1) + Svara.I)))
}
