package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.7 उर्ऋत्: अचीकृतत् or अचिकीर्तत्, अवीवृतत् or अववर्तत्, अमीमृजत् or अममार्जत् (Kāśikā). It sets aside इर्, अर् and आर्, though they are
 * conditioned by णि alone, so it is decided before them.
 */
object UrRtSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.7",
    text = "उर्ऋत्",
    hindiExplanation = "चङ्परक णि में उपधा के ऋवर्ण को विकल्प से ऋ ही रहता है: अचीकृतत्/अचिकीर्तत्, अवीवृतत्/अववर्तत्।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 4,
    optional = true,
    kramaValue = 740007,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (sutra in context.appliedSutras || "6.4.48" in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LUNG) return null
        if (context.effectiveContext.rupa.prayoga in setOf(Prayoga.KARMANI, Prayoga.BHAVE) || context.terms.any { it.id == "abhyasa" }) return null
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending }
        val root = context.terms.getOrNull(nic - 1)?.takeIf { it.kind == TermKind.DHATU && it.varnas.lastOrNull() is Vyanjana } ?: return null
        val at = root.varnas.lastIndex - 1
        return (root to at).takeIf { at >= 0 && root.varnas[at] in setOf(Svara.R, Svara.RR) }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, at) = requireNotNull(target(context))
        val explanation = "7.4.7 keeps the root's vowel as ऋ before णि with चङ्."
        return DerivationChange(if (root.varnas[at] == Svara.R) context.retainTermVarna(root.id, at, Svara.R, sutra)
            else context.replaceTermVarna(root.id, at, listOf(Svara.R), sutra), explanation)
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (root, at) = requireNotNull(target(state))
        if (NityamChandasyUrRtSutra.binds(state)) return listOf(NityamChandasyUrRtSutra.keep(apply(state)))
        // 7.1.101 waits for this choice, so its इर् is the other alternative: अचिकीर्तत्.
        if (root.varnas[at] == Svara.RR) return listOf(apply(state), DerivationChange(state.replaceTermVarna(root.id, at, listOf(Svara.I, Vyanjana.RA), "7.1.101"),
            "7.4.7 declined: 7.1.101 puts इर् for the ॠ."))
        return declinable(state)
    }

    private fun declinable(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.4.7 declined: इर्, अर् or आर् follows.", applied = false))
}
