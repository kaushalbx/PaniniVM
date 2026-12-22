package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.18 स्वापेश्चङि: स्वप् with णिच् takes samprasāraṇa before चङ्: असूषुपत्; but स्वाप्यते, स्वापितः (Kāśikā). It comes before the
 * doubling; then 7.3.86 gives guṇa, 7.4.1 shortens it, and 7.4.94 lengthens the abhyāsa.
 */
object SvapeshCangiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.18",
    text = "स्वापेश्चङि",
    hindiExplanation = "चङ् परे रहते णिजन्त स्वप् को सम्प्रसारण होता है: असूषुपत्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610018,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.terms.any { it.id == "abhyasa" }) return null
        if (context.terms.none { it.upadesha == "चङ्" && !it.itProcessingPending } || context.terms.none { it.matchesAffix(SanadiAffix.NIC) }) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId == "02.0063" && it.varnas.getOrNull(1) == Vyanjana.VA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 2, listOf(Svara.U), emptyMap(), sutra),
            "6.1.18 gives samprasāraṇa to स्वप् before चङ्, and 6.1.108 joins its vowels.")
    }
}
