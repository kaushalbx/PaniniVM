package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.TaddhitaAffix
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.20 तयोर्दार्हिलौ च छन्दसि: इदा, तर्हि in the Veda, beside इदानीम् and तदानीम्. */
object TayorDarhilauCaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.20", text = "तयोर्दार्हिलौ च छन्दसि",
    hindiExplanation = "वेद में इदम् से दा और तद् से र्हिल् भी होते हैं।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530020,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.3.15", "5.3.16", "5.3.17", "5.3.18", "5.3.19"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.says(DerivationalEnvironment.CHANDAS) &&
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.KALA), setOf("इदम्", "तद्"))

    override fun apply(context: DerivationState): DerivationChange {
        val affix = if (context.terms.single().upadesha == "इदम्") TaddhitaAffix.DA else TaddhitaAffix.RHIL
        return DerivationChange(PragdisiyaOperations.add(context, affix, sutra), "5.3.20 prescribes ${affix.upadesha}.")
    }
}
