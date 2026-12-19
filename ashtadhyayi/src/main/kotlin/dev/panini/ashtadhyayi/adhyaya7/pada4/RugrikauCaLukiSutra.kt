package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.91 रुग्रिकौ च लुकि: in यङ्लुक् the abhyāsa of a root whose upadhā is ऋ takes रुक्, रिक् or (च) रीक्: नर्नर्त्ति,
 * नरिनर्त्ति, नरीनर्त्ति (Kāśikā, written there with one त् by 8.4.65).
 */
object RugrikauCaLukiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.91",
    text = "रुग्रिकौ च लुकि",
    hindiExplanation = "यङ्लुक् में ऋकार उपधा वाले धातु के अभ्यास को रुक्, रिक् और रीक् आगम होते हैं, जैसे नर्नर्त्ति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740091,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun site(context: DerivationState) = context.yangAbhyasa()?.takeIf { context.isYangLuk && !context.yangAbhyasaShaped() && it.augmentSutra(true) == sutra }

    override fun matches(context: DerivationState) = site(context) != null
    override val hasAlternatives = true
    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val site = requireNotNull(site(state))
        return listOf("रुक्" to listOf<Varna>(Vyanjana.RA), "रिक्" to listOf(Vyanjana.RA, Svara.I), "रीक्" to listOf(Vyanjana.RA, Svara.II)).map { (name, sounds) ->
            DerivationChange(state.insertTermVarnas(site.abhyasa.id, 2, sounds, sutra), "$sutra gives the abhyāsa $name in यङ्लुक्.")
        }
    }
}
