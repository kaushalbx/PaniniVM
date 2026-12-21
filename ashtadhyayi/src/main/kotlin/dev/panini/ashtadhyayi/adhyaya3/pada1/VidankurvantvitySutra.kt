package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.41 विदाङ्कुर्वन्त्वित्यन्यतरस्याम्: given whole are आम् after विद् in लोट्, no guṇa, luk of the लोट्, and कृ with लोट् after it: विदाङ्करोतु, विदाङ्कुर्वन्तु beside वेत्तु, विदन्तु.
 * The इति shows that every person and number is meant (Kāśikā).
 */
object VidankurvantvitySutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.41",
    text = "विदाङ्कुर्वन्त्वित्यन्यतरस्याम्",
    hindiExplanation = "विद् का लोट् विकल्प से विदाम् + कृ के रूप में बनता है: विदाङ्कुर्वन्तु, विदन्तु।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310041,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.effectiveContext.rupa.lakara == Lakara.LOT &&
        context.effectiveContext.requestedSanadi.isEmpty() && !context.isBhavaKarman() && context.terms.any { it.sourceDhatuId == "02.0059" } &&
        context.terms.size == 2 && context.terms.last().sourceTingAffix?.pada == PadaType.PARASMAIPADA

    override fun apply(context: DerivationState): DerivationChange {
        val ending = context.terms.last()
        return DerivationChange(context.insertBeforeTingOrLingAugment(DerivationTerm("am", "आम्", TermKind.PRATYAYA, upadesha = "आम्", createdBySutra = sutra))
            .removeTerm(ending.id, sutra), "3.1.41 gives विदाम्, to which the लोट् of कृ is added.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.41 declined: विद् takes its लोट् endings.", applied = false))
}
