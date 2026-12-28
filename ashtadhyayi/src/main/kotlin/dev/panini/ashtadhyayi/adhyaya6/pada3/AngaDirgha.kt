package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** A sūtra of 6.3.118–6.3.120, 6.3.131 and 6.3.132: the short vowel that ends the stem is long before the [affixes] (none named: a case ending), in the sense stated ([senses]). */
abstract class AngaDirghaSutra(number: String, text: String, hindiExplanation: String, kramaValue: Int,
    private val affixes: Set<String>, private val senses: Set<DerivationalEnvironment> = emptySet()) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindiExplanation,
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = kramaValue,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    protected abstract fun fits(state: DerivationState, stem: DerivationTerm): Boolean

    private fun stem(state: DerivationState): DerivationTerm? {
        if (sutra in state.appliedSutras || senses.isNotEmpty() && senses.none { it in state.context.environments }) return null
        val stem = state.terms.getOrNull(state.terms.size - 2)?.takeIf { it.kind == TermKind.PRATIPADIKA && it.varnas.lastOrNull() in dirghaOf } ?: return null
        val affix = state.terms.last()
        return stem.takeIf { affix.kind == TermKind.PRATYAYA && (if (affixes.isEmpty()) state.effectiveContext.rupa.vibhakti != null else affix.upadesha in affixes) && fits(state, it) }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(dirghaOf.getValue(stem.varnas.last())), sutra), "$number lengthens the last vowel of ${stem.surface}.")
    }
}
