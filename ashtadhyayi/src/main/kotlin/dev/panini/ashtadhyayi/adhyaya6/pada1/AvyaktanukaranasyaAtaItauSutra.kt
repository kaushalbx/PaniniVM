package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.98 अव्यक्तानुकरणस्यात इतौ: the अत् of an imitation of an inarticulate sound, before इति, and that इ take the
 * following vowel as one substitute (पररूप). Kāśikā: पटत् + इति = पटिति, घटत् + इति = घटिति. The single इ is
 * written on the left pada (6.1.85 अन्तादिवच्च), so the ट् before it is not pada-final and 8.2.39 does not act.
 */
object AvyaktanukaranasyaAtaItauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.98",
    text = "अव्यक्तानुकरणस्यात इतौ",
    hindiExplanation = "अव्यक्त ध्वनि के अनुकरण के अत् और इति के इ के स्थान पर पररूप एकादेश होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610098,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = anukaranaItiBoundary(context, sutra, amredita = false) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, right) = requireNotNull(anukaranaItiBoundary(context, sutra, amredita = false))
        val state = context.replaceTermVarnaRange(left.id, left.varnas.size - 2, 2, listOf(Svara.I), emptyMap(), sutra)
            .deleteTermVarnas(right.id, 0, 1, sutra)
        return DerivationChange(state, "6.1.98: पररूप of अत् and इ — ${left.surface} + इति.")
    }
}
