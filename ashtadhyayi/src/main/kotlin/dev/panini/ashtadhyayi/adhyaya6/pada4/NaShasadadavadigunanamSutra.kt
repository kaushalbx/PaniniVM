package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.126 न शसददवादिगुणानाम्: शस्, दद्, the व-initial roots and an अ made by guṇa do not take the ए of 6.4.120–6.4.121:
 * विशशसतुः, दददे, ववमतुः, विशशरतुः, लुलविथ (Kāśikā).
 */
object NaShasadadavadigunanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.126",
    text = "न शसददवादिगुणानाम्",
    hindiExplanation = "शस्, दद्, वकारादि धातुओं को तथा गुण से बने अकार को एत्व और अभ्यासलोप नहीं होता: विशशसतुः, ववमतुः।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640126,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** [root], otherwise fit for 6.4.120–121, is one this rule keeps out. */
    internal fun forbids(root: DerivationTerm): Boolean {
        val entry = root.listedRoot()
        return root.varnas.firstOrNull() == Vyanjana.VA || entry?.sourceSurface in setOf("शस्", "दद्") ||
            entry != null && entry.sourceVarnas.getOrNull(1) != Svara.A
    }

    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || !context.etvaAffix() || !AtaEkahalmadhyeAnadesaderLitiSutra.shape(context)) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
            // तॄ and जॄ are named by 6.4.122 and 6.4.124 in spite of their guṇa.
            ?.takeIf { forbids(it) && it.listedRoot()?.upadesha !in setOf("तॄ", "जॄष्", "जॄ") }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.retainTermVarna(root.id, 1, Svara.A, sutra), "6.4.126: the अ and the abhyāsa stay.")
    }
}
