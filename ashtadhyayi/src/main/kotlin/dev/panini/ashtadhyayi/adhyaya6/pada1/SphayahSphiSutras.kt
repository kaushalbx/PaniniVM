package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.KrtAffix
import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/**
 * A root replaced as a whole before the niṣṭhā (क्त, क्तवतु). With an upasarga the Kāśikā gives the unreplaced root
 * (प्रस्फायित is 6.1.23's option; प्रप्यान), so only the bare root is taken here.
 */
abstract class NisthaRootSubstitute(
    number: String, text: String, hindiExplanation: String, kramaValue: Int,
    private val upadesha: String, private val substitute: List<Varna>,
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindiExplanation,
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = kramaValue,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return null
        if (root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } != upadesha) return null
        if (root.varnas == substitute) return null
        if (context.terms.take(index).any { SamjnaAssignment(it.id, Samjna.UPASARGA) in context.samjnas }) return null
        val affix = context.terms.drop(index + 1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return null
        return root.takeIf { affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, substitute, emptyMap(), sutra),
            "$sutra replaces the root before the niṣṭhā.",
        )
    }
}

/** 6.1.22 स्फायः स्फी निष्ठायाम्: स्फाय् becomes स्फी before the niṣṭhā: स्फीतः. */
object SphayahSphiSutra : NisthaRootSubstitute(
    "6.1.22", "स्फायः स्फी निष्ठायाम्", "निष्ठा परे होने पर स्फाय् को स्फी आदेश होता है।", 610022,
    "स्फायीँ", listOf(Vyanjana.SA, Vyanjana.PHA, Svara.II),
)

/** 6.1.28 प्यायः पी (in 6.1.22's निष्ठायाम्): प्याय् becomes पी, and 8.2.45 ओदितश्च gives न: पीनम्. */
object PyayahPiSutra : NisthaRootSubstitute(
    "6.1.28", "प्यायः पी", "निष्ठा परे होने पर प्याय् को पी आदेश होता है।", 610028,
    "ओँप्यायीँ", listOf(Vyanjana.PA, Svara.II),
)
