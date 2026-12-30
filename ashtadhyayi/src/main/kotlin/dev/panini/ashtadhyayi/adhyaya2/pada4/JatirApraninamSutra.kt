package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

import dev.panini.sutra.SamasaSutra

/**
 * 2.4.6: जातिरप्राणिनाम्.
 */
object JatirApraninamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "2.4.6",
    text = "जातिरप्राणिनाम्",
    hindiExplanation = "अपाणिनां जातिवाचिनां द्वन्द्वः एकवद् भवति।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240006,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.DVANDVA,
    samasaPriority = 10,
), SamasaSutra {
    private val fruits = setOf("बदर", "आमलक")
    private val apraniJatiWords = setOf("धाना", "शष्कुलि", "बदर", "आमलक")

    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        val padas = context.padas.map { it.upadesha }
        return context.samasaType == SamasaType.DVANDVA && padas.all { it in apraniJatiWords } &&
            // Fruits only when there are many of each (2.4.12 vā. बहुप्रकृतिः फल…): बदरामलके.
            (padas.none { it in fruits } || dev.panini.analysis.SamasaSemanticRelation.MANY_OF_EACH in context.semanticRelations)
    }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val compoundStem = context.padas.joinToString("") { it.upadesha }

        return SamasaRuleResult.Formed(
            compoundStem = compoundStem,
            explanation = "2.4.6: Formed Samāhāra Dvandva (neuter singular) for non-living species ($compoundStem).",
            linga = dev.panini.core.Linga.NAPUMSAKA, vacana = dev.panini.core.Vacana.EKAVACANA,
        )
    }
}
