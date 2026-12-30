package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.matchesAffix
import dev.panini.core.DhatuGana
import dev.panini.core.LopaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.1.10: श्लौ. A root is duplicated when the following शप् has undergone ślu. */
object ShlauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.10",
    text = "श्लौ",
    hindiExplanation = "श्लु परे होने पर धातु का द्विर्वचन होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610010,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        if ("7.4.45" in context.appliedSutras) return false // धिष्व
        if (context.terms.any { it.matchesAffix(dev.panini.core.SanadiAffix.NIC) }) return false // a ṇic stem takes śap, not ślu
        // 3.1.39 भीह्रीभृहुवां श्लुवच्च doubles before its आम् too: बिभयाञ्चकार.
        return ("3.1.39" in context.appliedSutras || "2.4.76" in context.appliedSutras && context.droppedTerms.any { it.upadesha == "शप्" && it.deletionType == LopaType.SHLU } || dhatu.gana == DhatuGana.JUHOTYADI && context.droppedTerms.any { it.upadesha == "शप्" && it.deletionType == LopaType.SHLU }) &&
            context.allEffectiveTerms.none { it.id == "abhyasa" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        val dhatu = context.terms[index]
        val source = if (dhatu.matchesUpadesha("हु")) "हु" else dhatu.surface
        val abhyasa = DerivationTerm("abhyasa", source, TermKind.DHATU, upadesha = dhatu.upadesha)
        return DerivationChange(
            context.copy(terms = context.terms.take(index) + abhyasa + context.terms.drop(index)),
            "6.1.10 duplicates ${dhatu.surface} before the ślu-elided vikaraṇa.",
        )
    }
}
