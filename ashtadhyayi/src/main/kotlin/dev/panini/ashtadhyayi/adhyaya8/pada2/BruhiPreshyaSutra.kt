package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.91 ब्रूहिप्रेष्यश्रौषड्वौषडावहानामादेः: in a sacrificial act, the first vowel of ब्रूहि, प्रेष्य, श्रौषट्,
 * वौषट्, आवह is pluta: अग्नयेऽनुब्रू३हि, प्रे३ष्य, श्रौ३षट्, वौ३षट्. Optional, as the Kāśikā takes these in the Veda.
 */
object BruhiPreshyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.91", text = "ब्रूहिप्रेष्यश्रौषड्वौषडावहानामादेः",
    hindiExplanation = "यज्ञकर्म में ब्रूहि, प्रेष्य, श्रौषट्, वौषट्, आवह के आदि को प्लुत होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = true, kramaValue = 820091,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra, PlutaSutra {
    private val words = listOf("ब्रूहि", "प्रेष्य", "श्रौषट्", "वौषट्", "आवह").map { it.toVarnas() }
    private fun site(state: DerivationState): Pair<DerivationTerm, Int>? = if (!state.env(DerivationalEnvironment.YAJNAKARMA)) null
        else state.terms.firstNotNullOfOrNull { t ->
            val word = words.firstOrNull { t.word().size >= it.size && t.word().takeLast(it.size) == it } ?: return@firstNotNullOfOrNull null
            val start = t.varnas.size - word.size
            (start + word.indexOfFirst { it is Svara }).takeIf { !state.hasAnyPluta(t) }?.let { t to it }
        }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (term, i) = requireNotNull(site(context))
        return DerivationChange(context.withSamjnas(setOf(vowelPluta(term, i))), "$sutra: the first vowel of ${term.surface} is pluta.")
    }
}
