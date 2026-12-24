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

/** 5.3.4 एतेतौ रथोः: before र्हिल् and थमु, इदम् becomes एत and इत्: एतर्हि, इत्थम्. एतद् does so too, by dividing 5.3.5 (Kāśikā: एतद इति योगविभागः कर्तव्यः). */
object EtetauRathohSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.4", text = "एतेतौ रथोः",
    hindiExplanation = "रेफादि और थकारादि प्राग्दिशीय प्रत्यय परे इदम् को एत और इत् आदेश होते हैं।",
    type = SutraType.APAVADA, chapter = 5, pada = 3, optional = false, kramaValue = 530004,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    blocks = setOf("5.3.3", "5.3.5", "7.2.102"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val eta = context.terms.last().varnas.first() == Vyanjana.RA
        return DerivationChange(PragdisiyaOperations.replace(context, stem(context)!!, if (eta) listOf(Svara.E, Vyanjana.TA, Svara.A) else listOf(Svara.I, Vyanjana.TA), sutra),
            "5.3.4 substitutes ${if (eta) "एत before र" else "इत् before थ"}.")
    }

    private fun stem(context: DerivationState) = PragdisiyaOperations.stemBefore(context, setOf("इदम्", "एतद्")) { it.firstOrNull() in setOf(Vyanjana.RA, Vyanjana.THA) }
}
