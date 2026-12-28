package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.48 तीषसहलुभरुषरिषः: एष्टा, एषिता; सोढा, सहिता; लोब्धा, लोभिता; but एषिष्यति, and always प्रेषिता of इष गतौ (Kāśikā).
 * Modelled before तास्, तुमुन्, तृच् and तव्यत्; the form with इट् is given first.
 */
object TishasahalubharushaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.48",
    text = "तीषसहलुभरुषरिषः",
    hindiExplanation = "इष् (इच्छायाम्), सह्, लुभ्, रुष् और रिष् के बाद तकारादि आर्धधातुक को विकल्प से इट् आगम होता है: एषिता, एष्टा।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720048,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    private val named = setOf("06.0078", "01.0988", "04.0023", "04.0153", "06.0025", "01.0789", "04.0143", "01.0790", "04.0144")

    private fun index(context: DerivationState): Int? {
        if (context.allEffectiveTerms.any { it.id == "it-agama" } || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        val at = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" } + 1
        val affix = context.terms.getOrNull(at)?.takeIf { at > 0 && context.terms[at - 1].sourceDhatuId in named && context.terms[at - 1].itStatus != ItStatus.ANIT } ?: return null
        val tadi = affix.upadesha in setOf("तासि", "लुट्") || affix.matchesAnyAffix(KrtAffix.TUMUN, KrtAffix.TRC, KrtAffix.TAVYAT, KrtAffix.KTVA)
        return at.takeIf { tadi && sutra !in affix.establishedBySutras }
    }

    override val hasAlternatives = true

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> = state.withAndWithoutIt(requireNotNull(index(state)), sutra, itFirst = true)
}
