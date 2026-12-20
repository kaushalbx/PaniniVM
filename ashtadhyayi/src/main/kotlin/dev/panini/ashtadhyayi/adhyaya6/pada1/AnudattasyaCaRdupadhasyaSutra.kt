package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.59 अनुदात्तस्य चर्दुपधस्यान्यतरस्याम्: a root taught anudātta with ऋ as its upadhā optionally takes अम् before a
 * jhal-initial affix that is not kit: त्रप्ता, द्रप्ता, beside तर्प्ता, दर्प्ता (Kāśikā).
 */
object AnudattasyaCaRdupadhasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.59",
    text = "अनुदात्तस्य चर्दुपधस्यान्यतरस्याम्",
    hindiExplanation = "उपदेश में अनुदात्त ऋकारोपध धातु को झलादि अकित् प्रत्यय परे विकल्प से अम् होता है: त्रप्ता, तर्प्ता।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610059,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    /** तृप्, दृप् (रधादि, taught anudātta for this rule: Kāśikā), सृप्, स्पृश्, मृश्, कृष्. */
    private val roots = setOf("तृपँ", "दृपँ", "सृपॢँ", "स्पृशँ", "मृशँ", "कृषँ")

    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        val listed = root.listedRoot() ?: return null
        if (listed.upadesha !in roots || listed.itStatus == ItStatus.SET || root.varnas.getOrNull(root.varnas.lastIndex - 1) != Svara.R) return null
        return root.takeIf { SrjidrsorJhalyAmAkitiSutra.jhaladiAkit(context, it) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Vyanjana.RA, Svara.A), sutra),
            "6.1.59 adds अम् to ${root.surface}; with 6.1.77 its ऋ is र.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.59 declined: no अम्.", applied = false))
}
