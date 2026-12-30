package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.Lakara
import dev.panini.core.Prayoga
import dev.panini.core.TingAffix
import dev.panini.derivation.*
import dev.panini.sutra.*

/** 3.1.66 चिण् भावकर्मणोः: in the passive and bhāve, च्लि becomes चिण् before त alone: अकारि, अलाभि. */
object CinBhavakarmanohSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.66", text = "चिण् भावकर्मणोः",
    hindiExplanation = "भाव और कर्म में 'त' परे रहते च्लि के स्थान पर चिण् होता है।",
    type = SutraType.APAVADA, chapter = 3, pada = 1, optional = false, kramaValue = 310066,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.appliedSutras.none { it in setOf("3.1.62", "3.1.63", "3.1.64", "3.1.65") } && context.effectiveContext.rupa.lakara == Lakara.LUNG &&
            context.effectiveContext.rupa.prayoga in setOf(Prayoga.KARMANI, Prayoga.BHAVE) &&
            context.terms.any { it.upadesha == "च्लि" } &&
            context.terms.lastOrNull()?.hasCurrentAffix(TingAffix.TA) == true

    override fun apply(context: DerivationState): DerivationChange {
        val cli = context.terms.first { it.upadesha == "च्लि" }
        return DerivationChange(
            context.replaceWholeAffix(cli.id, "चिण्", sutra, WholeAffixDesignationPolicy.FreshUpadesha, upadesha = "चिण्")
                .copy(stage = DerivationStage.PRATYAYA_SELECTED),
            "3.1.66 substitutes चिण् for च्लि in the passive before त.",
        )
    }
}
