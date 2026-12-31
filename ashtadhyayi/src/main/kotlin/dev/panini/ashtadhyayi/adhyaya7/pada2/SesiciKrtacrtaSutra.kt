package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.57 सेऽसिचि कृतचृतच्छृदतृदनृतः: कर्त्स्यति, कर्तिष्यति; नर्त्स्यति, नर्तिष्यति; but अकर्तीत् (Kāśikā). Modelled before स्य; the form with इट् is given first.
 */
object SesiciKrtacrtaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.57",
    text = "सेऽसिचि कृतचृतच्छृदतृदनृतः",
    hindiExplanation = "कृत्, चृत्, छृद्, तृद् और नृत् के बाद सकारादि आर्धधातुक को विकल्प से इट् आगम होता है, सिच् को नहीं: नर्त्स्यति, नर्तिष्यति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720057,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    private val named = setOf("06.0171", "07.0010", "06.0049", "07.0008", "07.0009", "04.0010")

    private fun index(context: DerivationState): Int? {
        if (context.allEffectiveTerms.any { it.id == "it-agama" } || context.effectiveContext.requestedSanadi.any { it != "सन्" }) return null
        val at = context.terms.indexOfFirst { it.upadesha in setOf("स्य", "लृट्", "लृङ्") ||
            // The सीयुट् of āśīrliṅ begins with स् too: छृत्सीष्ट, छर्दिषीष्ट.
            it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending || context.effectiveContext.isAshirling && it.id == "siyut" && !it.itProcessingPending && it.varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.SA }
        return at.takeIf { it > 0 && context.terms[it - 1].sourceDhatuId in named && context.terms[it - 1].itStatus != ItStatus.ANIT && sutra !in context.terms[it].establishedBySutras }
    }

    override val hasAlternatives = true

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> = state.withAndWithoutIt(requireNotNull(index(state)), sutra, itFirst = true)
}
