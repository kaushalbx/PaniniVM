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

/** 5.3.19 तदो दा च: दानीम् after तद्: तदानीम्. दा is already given by 5.3.15 (Kāśikā: तदो दावचनमनर्थकम्, विहितत्वात्). */
object TadoDaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.19", text = "तदो दा च",
    hindiExplanation = "काल अर्थ में तद् से दा और दानीम् प्रत्यय होते हैं।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530019,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.KALA), setOf("तद्"))

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.DANIM, sutra), "5.3.19 prescribes ${TaddhitaAffix.DANIM.upadesha}.")
}
