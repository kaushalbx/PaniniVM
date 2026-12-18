package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.pratyahara.Pratyahara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.108 तयोर्य्वावचि संहितायाम्: the इ and उ of 8.2.107 become य् and व् before a vowel, in close contact.
 * Kāśikā: अग्ना३यिन्द्रम्, पटा३वुदकम्.
 */
object TayorYvavAciSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.108", text = "तयोर्य्वावचि संहितायाम्",
    hindiExplanation = "प्लुत एच् से बने इ और उ को अच् परे होने पर संहिता में क्रमशः य् और व् होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820108,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): DerivationTerm? = (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val term = state.terms[i]
        val next = state.terms[i + 1].varnas.firstOrNull()
        term.takeIf {
            term.varnas.lastOrNull() in setOf(Svara.I, Svara.U) && next != null && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AC, next) &&
                state.substitutions.any { it.targetId == term.id && it.sutra == "8.2.107" }
        }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        val semivowel = if (term.varnas.last() == Svara.I) Vyanjana.YA else Vyanjana.VA
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(semivowel), sutra),
            "8.2.108 makes the ${term.varnas.last().devanagari} of the split pluta ${semivowel.devanagari} before a vowel.")
    }
}
