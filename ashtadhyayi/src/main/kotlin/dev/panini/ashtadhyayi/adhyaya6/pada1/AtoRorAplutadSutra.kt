package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.hasRutvaAt
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.113: ato roraplūtādaplute.
 * After a short 'a' (at), the substitute 'ru' (from 8.2.66) becomes 'u'
 * when followed by another short 'a' (at).
 */
object AtoRorAplutadSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.113",
    text = "अतो रोरप्लुतादप्लुते",
    hindiExplanation = "अप्लुतः अकार के बाद 'रु' को 'उ' आदेश होता है यदि बाद में भी अप्लुतः अकार हो।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610113,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.POST_RUTVA,
    nimittaScope = NimittaScope.BOTH
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        return !context.utvaAwaitsGuna() && context.wordBoundaries().any { eligible(context.terms[it], context.terms[it + 1]) }
    }

    private fun eligible(left: DerivationTerm, right: DerivationTerm): Boolean {
        // 1. Left term must end in repha produced from ru by इत्-processing.
        // 2. Preceded by short 'a'
        if (left.varnas.takeLast(2) != listOf(Svara.A, Vyanjana.RA)) return false
        if (!left.hasRutvaAt(left.varnas.lastIndex)) return false

        // 3. Followed by short 'a'
        return right.varnas.firstOrNull() == Svara.A
    }

    override fun apply(context: DerivationState): DerivationChange {
        val left = context.terms[context.wordBoundaries().first { eligible(context.terms[it], context.terms[it + 1]) }]
        // Replace 'r' with 'u'

        return DerivationChange(
            state = context.replaceTermVarna(left.id, left.varnas.lastIndex, listOf(Svara.U), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "6.1.113: Substituted 'u' for 'ru' between two short 'a's."
        )
    }
}
