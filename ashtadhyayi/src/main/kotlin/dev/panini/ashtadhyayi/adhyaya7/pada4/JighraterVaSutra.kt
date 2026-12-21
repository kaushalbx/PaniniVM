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
 * 7.4.6 जिघ्रतेर्वा: the same for घ्रा, optionally: अजिघ्रिपत् or अजिघ्रपत्.
 */
object JighraterVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.6",
    text = "जिघ्रतेर्वा",
    hindiExplanation = "णि और चङ् परे होने पर घ्रा की उपधा को विकल्प से इकार होता है: अजिघ्रिपत्, अजिघ्रपत्।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 4,
    optional = true,
    kramaValue = 740006,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** The root after 7.4.1 has shortened its upadhā before णि and चङ्: स्थप्, घ्रप्. */
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "3.1.48" !in context.appliedSutras || "7.4.1" !in context.appliedSutras) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "01.1075" }
            ?.takeIf { it.varnas.size >= 2 && it.varnas[it.varnas.lastIndex - 1] == Svara.A }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.I), sutra),
            "7.4.6 makes the upadhā of ${root.surface} इ before णि and चङ्.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.4.6 declined: अजिघ्रपत्.", applied = false))
}
