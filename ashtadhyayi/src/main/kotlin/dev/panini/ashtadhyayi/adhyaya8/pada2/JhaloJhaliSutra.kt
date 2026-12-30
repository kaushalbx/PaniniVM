package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** The सिच् or the āśīrliṅ सुट् (3.4.107), the two स् that 8.2.26 can drop. */
private fun DerivationState.jhalSIndex(): Int = liveSicIndex().takeIf { it >= 0 } ?: terms.indexOfFirst { it.id == "lin-sut" && it.varnas.isNotEmpty() }

/**
 * 8.2.26 झलो झलि: सिच् drops between a झल् and a झल्: अच्छैत्+स्+ताम् → अच्छैत्ताम्, अभैत्त. After a vowel or र्
 * it stays: अनैष्टाम्, अकार्ष्टाम्.
 */
object JhaloJhaliSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.26",
    text = "झलो झलि",
    hindiExplanation = "झल् से परे सकार का झल् परे होने पर लोप होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820026,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    /** भस् that has lost its अ by 6.4.100 has its स् between two झल् sounds: बब्धाम्. */
    private fun bhas(context: DerivationState) = context.verbalRoot()?.takeIf { "6.4.100" in context.appliedSutras && it.varnas == listOf(Vyanjana.BHA, Vyanjana.SA) && context.terms.last().varnas.firstOrNull() in jhal }

    override fun matches(context: DerivationState): Boolean {
        if (bhas(context) != null) return true
        val index = context.jhalSIndex()
        if (index <= 0 || index == context.terms.lastIndex) return false
        if (context.angaWorkPending()) return false
        if (context.terms[index].varnas != listOf(Vyanjana.SA) && context.terms[index].varnas != listOf(Vyanjana.SSA)) return false
        val before = context.terms.subList(0, index).lastOrNull { it.varnas.isNotEmpty() }?.varnas?.lastOrNull()
        val after = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull()
        return before in jhal && after in jhal
    }

    override fun apply(context: DerivationState): DerivationChange {
        bhas(context)?.let { return DerivationChange(context.deleteTermVarnas(it.id, 1, 1, sutra), "8.2.26 drops the स् between two झल् sounds.") }
        val sic = context.terms[context.jhalSIndex()]
        return DerivationChange(context.removeTerm(sic.id, sutra),
            "8.2.26 drops ${sic.upadesha} between two झल् sounds.")
    }
}
