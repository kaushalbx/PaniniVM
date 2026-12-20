package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.37 दयायासश्च: दय्, अय् and आस् take आम् before लिट्: दयाञ्चक्रे, पलायाञ्चक्रे, आसाञ्चक्रे (Kāśikā).
 */
object DayayasashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.37",
    text = "दयायासश्च",
    hindiExplanation = "दय्, अय् और आस् से लिट् परे आम् होता है: दयाञ्चक्रे, पलायाञ्चक्रे, आसाञ्चक्रे।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310037,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    internal fun governs(root: DerivationTerm) = root.sourceDhatuId in setOf("01.0553", "01.0546", "02.0011")

    override fun matches(context: DerivationState): Boolean =
        context.meansLit && context.terms.any { it.kind == TermKind.DHATU && it.id != "abhyasa" && governs(it) } &&
            context.allEffectiveTerms.none { it.upadesha == "आम्" }

    override fun apply(context: DerivationState) =
        DerivationChange(context.insertBeforeTingOrLingAugment(DerivationTerm("am", "आम्", TermKind.PRATYAYA, upadesha = "आम्")), "3.1.37 adds आम् before लिट्.")
}
