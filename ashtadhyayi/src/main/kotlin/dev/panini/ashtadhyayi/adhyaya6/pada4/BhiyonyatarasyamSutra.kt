package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.115 भियोऽन्यतरस्याम्: the ई of भी is optionally इ there: बिभितः or बिभीतः; but बिभ्यति, बिभेति (Kāśikā).
 */
object BhiyonyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.115",
    text = "भियोऽन्यतरस्याम्",
    hindiExplanation = "हलादि कित्-ङित् सार्वधातुक परे भी को विकल्प से इकार होता है: बिभितः, बिभीतः।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640115,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        if (listOf("6.4.112", "6.4.113", "6.4.114", "6.4.115", "6.4.116", "6.4.117", "6.4.118").any { it in context.appliedSutras } || "6.4.1" !in context.activeAdhikaras || !context.isAbhyasta()) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "03.0002" } ?: return null
        return root.takeIf { it.varnas.lastOrNull() in setOf(Svara.AA, Svara.II) && isKngitSarvadhatuka(context, it) && nextInitial(context, it) is Vyanjana }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.I), sutra), "6.4.115 gives भी a short इ.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.4.115 declined: भी keeps its ई.", applied = false))
}
