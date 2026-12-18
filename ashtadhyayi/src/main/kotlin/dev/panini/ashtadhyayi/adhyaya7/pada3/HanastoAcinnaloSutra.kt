package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 7.3.32 हनस्तोऽचिण्णलोः: हन्'s final न् becomes त् before a ञित्/णित् other than चिण् and णल् (घातः, घातयति). */
object HanastoAcinnaloSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.32",
    text = "हनस्तोऽचिण्णलोः",
    hindiExplanation = "चिण् और णल् को छोड़कर ञित्-णित् प्रत्यय परे होने पर हन् के नकार को तकार होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730032,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.hanti() ?: return false
        val affix = context.nnitAfterHanti(dhatu) ?: return false
        return dhatu.varnas.lastOrNull() == Vyanjana.NA && !affix.matchesUpadesha("चिण्") && !affix.matchesUpadesha("णल्")
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(context.hanti())
        return DerivationChange(context.replaceTermVarna(dhatu.id, dhatu.varnas.lastIndex, listOf(Vyanjana.TA), sutra),
            "7.3.32 substitutes त् for the न् of हन् before a ञित्/णित् affix.")
    }
}
