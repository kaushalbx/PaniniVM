package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.61 स्तौतिण्योरेव षण्यभ्यासात्: a niyama on 8.3.59: before सन् whose स् has become ष्, the स् after the abhyāsa becomes ष् only for स्तु and a ṇic stem (तुष्टूषति, सिषेवयिषति), not otherwise (सिसिक्षति).
 */
internal object StautinyorevaShanyabhyasatSutra : ShatvaPratishedhaSutra("8.3.61", "स्तौतिण्योरेव षण्यभ्यासात्",
    "षकार वाला सन् परे रहते, अभ्यास के बाद केवल स्तु धातु और णिजन्त धातु के सकार को षकार होता है, जैसे तुष्टूषति, सिषेवयिषति; दूसरों के नहीं, जैसे सिसिक्षति।", 830061) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean {
        if (index != 0 || term.kind != TermKind.DHATU || term.id == "abhyasa") return false
        if (state.previousTerm(term)?.id != "abhyasa") return false
        val effective = state.allEffectiveTerms
        if (effective.none { it.upadesha == "सन्" }) return false
        // षणि: only where the स् of सन् itself becomes ष्: सिसिक्षति, but सुषुप्सति.
        val san = state.terms.indexOfFirst { it.upadesha == "सन्" && it.varnas.isNotEmpty() }
        if (san > 0 && state.terms[san].varnas.first() == Vyanjana.SA && state.terms.take(san).lastOrNull { it.varnas.isNotEmpty() }?.varnas?.last() in noShatvaAfter) return false
        return term.rootUpadesha() != "ष्टुञ्" && effective.none { it.upadesha == "णिच्" }
    }

    private val noShatvaAfter: Set<dev.panini.shiksha.Varna?> = setOf(dev.panini.shiksha.Svara.A, dev.panini.shiksha.Svara.AA, Vyanjana.TA, Vyanjana.THA, Vyanjana.DA, Vyanjana.DHA, Vyanjana.NA,
        Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA)
}
