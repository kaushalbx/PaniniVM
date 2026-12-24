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

/** 5.3.15 सर्वैकान्यकिंयत्तदः काले दा: दा for the time at which: सर्वदा, एकदा, अन्यदा, कदा, यदा, तदा. */
object SarvaikanyaKimYattadahKaleDaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.15", text = "सर्वैकान्यकिंयत्तदः काले दा",
    hindiExplanation = "काल अर्थ में सर्व, एक, अन्य, किम्, यद्, तद् से दा प्रत्यय होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530015,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.KALA, DerivationalMeaning.ANADYATANA), setOf("सर्व", "एक", "अन्य", "किम्", "यद्", "तद्"))

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.DA, sutra), "5.3.15 prescribes ${TaddhitaAffix.DA.upadesha}.")
}
