package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.23 श्नान्नलोपः: अनक्ति, भनक्ति, हिनस्ति (Kāśikā).
 */
object ShnanNalopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.23",
    text = "श्नान्नलोपः",
    hindiExplanation = "श्नम् के बाद नकार का लोप होता है: हिनस्ति, भनक्ति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640023,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val nasals = setOf(Vyanjana.NA, Vyanjana.NYA, Vyanjana.NGA, Vyanjana.MA, Vyanjana.NNA, Ayogavaha.ANUSVARA)

    private fun site(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (sutra in context.appliedSutras) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && "1.1.47" in it.establishedBySutras && it.gana == DhatuGana.RUDHADI } ?: return null
        val at = (2 until root.varnas.lastIndex).firstOrNull { i -> root.varnas[i - 2] in setOf(Vyanjana.NA, Vyanjana.NNA) && root.varnas[i - 1] == Svara.A && root.varnas[i] in nasals }
        return at?.let { root to it }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, at) = requireNotNull(site(context))
        return DerivationChange(context.deleteTermVarnas(root.id, at, 1, sutra), "6.4.23 drops the nasal after श्नम्.")
    }
}
