package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.82 स्तम्भुस्तुम्भुस्कम्भुस्कुम्भुस्कुञ्भ्यः श्नुश्च: स्तभ्नाति, स्तभ्नोति; स्कुनाति, स्कुनोति (Kāśikā).
 */
object StambhustumbhuSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.82",
    text = "स्तम्भुस्तुम्भुस्कम्भुस्कुम्भुस्कुञ्भ्यः श्नुश्च",
    hindiExplanation = "स्तम्भ्, स्तुम्भ्, स्कम्भ्, स्कुम्भ् और स्कु से श्ना के साथ श्नु भी होता है: स्तभ्नोति, स्तभ्नाति।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310082,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = !context.hasSanadyantaDhatu() && !context.hasArdhadhatukaTing() && !context.isBhavaKarman() &&
        context.terms.last().sourceTingAffix != null && context.allEffectiveTerms.none { it.matchesUpadesha("श्नु") || it.matchesUpadesha("श्ना") } &&
        context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("09.0006", "09.0007", "09.0008", "09.0009", "09.0010") }

    override fun apply(context: DerivationState) = DerivationChange(context.insertBeforeTingOrLingAugment(DerivationTerm("shnu", "श्नु", TermKind.PRATYAYA,
        upadesha = "श्नु", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "3.1.82 gives श्नु beside श्ना.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.82 declined: श्ना follows.", applied = false))
}
