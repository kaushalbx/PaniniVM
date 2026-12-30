package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.TaddhitaAffix
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.14 इतराभ्योऽपि दृश्यन्ते: ततो भवान्, तत्र भवान्: beside भवत् and its like, तसिल् and त्रल् come after the other cases too. */
object ItarabhyopiDrshyanteSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.14", text = "इतराभ्योऽपि दृश्यन्ते",
    hindiExplanation = "भवत् आदि के साथ दूसरी विभक्तियों से भी तसिल् और त्रल् दिखते हैं।",
    type = SutraType.UTSARGA, chapter = 5, pada = 3, optional = false, kramaValue = 530014,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.BHAVADADI_YOGA), setOf("तद्", "यद्", "इदम्", "एतद्", "अदस्"))

    override val hasAlternatives: Boolean get() = true

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(TaddhitaAffix.TASIL, TaddhitaAffix.TRAL).map {
        DerivationChange(PragdisiyaOperations.add(state, it, sutra), "5.3.14 prescribes ${it.upadesha}.")
    }
}
