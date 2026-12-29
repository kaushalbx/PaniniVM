package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.matchesAffix
import dev.panini.core.TingAffix
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.OrthographicSign
import dev.panini.shiksha.OrthographicSignPlacement
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.109: eṅaḥ padāntādati.
 * When a pada-final 'e' or 'o' (Eṅ) is followed by short 'a' (at),
 * a single substitute of the former (pūrvarūpa) replaces both.
 */
object EngahPadantadatiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.109",
    text = "एङः पदान्तादति",
    hindiExplanation = "पदान्त एङ् (ए, ओ) के बाद ह्रस्व अकार आने पर पूर्वरूप एकादेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610109,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        return boundary(context) != null
    }

    private fun boundary(context: DerivationState): Int? =
        context.wordBoundaries().firstOrNull { eligible(context, context.terms[it], context.terms[it + 1]) }

    private fun eligible(context: DerivationState, left: DerivationTerm, right: DerivationTerm): Boolean {
        if (context.isBlockedAtBoundary(sutra, left.id, right.id)) return false
        if (context.effectiveContext.rupa.lakara in setOf(
                Lakara.LANG,
                Lakara.LRNG,
                Lakara.LUNG,
                Lakara.LING,
            ) &&
            right.matchesAffix(TingAffix.MIP) && "3.4.101" in context.appliedSutras
        ) return false

        // 1. Left term must be a 'pada' (per 1.4.14)
        val isPada = context.samjnas.any { it.targetId == left.id && it.samjna == Samjna.PADA }
        if (!isPada) return false

        // 2. Left term must end in 'e' or 'o' (Eṅ)
        val last = left.varnas.lastOrNull()
        if (last !in setOf(Svara.E, Svara.O)) return false

        // 3. Right term must start with short 'a'
        return right.varnas.firstOrNull() == Svara.A
    }

    override fun apply(context: DerivationState): DerivationChange {
        val terms = context.terms
        val index = requireNotNull(boundary(context))
        val left = terms[index]
        val right = terms[index + 1]

        // Pūrvarūpa: the first vowel stays, the second disappears (represented by avagraha in modern script)
        val deleted = context.deleteTermVarnas(right.id, 0, 1, sutra)

        return DerivationChange(
            state = deleted.addTermOrthographicSign(
                right.id, OrthographicSignPlacement(OrthographicSign.AVAGRAHA, 0),
            ).boundarySettled(),
            explanation = "6.1.109: Pūrvarūpa substitution for final ${left.varnas.last().devanagari} + अ."
        )
    }
}
