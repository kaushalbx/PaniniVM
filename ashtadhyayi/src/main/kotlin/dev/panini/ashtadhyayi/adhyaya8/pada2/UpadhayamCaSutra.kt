package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** 8.2.78 उपधायां च: the इ or उ before a र् or व् that is a root's penultimate, with a consonant after it, lengthens: मूर्छति. */
object UpadhayamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.78", text = "उपधायां च",
    hindiExplanation = "धातु की उपधा में हल्-पर र् या व् हो तो उससे पूर्व इक् को दीर्घ होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820078,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val long = mapOf<Varna, Svara>(Svara.I to Svara.II, Svara.U to Svara.UU)

    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        // कीर्त् of कॄत् has its इर् from 7.1.101: कीर्तयति.
        if (root.sourceDhatuId == "10.0155") {
            val i = root.varnas.lastIndex - 2
            return (root to i).takeIf { i > 0 && root.varnas[i] == Svara.I && root.varnas[i + 1] == Vyanjana.RA }
        }
        val source = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceVarnas } ?: return null
        // The root's own cluster, as taught: the कुर् of कृ never qualifies.
        if (source.size < 3 || source[source.lastIndex - 1] !in setOf<Varna>(Vyanjana.RA, Vyanjana.VA) ||
            source.last() !is Vyanjana || source[source.lastIndex - 2] !in long) return null
        val at = source.lastIndex - 2
        val v = root.varnas
        val matched = (0..v.size - source.size).lastOrNull { v.subList(it, it + source.size) == source } ?: return null
        return root to matched + at
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, at) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(root.id, at, listOf(long.getValue(root.varnas[at])), sutra),
            "8.2.78 lengthens the vowel before the root's penultimate र्/व्.")
    }
}
