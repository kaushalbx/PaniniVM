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

/** 5.3.16 इदमो र्हिल्: र्हिल् after इदम् for the time at which: एतर्हि. */
object IdamoRhilSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.16", text = "इदमो र्हिल्",
    hindiExplanation = "काल अर्थ में इदम् से र्हिल् प्रत्यय होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530016,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.KALA), setOf("इदम्"))

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.RHIL, sutra), "5.3.16 prescribes ${TaddhitaAffix.RHIL.upadesha}.")
}
