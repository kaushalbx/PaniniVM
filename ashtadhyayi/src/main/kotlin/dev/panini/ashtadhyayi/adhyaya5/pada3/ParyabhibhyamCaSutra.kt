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

/** 5.3.9 पर्यभिभ्यां च: तसिल् after परि and अभि, meaning "on all sides" and "on both sides" (Kāśikā: सर्वोभयार्थे): परितः, अभितः. */
object ParyabhibhyamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.9", text = "पर्यभिभ्यां च",
    hindiExplanation = "परि और अभि से तसिल् प्रत्यय होता है (सर्व और उभय अर्थ में)।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530009,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.SARVOBHAYA), setOf("परि", "अभि"))

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.TASIL, sutra), "5.3.9 prescribes ${TaddhitaAffix.TASIL.upadesha}.")
}
