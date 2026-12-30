package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 4.1.21 द्विगोः: a द्विगु stem in अ takes ङीप् in the feminine: पञ्चपूली, त्रिलोकी. The caller states that the stem is a द्विगु.
 */
object DvigohSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.21",
    text = "द्विगोः",
    hindiExplanation = "अदन्त द्विगु से स्त्रीलिङ्ग में ङीप् होता है।",
    type = SutraType.APAVADA,
    chapter = 4,
    pada = 1,
    optional = false,
    kramaValue = 410021,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.PRATYAYA_SELECTION,
    blocks = setOf("4.1.4"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val stem = context.terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA } ?: return false
        return stem.varnas.lastOrNull() == Svara.A && stem.asksFor(Samjna.NIP, context) && !stem.isAjadi() &&
            context.context.has(DerivationalEnvironment.DVIGU)
    }

    override fun apply(context: DerivationState) = DerivationChange(context.addTerm(DerivationTerm("nip_pratyaya", "ङीप्", TermKind.PRATYAYA, upadesha = "ङीप्",
        createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)).copy(stage = DerivationStage.PRATYAYA_SELECTED), "4.1.21 gives ङीप् after a द्विगु.")
}
