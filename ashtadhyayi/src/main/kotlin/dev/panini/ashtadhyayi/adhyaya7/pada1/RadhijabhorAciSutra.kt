package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.61 रधिजभोरचि: रध् and जभ् take नुम् before a vowel-initial affix: रन्धयति, रन्धकः, जम्भयति; not रद्धा. The नुम्, being nitya,
 * comes before vṛddhi. 7.1.62 नेट्यलिटि रधेः keeps it from रध् before इट् outside लिट्: रधिता, but ररन्धिव (Kāśikā).
 */
object RadhijabhorAciSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.61",
    text = "रधिजभोरचि",
    hindiExplanation = "अजादि प्रत्यय परे रहते रध् और जभ् को नुम् आगम होता है: रन्धयति, जम्भयति; इडादि में रध् को केवल लिट् में।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710061,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.2.116"),
), DerivationSutra {
    /** रध् or जभ्: their लिट् endings are not kit, since with the नुम् they end in a conjunct (Kāśikā on 7.1.62). */
    internal fun isNumRoot(root: DerivationTerm) = root.listedRoot()?.upadesha in setOf("रधँ", "जभीँ", "जभँ")

    private fun root(context: DerivationState): DerivationTerm? {
        // रेधिवान् loses the नुम् again before the kit क्वसु (Kāśikā on 7.1.62), so it is not added there.
        if (sutra in context.appliedSutras || context.terms.any { it.matchesAffix(KrtAffix.KVASU) }) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
            ?.takeIf { isNumRoot(it) && it.varnas.size == 3 } ?: return null
        // The सीयुट् of āśīrliṅ has its इट् first: जम्भिषीष्ट.
        val setSiyut = context.effectiveContext.isAshirling && context.terms.getOrNull(context.terms.indexOf(root) + 1)?.let { it.id == "it-agama" && it.varnas == listOf(Svara.I) } == true
        if (!setSiyut && context.followingAffix(root)?.firstVarna !is Svara) return null
        return root.takeUnless { NetyalitiRadhehSutra.forbids(context, it) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.NA, root.varnas.last()), mapOf(1 to 0), sutra),
            "7.1.61 adds नुम् to ${root.surface} before a vowel.")
    }
}
