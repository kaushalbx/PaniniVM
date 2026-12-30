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
import dev.panini.core.KrtAffix
import dev.panini.derivation.matchesAnyAffix

/** 7.3.52: चजोः कु घिण्ण्यतोः. */
object CajoKuGhinnyatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.52",
    text = "चजोः कु घिण्ण्यतोः",
    hindiExplanation = "घित् अथवा ण्यत् प्रत्यय परे होने पर अङ्ग के अन्त्य च्-ज् को कवर्गादेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730052,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        val affix = context.terms.firstOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        // 1.1.57: णि deleted by 6.4.51 stands between the root and घञ्/ण्यत्, so रचि + घञ् is रच, not रक.
        if ("6.4.51" in context.appliedSutras) return false
        if (NaKvadehSutra.forbids(dhatu) || AjivrajyoshCaSutra.forbids(dhatu) || YajayacaSutra.forbids(dhatu, affix) || VacoShabdasamjnayamSutra.declined(dhatu) ||
            BhujanyubjauSutra.forbids(dhatu, context) || PrayajanuyajauYajnangeSutra.forbids(dhatu, context) || VancerGatauSutra.forbids(dhatu, context) || NyaAvashyakeSutra.forbids(affix, context) ||
            PrayojyaniyojyauSutra.forbids(dhatu, affix, context) || BhojyamBhakshyeSutra.forbids(dhatu, affix, context)) return false
        return dhatu.varnas.lastOrNull() in setOf(Vyanjana.CA, Vyanjana.JA) &&
            (affix.matchesAnyAffix(KrtAffix.GHAN, KrtAffix.NYAT) || affix.id == "krt" && affix.upadesha in setOf("घिनुँण्", "घुरच्", "घ")) // योगिन्, भङ्गुर
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = context.terms.first { it.kind == TermKind.DHATU }
        val source = dhatu.varnas.last()
        val replacement = if (source == Vyanjana.CA) Vyanjana.KA else Vyanjana.GA
        return DerivationChange(
            context.replaceTermVarna(dhatu.id, dhatu.varnas.lastIndex, listOf(replacement), sutra),
            "7.3.52 substitutes the corresponding guttural for final $source before घञ्/ण्यत्.",
        )
    }
}
