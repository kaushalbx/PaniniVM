package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.TaddhitaAffix
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.13 वा ह च च्छन्दसि: कुह beside क्व in the Veda. */
object VaHaCaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.13", text = "वा ह च च्छन्दसि",
    hindiExplanation = "वेद में सप्तम्यन्त किम् से विकल्प से ह भी होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530013,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.3.10", "5.3.12"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.SAPTAMI_ARTHA), setOf("किम्")) &&
            context.says(DerivationalEnvironment.CHANDAS)

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.HA, sutra), "5.3.13 prescribes ${TaddhitaAffix.HA.upadesha}.")
}
