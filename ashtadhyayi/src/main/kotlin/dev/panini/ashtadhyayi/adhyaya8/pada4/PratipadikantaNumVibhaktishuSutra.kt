package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.11 प्रातिपदिकान्तनुम्विभक्तिषु च: after a prior member with the cause, a न् at the end of the later member's
 * stem, or of नुम्, or in its ending, optionally becomes ण्. Kāśikā: माषवापिणौ/माषवापिनौ, माषवापाणि/माषवापानि,
 * माषवापेण/माषवापेन.
 *
 * Vārttika: `YuvadinamPratishedhaVartika`.
 */
object PratipadikantaNumVibhaktishuSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.11",
    text = "प्रातिपदिकान्तनुम्विभक्तिषु च",
    hindiExplanation = "पूर्वपद में निमित्त होने पर उत्तरपद के प्रातिपदिकान्त, नुम् और विभक्ति के नकार को विकल्प से णकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840011,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = stemEndingNa(state)?.takeIf { (_, _, stem) -> !ekac(stem) && stem.none { it in kavarga } }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = stemEndingNatva(context, requireNotNull(site(context)), sutra, "at the stem's end or in its ending")
}
