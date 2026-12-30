package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.2 हलः (with 6.4.1 अङ्गस्य and 6.3.111's दीर्घः): an aṅga ending in a samprasāraṇa vowel that follows a
 * consonant of the aṅga lengthens that vowel: ह्वे → हु → हूत, व्ये → वि → वीत, श्वि → शु → शून. वे → उत has no
 * consonant before the vowel and stays short.
 */
object HalahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.2", text = "हलः",
    hindiExplanation = "अङ्ग के अवयव हल् से परे जो सम्प्रसारण, तदन्त अङ्ग को दीर्घ होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640002,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val lengthened = mapOf(Svara.I to Svara.II, Svara.U to Svara.UU, Svara.R to Svara.RR)

    private fun target(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        val last = root.varnas.lastIndex
        if (last < 1 || root.varnas[last - 1] !is Vyanjana || root.varnas[last] !in lengthened) return null
        val fromSamprasarana = context.substitutions.any {
            it.targetId == root.id && it.sutra in setOf("6.1.15", "6.1.16", "6.1.23", "6.1.24", "6.1.25", "6.1.26") && it.sourceVarnaIndex == last &&
                it.replacementVarnas.singleOrNull() == root.varnas[last]
        }
        return root.takeIf { fromSamprasarana }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(target(context))
        val vowel = root.varnas.last() as Svara
        return DerivationChange(
            context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(lengthened.getValue(vowel)), sutra),
            "6.4.2 lengthens the aṅga-final samprasāraṇa vowel after a consonant.",
        )
    }
}
