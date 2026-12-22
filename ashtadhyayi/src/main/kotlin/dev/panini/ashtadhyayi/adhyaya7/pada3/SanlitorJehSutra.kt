package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType
import dev.panini.shiksha.Vyanjana
import dev.panini.core.SanadiAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.matchesAffix

/** 7.3.57: सन्लिटोर्जेः — the non-abhyāsa ज् of जि receives its guttural substitute before सन् or लिट्. */
object SanlitorJehSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.57",
    text = "सन्लिटोर्जेः",
    hindiExplanation = "सन् अथवा लिट् परे जि धातु के अभ्यासोत्तर जकार को गकार होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730057,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.terms.none { it.id == "abhyasa" }) return false
        val anga = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        // With णि between, जि is not the aṅga that सन् follows (Kāśikā on 7.3.56, where only हि is excepted): जिजाययिषति.
        if (context.allEffectiveTerms.any { it.matchesAffix(SanadiAffix.NIC) }) return false
        val sanOrLit = context.terms.any { it.hasCurrentAffix(SanadiAffix.SAN) } ||
            context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LIT && context.terms.none { it.upadesha == "यङ्" && it.varnas.isNotEmpty() } // जेजीयाञ्चक्रे
        return sanOrLit && anga.upadesha == "जि" && anga.varnas.firstOrNull() == Vyanjana.JA
    }

    override fun apply(context: DerivationState): DerivationChange {
        val anga = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        return DerivationChange(
            context.replaceTermVarna(anga.id, 0, listOf(Vyanjana.GA), sutra),
            "7.3.57 substitutes guttural ग for the non-abhyāsa ज of जि before सन् or लिट्.",
        )
    }
}
