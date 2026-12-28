package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

internal val dirghaOf: Map<Varna, Svara> = mapOf(Svara.A to Svara.AA, Svara.I to Svara.II, Svara.U to Svara.UU, Svara.R to Svara.RR)

/**
 * A sūtra of 6.3.133–6.3.136: the last short vowel of a finished word becomes long before the next word, in a text the speaker names ([senses], any one of them).
 * The speaker also says what the word is, a verb by its lakāra or a particle; nothing is read from the form.
 */
abstract class SamhitaDirghaSutra(number: String, text: String, hindiExplanation: String, kramaValue: Int,
    private val senses: Set<DerivationalEnvironment>) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindiExplanation,
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = kramaValue,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY, stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    protected abstract fun fits(state: DerivationState, word: DerivationTerm, next: DerivationTerm): Boolean

    private fun word(state: DerivationState): DerivationTerm? {
        if (senses.none { it in state.context.environments }) return null
        val words = state.terms.filter { it.varnas.isNotEmpty() }
        return (0 until words.lastIndex).firstOrNull { i -> words[i].varnas.last() in dirghaOf && words[i].varnas.last() != Svara.R && number !in words[i].establishedBySutras && fits(state, words[i], words[i + 1]) }?.let { words[it] }
    }

    override fun matches(context: DerivationState) = word(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val word = requireNotNull(word(context))
        return DerivationChange(context.replaceTermVarna(word.id, word.varnas.lastIndex, listOf(dirghaOf.getValue(word.varnas.last())), sutra), "$number lengthens the last vowel of ${word.surface}.")
    }
}
