package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.9 काम्यच्च: काम्यच् too, after a noun, for wishing it for oneself: पुत्रकाम्यति, पुत्रकाम्या.
 */
object KamyacCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.9",
    text = "काम्यच्च",
    hindiExplanation = "अपने लिए इच्छा अर्थ में सुबन्त से काम्यच् भी होता है।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310009,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) =
        "काम्यच्" in context.context.requestedSanadi && context.terms.singleOrNull()?.kind == TermKind.PRATIPADIKA

    override fun apply(context: DerivationState) = DerivationChange(context.addTerm(DerivationTerm("kamyac", "काम्यच्", TermKind.PRATYAYA, upadesha = "काम्यच्",
        createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)).copy(stage = DerivationStage.PRATYAYA_SELECTED),
        "3.1.9 introduces काम्यच् after ${context.terms.single().surface}.")}
