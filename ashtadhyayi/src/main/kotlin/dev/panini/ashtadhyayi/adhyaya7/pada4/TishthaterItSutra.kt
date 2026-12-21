package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.5 तिष्ठतेरित्: before णि and चङ् the upadhā of स्था becomes इ: अतिष्ठिपत्, अतिष्ठिपताम्.
 */
object TishthaterItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.5",
    text = "तिष्ठतेरित्",
    hindiExplanation = "णि और चङ् परे होने पर स्था की उपधा को इकार होता है: अतिष्ठिपत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740005,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** The root after 7.4.1 has shortened its upadhā before णि and चङ्: स्थप्, घ्रप्. */
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "3.1.48" !in context.appliedSutras || "7.4.1" !in context.appliedSutras) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "01.1077" }
            ?.takeIf { it.varnas.size >= 2 && it.varnas[it.varnas.lastIndex - 1] == Svara.A }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.I), sutra),
            "7.4.5 makes the upadhā of ${root.surface} इ before णि and चङ्.")
    }
}
