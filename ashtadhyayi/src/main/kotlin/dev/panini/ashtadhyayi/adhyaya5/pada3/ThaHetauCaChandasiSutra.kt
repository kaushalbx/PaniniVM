package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.TaddhitaAffix
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.26 था हेतौ च च्छन्दसि: कथा in the Veda: for what reason, in what way. */
object ThaHetauCaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.26", text = "था हेतौ च च्छन्दसि",
    hindiExplanation = "वेद में हेतु और प्रकार में किम् से था होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530026,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.3.25"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.PRAKARA, DerivationalMeaning.HETU_ARTHA), setOf("किम्")) &&
            context.says(DerivationalEnvironment.CHANDAS)

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.THA, sutra), "5.3.26 prescribes ${TaddhitaAffix.THA.upadesha}.")
}
