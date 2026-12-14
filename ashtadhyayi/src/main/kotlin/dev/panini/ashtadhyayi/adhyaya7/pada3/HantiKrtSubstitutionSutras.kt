package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

private fun DerivationState.hanti(): DerivationTerm? =
    terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.takeIf { it.upadesha in setOf("हनँ", "हन्") }

/** The first affix after हन् (kṛt, vikaraṇa, sanādi or tiṅ), when it is ञित् or णित्. */
private fun DerivationState.nnitAfterHanti(dhatu: DerivationTerm): DerivationTerm? =
    terms.drop(terms.indexOf(dhatu) + 1).firstOrNull { it.kind == TermKind.PRATYAYA && it.varnas.isNotEmpty() }
        ?.takeIf { it.hasEffectiveMarker(ItMarker.NYIT) || it.hasEffectiveMarker(ItMarker.NIT) }

/** 7.3.32 हनस्तोऽचिण्णलोः: हन्'s final न् becomes त् before a ञित्/णित् other than चिण् and णल् (घातः, घातयति). */
object HanastoAcinnaloSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.32", text = "हनस्तोऽचिण्णलोः",
    hindiExplanation = "चिण् और णल् को छोड़कर ञित्-णित् प्रत्यय परे होने पर हन् के नकार को तकार होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730032,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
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

/**
 * 7.3.54 हो हन्तेर्ञ्णिन्नेषु: हन्'s ह becomes its guttural घ (1.1.50 by place and aspiration) before a ञित्/णित्
 * affix (घातः, जघान) or before न, which follows ह once 6.4.98 has dropped the upadhā (घ्नन्ति).
 */
object HoHanterNnitSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.54", text = "हो हन्तेर्ञ्णिन्नेषु",
    hindiExplanation = "ञित्, णित् अथवा नकार परे होने पर हन् धातु के हकार को कवर्ग (घ) होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730054,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.hanti() ?: return false
        if (dhatu.varnas.firstOrNull() != Vyanjana.HA) return false
        return dhatu.varnas.getOrNull(1) == Vyanjana.NA || context.nnitAfterHanti(dhatu) != null ||
            // 6.4.62: an affix treated as चिण् is ṇit for this rule (घानिष्यते); 7.3.32 excludes चिण्, so its न् stays.
            context.terms.any { dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.CINVAT in it.establishedBySutras }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(context.hanti())
        return DerivationChange(context.replaceTermVarna(dhatu.id, 0, listOf(Vyanjana.GHA), sutra),
            "7.3.54 substitutes घ् for the ह् of हन् before a ञित्/णित् affix or before न.")
    }
}

/** 7.3.55 अभ्यासाच्च: हन्'s ह becomes घ after an abhyāsa too: जघ्नतुः, जघन्थ, जिघांसति. */
object AbhyasacCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.55", text = "अभ्यासाच्च",
    hindiExplanation = "अभ्यास से परे हन् धातु के हकार को कवर्ग (घ) होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730055,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.hanti() ?: return false
        val index = context.terms.indexOf(dhatu)
        return dhatu.varnas.firstOrNull() == Vyanjana.HA && context.terms.take(index).any { it.id == "abhyasa" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(context.hanti())
        return DerivationChange(context.replaceTermVarna(dhatu.id, 0, listOf(Vyanjana.GHA), sutra),
            "7.3.55 substitutes घ् for the ह् of हन् after the abhyāsa.")
    }
}
