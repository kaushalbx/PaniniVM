package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.30 यङि च (with 7.4.29 अर्तिसंयोगाद्योः): before यङ् a root that begins with a conjunct and ends in ऋ takes guṇa:
 * सास्मर्यते.
 *
 * Vārttika: `HanterHimsayamGhniVartika`.
 */
object YangiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.30",
    text = "यङि च",
    hindiExplanation = "यङ् परे रहते संयोगादि ऋकारान्त अङ्ग को गुण होता है, जैसे सास्मर्यते।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740030,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rtBeforeYang()?.takeIf { takesArtiGuna(it) }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.A, Vyanjana.RA), sutra),
            "7.4.30 gives guṇa to the final ऋ before यङ्.")
    }
}
