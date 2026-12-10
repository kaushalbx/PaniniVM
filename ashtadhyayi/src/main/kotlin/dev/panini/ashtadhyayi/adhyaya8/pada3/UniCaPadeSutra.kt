package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.*
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.21 उञि च पदे: after अ/आ, a pada-final य्/व् is dropped before the pada उञ् (the nipāta उ). Unlike 8.3.19
 * the lopa is not Śākalya's option. Kāśikā: स उ एकविंशवर्तनिः, स उ एकाग्निः; पदे excludes तन्त्रयुतम्.
 */
object UniCaPadeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.21", text = "उञि च पदे", hindiExplanation = "अवर्ण के बाद पदान्त य्/व् का उञ् पद परे होने पर लोप होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 3, optional = false,
    kramaValue = 830021, role = SutraRole.Vidhi, action = SutraAction.LOPA,
    scope = SutraScope.PADA_BOUNDARY, stage = SutraStage.SANDHI,
), DerivationSutra {
    /** The pada उञ्: the nipāta उ, known by its saṃjñā, not by its one letter. */
    internal fun isUn(context: DerivationState, term: dev.panini.derivation.DerivationTerm) =
        term.varnas == listOf(Svara.U) && context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.NIPATA }

    private fun boundary(context: DerivationState): Int? = (0 until context.terms.size - 1).firstOrNull { i ->
        val left = context.terms[i]
        val right = context.terms[i + 1]
        left.formedPadaRupa != null && right.formedPadaRupa != null &&
            context.samjnas.any { it.targetId == left.id && it.samjna == Samjna.PADA } &&
            left.varnas.lastOrNull() in setOf(Vyanjana.YA, Vyanjana.VA) &&
            left.varnas.dropLast(1).lastOrNull() in setOf(Svara.A, Svara.AA) && isUn(context, right)
    }

    override fun matches(context: DerivationState) = boundary(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(boundary(context))
        val left = context.terms[index]
        val right = context.terms[index + 1]
        var state = context.replaceTermVarna(left.id, left.varnas.lastIndex, emptyList(), sutra)
        for (rule in listOf("6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.101"))
            state = state.blockAtBoundary(rule, left.id, right.id, sutra)
        return DerivationChange(state, "8.3.21: y/v-lopa before the pada उञ्.")
    }
}
