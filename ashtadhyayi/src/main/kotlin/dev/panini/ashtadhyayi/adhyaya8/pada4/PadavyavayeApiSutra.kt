package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.38 पदव्यवायेऽपि: with a whole pada between the र्/ष् and the न, the न stays: माषकुम्भवापेन, चतुरङ्गयोगेन.
 */
object PadavyavayeApiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.38",
    text = "पदव्यवायेऽपि",
    hindiExplanation = "बीच में कोई पद आ जाए, तो भी न् को ण् नहीं होता, जैसे माषकुम्भवापेन।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840038,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState): Pair<DerivationTerm, Int>? {
        if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
        val sounded = state.terms.filter { it.varnas.isNotEmpty() }
        for (i in sounded.indices) for (j in i + 2..sounded.lastIndex) {
            val right = sounded[j]
            if (sutra in right.establishedBySutras) continue
            // The r/ṣ of member i would reach the न of member j but for the pada between.
            if (reachedMemberNa(sounded[i], right) != null && sounded.subList(i + 1, j).all { it.varnas.all(::passesNatva) })
                return right to requireNotNull(reachedMemberNa(sounded[i], right))
        }
        return null
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (term, index) = requireNotNull(site(context))
        return DerivationChange(context.retainTermVarna(term.id, index, Vyanjana.NA, sutra), "8.4.38: the न stays.")
    }
}
