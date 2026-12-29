package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra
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

/**
 * 7.3.54 हो हन्तेर्ञ्णिन्नेषु: हन्'s ह becomes its guttural घ (1.1.50 by place and aspiration) before a ञित्/णित्
 * affix (घातः, जघान) or before न, which follows ह once 6.4.98 has dropped the upadhā (घ्नन्ति).
 */
object HoHanterNnitSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.54",
    text = "हो हन्तेर्ञ्णिन्नेषु",
    hindiExplanation = "ञित्, णित् अथवा नकार परे होने पर हन् धातु के हकार को कवर्ग (घ) होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730054,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.hantiStem() != null) return true
        val dhatu = context.hanti() ?: return false
        if (dhatu.varnas.firstOrNull() != Vyanjana.HA) return false
        return dhatu.varnas.getOrNull(1) == Vyanjana.NA || context.nnitAfterHanti(dhatu) != null ||
            // 6.4.62: an affix treated as चिण् is ṇit for this rule (घानिष्यते); 7.3.32 excludes चिण्, so its न् stays.
            context.terms.any { CinvadSutra.CINVAT in it.establishedBySutras }
    }

    override fun apply(context: DerivationState): DerivationChange {
        context.hantiStem()?.let { stem ->
            return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.size - 2, listOf(Vyanjana.GHA), sutra), "7.3.54 substitutes घ् for the ह् of हन् before न: वृत्रघ्नः.")
        }
        val dhatu = requireNotNull(context.hanti())
        return DerivationChange(context.replaceTermVarna(dhatu.id, 0, listOf(Vyanjana.GHA), sutra),
            "7.3.54 substitutes घ् for the ह् of हन् before a ञित्/णित् affix or before न.")
    }
}
