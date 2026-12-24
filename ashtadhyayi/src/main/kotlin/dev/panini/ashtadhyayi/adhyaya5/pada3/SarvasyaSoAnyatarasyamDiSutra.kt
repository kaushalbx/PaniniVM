package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.3.6 सर्वस्य सोऽन्यतरस्यां दि: before दा, सर्व optionally becomes स: सदा beside सर्वदा. */
object SarvasyaSoAnyatarasyamDiSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.6", text = "सर्वस्य सोऽन्यतरस्यां दि",
    hindiExplanation = "दकारादि प्राग्दिशीय प्रत्यय परे सर्व को विकल्प से स आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530006,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.replace(context, stem(context)!!, listOf(Vyanjana.SA, Svara.A), sutra), "5.3.6 substitutes स for सर्व before द.")

    private fun stem(context: DerivationState) = PragdisiyaOperations.stemBefore(context, setOf("सर्व")) { it.firstOrNull() == Vyanjana.DA }
}
