package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * One form a sūtra of 6.1.143–6.1.157 states: [left] joined with [right] takes [augment] (स्, or ष् where the sūtra
 * states ṣatva too) at the start of [right]. [leftAs] is how the sūtra gives the first word, when it changes it.
 * A [left] of `*` is any word ending in a short vowel (6.1.151).
 */
data class SutEntry(val left: String, val right: String, val augment: Varna, val leftAs: String? = null)

private val shortVowels: Set<Varna> = setOf(Svara.A, Svara.I, Svara.U, Svara.R, Svara.L)

private fun DerivationTerm.isNamed(name: String) = upadesha == name || surface == name

/**
 * A sūtra of 6.1.143–6.1.157 that gives fixed forms with सुट्: in the sense the speaker states ([senses]; none for a
 * sūtra that names no sense), the words of an [entries] item, joined, take the augment at the start of the second.
 */
abstract class SutNipatanaSutra(
    number: String, text: String, hindiExplanation: String, kramaValue: Int,
    private val senses: Set<DerivationalEnvironment>,
    private val entries: List<SutEntry>,
    optional: Boolean = false,
) : Sutra<DerivationState, DerivationChange>(
    number = number,
    text = text,
    hindiExplanation = hindiExplanation,
    type = if (optional) SutraType.VIBHASHA else SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = optional,
    kramaValue = kramaValue,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private data class Site(val left: DerivationTerm, val right: DerivationTerm, val entry: SutEntry)

    private fun site(state: DerivationState): Site? {
        if (number in state.appliedSutras) return null
        if (senses.isNotEmpty() && senses.none { it in state.context.environments }) return null
        val sounded = state.terms.filter { it.varnas.isNotEmpty() }
        for (i in 0 until sounded.lastIndex) {
            val left = sounded[i]
            val right = sounded[i + 1]
            val entry = entries.firstOrNull { e ->
                right.isNamed(e.right) &&
                    if (e.left == "*") left.varnas.last() in shortVowels else left.isNamed(e.left)
            } ?: continue
            return Site(left, right, entry)
        }
        return null
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (left, right, entry) = requireNotNull(site(context))
        var state = context.insertTermVarnas(right.id, 0, listOf(entry.augment), sutra)
        entry.leftAs?.toVarnas()?.let { target ->
            // The sūtra's first word drops its last sound (तद् → त, बृहत् → बृह) or shortens it (मा → म).
            state = if (target.size < left.varnas.size && left.varnas.take(target.size) == target)
                state.deleteTermVarnas(left.id, target.size, left.varnas.size - target.size, sutra)
            else state.replaceTermVarna(left.id, target.lastIndex, listOf(target.last()), sutra)
        }
        return DerivationChange(state, "$number gives ${entry.leftAs ?: left.surface} + सुट् + ${right.surface}.")
    }
}
