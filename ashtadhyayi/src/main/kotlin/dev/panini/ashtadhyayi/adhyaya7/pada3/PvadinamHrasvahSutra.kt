package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.sutra.*

/**
 * 7.3.80 प्वादीनां ह्रस्वः — the kryādi roots from पूञ् to the गणपाठ's वृत् (9.14–9.40) shorten their vowel before a śit
 * affix, here श्ना: पुनाति, लुनाति, स्तृणाति. Some extend the list to the end of the gaṇa (Kāśikā); that is not followed.
 */
object PvadinamHrasvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.80", text = "प्वादीनां ह्रस्वः",
    hindiExplanation = "पू आदि क्र्यादि धातुओं को शित् प्रत्यय परे ह्रस्व होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730080,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val short = mapOf<Varna, Varna>(Svara.II to Svara.I, Svara.UU to Svara.U, Svara.RR to Svara.R)

    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return null
        val id = root.sourceDhatuId ?: return null
        if (!id.startsWith("09.") || id.substringAfter('.').toInt() !in 14..40) return null
        if (root.varnas.lastOrNull() !in short) return null
        return root.takeIf { context.terms.drop(index + 1).any { it.matchesUpadesha("श्ना") } }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        // Recorded on the root, so that जि (shortened from the जी of 6.4.2) is not taken for the जि before it.
        val shortened = context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(short.getValue(root.varnas.last())), sutra)
        val marked = shortened.terms.first { it.id == root.id }.let { it.copy(establishedBySutras = it.establishedBySutras + sutra) }
        return DerivationChange(shortened.replaceTerm(root.id, marked),
            "7.3.80 shortens the vowel of a प्वादि root before श्ना.")
    }
}
