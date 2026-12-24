package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.3.91 स्वपो नन्: स्वप् takes नन् in the sense of the action: स्वप्नः (Kāśikā); the न् is for the accent.
 */
object SvapoNanSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.3.91",
    text = "स्वपो नन्",
    hindiExplanation = "स्वप् धातु से भाव में नन् प्रत्यय होता है: स्वप्न।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 3,
    optional = false,
    kramaValue = 330091,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.stage != DerivationStage.INITIAL && context.stage != DerivationStage.PRATYAYA_SELECTED) return false
        if (context.samjnas.none { it.samjna == Samjna.NAN_PRATYAYA }) return false
        if (context.terms.none { it.kind == TermKind.DHATU && it.sourceDhatuId?.let { id -> dev.panini.dhatupatha.DhatuPatha.find(id)?.upadesha } == "ञिष्वपँ" }) return false
        return context.terms.none { it.kind == TermKind.PRATYAYA }
    }

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.addTerm(KrtAffix.NAN.rawTerm("nan", sutra)), "3.3.91 introduces नन्.")
}
