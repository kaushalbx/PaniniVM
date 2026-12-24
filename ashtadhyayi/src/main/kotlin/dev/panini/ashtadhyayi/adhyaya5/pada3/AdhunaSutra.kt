package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.core.TaddhitaAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalMeaning
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.3.17 अधुना: laid down whole for इदम् in the sense of time: अश् for the stem and the affix धुना. */
object AdhunaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.17", text = "अधुना",
    hindiExplanation = "काल अर्थ में इदम् से अधुना निपातित है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530017,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.KALA), setOf("इदम्"))

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(PragdisiyaOperations.add(
        PragdisiyaOperations.replace(context, context.terms.single(), listOf(Svara.A), sutra), TaddhitaAffix.DHUNA, sutra),
        "5.3.17 lays down अधुना: इदम् becomes अ and धुना follows.")
}
