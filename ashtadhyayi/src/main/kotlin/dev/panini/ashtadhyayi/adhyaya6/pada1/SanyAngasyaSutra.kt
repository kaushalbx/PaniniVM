package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAnyAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.9: सन्यङ्गोः.
 * Performs root reduplication before the desiderative 'सन्' or frequentative 'यङ्' suffix.
 */
object SanyAngasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.9",
    text = "सन्यङ्गोः",
    hindiExplanation = "सन् तथा यङ् परे होने पर अनभ्यास अङ्ग का द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610009,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val pratyaya = context.terms.lastOrNull {
            it.kind == TermKind.PRATYAYA && it.matchesAnyAffix(SanadiAffix.SAN, SanadiAffix.YANG)
        } ?: context.droppedTerms.lastOrNull { it.upadesha == "यङ्" && it.droppedBySutra == "2.4.74" } ?: return false
        val hasAbhyasa = context.terms.any { it.id == "abhyasa" }
        // A vowel-initial root doubles its second syllable instead (6.1.2 अजादेर्द्वितीयस्य: ओचिखिषति).
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        return !hasAbhyasa && root.varnas.firstOrNull() is dev.panini.shiksha.Vyanjana
    }

    override fun apply(context: DerivationState): DerivationChange {
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        if (rootIndex < 0) return DerivationChange(context, "No root found for reduplication.")
        val root = context.terms[rootIndex]

        // As in लिट् (6.1.8): the whole root is copied, and 7.4.59 ff. shape the abhyāsa.
        val abhyasaSurface = root.surface
        val abhyasaTerm = DerivationTerm(
            id = "abhyasa",
            surface = abhyasaSurface,
            kind = TermKind.DHATU,
            upadesha = root.upadesha,
            createdBySutra = sutra,
        )

        val newTerms = context.terms.take(rootIndex) + abhyasaTerm + context.terms.drop(rootIndex)
        return DerivationChange(
            state = context.copy(
                terms = newTerms,
                stage = maxOf(context.stage, DerivationStage.ANGAKARYA),
            ),
            explanation = "6.1.9 performs reduplication of ${root.surface} into abhyāsa $abhyasaSurface."
        )
    }
}
