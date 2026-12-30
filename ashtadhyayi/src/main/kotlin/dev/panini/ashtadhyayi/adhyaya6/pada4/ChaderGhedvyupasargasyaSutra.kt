package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.96 छादेर्घेऽद्व्युपसर्गस्य: उरश्छदः, प्रच्छदः, दन्तच्छदः; but समुपच्छादः. */
object ChaderGhedvyupasargasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.96", text = "छादेर्घेऽद्व्युपसर्गस्य",
    hindiExplanation = "घ परे, दो उपसर्ग न हों तो, छादि की उपधा ह्रस्व होती है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640096,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** छादि before the affix, with its णि or after that has gone (6.4.51), which does not stand in the way (1.1.57 does not hold here, or the sūtra would have no place). */
    private fun site(context: DerivationState): DerivationTerm? {
        val affix = context.terms.lastOrNull()?.takeIf { !it.itProcessingPending && it.upadesha in setOf("घ") } ?: return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("10.0370", "01.0925") && it.varnas.getOrNull(it.varnas.size - 2) == Svara.AA }
            ?.takeIf { affix !== it }
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null && (context.effectiveContext.krtWords?.upasargas ?: context.effectiveContext.upasargas).size < 2

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(site(context)).id, requireNotNull(site(context)).varnas.size - 2, listOf(Svara.A), sutra), "6.4.96 shortens छाद् before घ.")
}
