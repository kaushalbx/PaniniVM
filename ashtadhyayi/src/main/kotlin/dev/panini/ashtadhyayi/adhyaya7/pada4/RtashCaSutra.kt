package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.92 ऋतश्च: so too for a root that ends in short ऋ: चर्कर्ति, चरिकर्ति, चरीकर्ति. कॄ is not one: चाकर्ति (Kāśikā).
 */
object RtashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.92",
    text = "ऋतश्च",
    hindiExplanation = "यङ्लुक् में ऋकारान्त धातु के अभ्यास को भी रुक्, रिक् और रीक् आगम होते हैं, जैसे चर्कर्ति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740092,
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
