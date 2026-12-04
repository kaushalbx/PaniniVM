package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.KrtAffix
import dev.panini.core.SanadiAffix
import dev.panini.core.Purusha
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.HasDerivationalEnvironment
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.matchesAnyAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.3.86: पुगन्तलघूपधस्य च. */
object PugantalaghupadhasyaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.86",
    text = "पुगन्तलघूपधस्य च",
    hindiExplanation = "लघु इक् उपधा को सार्वधातुक या आर्धधातुक प्रत्यय से पहले गुण होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730086,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("7.4.1" in context.appliedSutras || "7.4.3" in context.appliedSutras) return false
        // The root, not a लिट् abhyāsa in front of it: बुबोध, इयेष.
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        if (context.effectiveContext.rupa.lakara == Lakara.LING &&
            context.terms.none { it.id == "yasut" || it.id == "siyut" }) return false
        val hasNic = context.terms.any { it.matchesAffix(SanadiAffix.NIC) }
        val ending = TingAffix.entries.firstOrNull { context.terms.lastOrNull()?.hasCurrentAffix(it) == true }
        val isAdadiStrong = ending != null && dhatu.gana == DhatuGana.ADADI && when (context.effectiveContext.rupa.lakara) {
            Lakara.LAT -> ending in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)
            Lakara.LOT -> ending.purusha == Purusha.UTTAMA || ending == TingAffix.TIP
            Lakara.LANG -> ending in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)
            else -> false
        }
        val beforeArdhadhatuka = HasDerivationalEnvironment(DerivationalEnvironment.ARDHADHATUKA).matches(context) &&
            context.terms.dropWhile { it.id != dhatu.id }.drop(1).any {
                it.kind == TermKind.PRATYAYA &&
                    // The लिट् itself waits for its tiṅ substitute, whose kit-ness 1.2.5 decides.
                    it.id != "lit" && "1.2.5" !in it.establishedBySutras &&
                    // 1.1.5 क्ङिति च: no guṇa before a kit or ṅit affix.
                    !it.hasEffectiveMarker(dev.panini.core.ItMarker.KIT) && !it.hasEffectiveMarker(dev.panini.core.ItMarker.NGIT) &&
                    !dev.panini.ashtadhyayi.adhyaya1.pada2.isKitSic(it) &&
                    !(it.upadesha == "सिँच्" && dev.panini.ashtadhyayi.adhyaya1.pada2.LingSicavAtmanepadesuSutra.matches(context)) &&
                    !it.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA, KrtAffix.LYAP)
            } ||
            // लुङ्: इट्-सिच् is ārdhadhātuka (3.4.114) and, being इडादि, not kit by 1.2.11: अदेवीत्, अमोदिष्ट.
            context.terms.dropWhile { it.id != dhatu.id }.drop(1).take(2).let { next ->
                next.size == 2 && next[0].id == "it-agama" && next[1].upadesha == "सिँच्" && next[1].varnas.isNotEmpty()
            }
        if (dhatu.blocksNicGuna) return false
        return ((((hasNic && !dhatu.blocksNicGuna) && ending != null) || isAdadiStrong || beforeArdhadhatuka)) &&
            lightUpadhaIndex(dhatu.varnas) != null
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val index = requireNotNull(lightUpadhaIndex(dhatu.varnas))
        val source = dhatu.varnas[index] as Svara
        val replacement = requireNotNull(Varnamala.getGuna(source))
        return DerivationChange(
            state = context.replaceTermVarna(dhatu.id, index, replacement, sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.86 applies guṇa to the light upadhā before ṇic or a strong ending.",
        )
    }

    private fun lightUpadhaIndex(varnas: List<Varna>): Int? =
        (varnas.lastIndex - 1).takeIf { index ->
            index >= 0 && varnas.last() is Vyanjana &&
                varnas[index] in setOf(Svara.I, Svara.U, Svara.R, Svara.L)
        }
}
