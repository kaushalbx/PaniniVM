package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 4.4.110 भवे छन्दसि: in the Veda यत् means what is found there: मेघ्याय च विद्युत्याय च, and with 6.1.83's vārttika ह्रदय्या आपः.
 */
object BhaveChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.4.110",
    text = "भवे छन्दसि",
    hindiExplanation = "वेद में तत्र भव अर्थ में सप्तमीसमर्थ से यत् प्रत्यय होता है।",
    type = SutraType.APAVADA,
    chapter = 4,
    pada = 4,
    optional = false,
    kramaValue = 440110,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.UNSPECIFIED,
    blocks = setOf("4.3.53", "4.3.54", "4.2.114"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.context.has(DerivationalEnvironment.CHANDAS) &&
        HasRequestedMeaning(DerivationalMeaning.TATRA_BHAVA).matches(context) && context.terms.any { it.kind == TermKind.PRATIPADIKA } &&
        context.allEffectiveTerms.none { it.kind == TermKind.PRATYAYA }

    override fun apply(context: DerivationState) = DerivationChange(context.addTerm(DerivationTerm("yat-suffix", "यत्", TermKind.PRATYAYA,
        upadesha = "यत्", createdBySutra = number, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "4.4.110 introduces यत् for what is found there, in the Veda.")
}
