package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.97 इस्मन्त्रन्क्विषु च: छदिः, छद्म, छत्त्रम्, धामच्छत्. */
object IsmantrankvishuCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.97", text = "इस्मन्त्रन्क्विषु च",
    hindiExplanation = "इस्, मन्, त्रन्, क्वि परे छादि की उपधा ह्रस्व होती है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640097,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** छादि before the affix, with its णि or after that has gone (6.4.51), which does not stand in the way (1.1.57 does not hold here, or the sūtra would have no place). */
    private fun site(context: DerivationState): DerivationTerm? {
        val affix = context.terms.lastOrNull()?.takeIf { !it.itProcessingPending && it.upadesha in setOf("इसिँ", "इसि", "मनिँन्", "मनिन्", "ष्ट्रन्", "त्रन्", "क्विप्", "क्विन्") } ?: return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("10.0370", "01.0925") && it.varnas.getOrNull(it.varnas.size - 2) == Svara.AA }
            ?.takeIf { affix !== it }
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(site(context)).id, requireNotNull(site(context)).varnas.size - 2, listOf(Svara.A), sutra), "6.4.97 shortens छाद् before इस्, मन्, त्रन् and क्विप्.")
}
