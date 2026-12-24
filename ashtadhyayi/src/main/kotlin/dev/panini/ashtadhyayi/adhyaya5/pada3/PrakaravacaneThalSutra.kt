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

/** 5.3.23 प्रकारवचने थाल्: थाल् for the manner: यथा, तथा, सर्वथा. */
object PrakaravacaneThalSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.23", text = "प्रकारवचने थाल्",
    hindiExplanation = "प्रकार अर्थ में किम्, सर्वनाम और बहु से थाल् प्रत्यय होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530023,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.PRAKARA), null) &&
            // 5.3.24 and 5.3.25 set it aside for these.
            context.allEffectiveTerms.none { it.upadesha in setOf("इदम्", "एतद्", "किम्") }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.THAL, sutra), "5.3.23 prescribes ${TaddhitaAffix.THAL.upadesha}.")
}
