package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.core.TaddhitaAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalMeaning
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.3.21 अनद्यतने र्हिलन्यतरस्याम्: र्हिल् for a time not of today: कर्हि, यर्हि, तर्हि, beside कदा, यदा, तदा. */
object AnadyataneRhilAnyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.21", text = "अनद्यतने र्हिलन्यतरस्याम्",
    hindiExplanation = "अनद्यतन काल में किम्, सर्वनाम और बहु से र्हिल् प्रत्यय विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530021,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.ANADYATANA), null)

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.RHIL, sutra), "5.3.21 prescribes ${TaddhitaAffix.RHIL.upadesha}.")
}
