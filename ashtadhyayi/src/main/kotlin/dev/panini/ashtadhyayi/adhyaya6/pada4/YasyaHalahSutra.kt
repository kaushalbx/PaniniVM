package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.49 यस्य हलः: after a consonant the whole य is dropped before an ārdhadhātuka: बेभिदिता, जागदिषीष्ट, बेभिदाञ्चक्रे; but
 * लोलूयिता after a vowel (Kāśikā). Applied to यङ्.
 */
object YasyaHalahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.49",
    text = "यस्य हलः",
    hindiExplanation = "हल् से परे 'य' का आर्धधातुक परे रहते लोप होता है: बेभिदिता।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640049,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
    blocks = setOf("6.4.48"),
), DerivationSutra {
    private fun yang(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "यङ्" && it.varnas == listOf(Vyanjana.YA, Svara.A) }
        // The आ of 6.4.43 leaves no consonant before य: सासायिता.
        if ("6.4.43" in context.appliedSutras) return null
        // The doubling comes first: बाभ्राज्यते, पापच्याम्.
        if (index < 2 || context.terms.none { it.id == "abhyasa" }) return null
        // Where 6.4.48 has dropped the root's own अ, a consonant stands before य: सोसूत्रिता.
        val last = context.terms[index - 1].varnas.lastOrNull()
        if (last !is Vyanjana && !(last == Svara.A && "6.4.48" in context.appliedSutras)) return null
        val next = context.terms.getOrNull(index + 1) ?: return null
        return context.terms[index].takeIf { next.id == "it-agama" || next.upadesha == "आम्" || next.id == "krt" && !next.itProcessingPending && next.varnas.isNotEmpty() /* यायजूक, सासहि */ }
    }

    override fun matches(context: DerivationState) = yang(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.deleteTermVarnas(requireNotNull(yang(context)).id, 0, 2, sutra).copy(stage = DerivationStage.ANGAKARYA),
        "6.4.49 drops य after a consonant before an ārdhadhātuka affix.")
}
