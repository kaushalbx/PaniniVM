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

/** 5.3.12 किमोऽत्: अत् after किम् in the locative: क्व. Some have त्रल् too (Kāśikā: त्रलमपि केचिदिच्छन्ति), so कुत्र remains when it is declined. */
object KimoAtSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.12", text = "किमोऽत्",
    hindiExplanation = "सप्तम्यन्त किम् से अत् प्रत्यय विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530012,
    role = SutraRole.Apavada, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    blocks = setOf("5.3.10"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.SAPTAMI_ARTHA), setOf("किम्"))

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.AT, sutra), "5.3.12 prescribes ${TaddhitaAffix.AT.upadesha}.")
}
