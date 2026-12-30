package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.84 शेवलसुपरिविशालवरुणार्यमादीनां तृतीयात्: शेवलिक, सुपरिक, विशालिक, वरुणिक, अर्यमिक. */
object SevalasuparivishalaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.84", text = "शेवलसुपरिविशालवरुणार्यमादीनां तृतीयात्",
    hindiExplanation = "शेवल आदि नामों में तीसरे स्वर के बाद का भाग लुप्त होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 3, optional = false, kramaValue = 530084,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.3.83", "6.4.148", "7.3.50", "7.3.51", "7.1.2", "6.1.87", "6.1.97", "6.1.101", "6.4.146"),
), DerivationSutra {
    private val names = listOf("शेवल", "सुपरि", "विशाल", "वरुण", "अर्यम").map { it.toVarnas() }

    internal fun names(stem: DerivationTerm) = names.any { stem.varnas.size >= it.size && stem.varnas.take(it.size) == it }

    private fun stem(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> affix.createdBySutra in PriyanamanOperations.taught && !affix.itProcessingPending &&
        names(stem) && sutra !in state.appliedSutras && stem.keptBefore(3) < stem.varnas.size }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        val kept = stem.keptBefore(3)
        DerivationChange(context.deleteTermVarnas(stem.id, kept, stem.varnas.size - kept, sutra), "5.3.84 elides what follows the third vowel of ${stem.surface}.")
    }
}
