package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya1.pada2.RaloVyupadhaddhaladehSutra
import dev.panini.ashtadhyayi.adhyaya1.pada2.nisthaNotKit
import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.matchesAffix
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
import dev.panini.ashtadhyayi.vakya.*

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
), DerivationSutra, VakyaSutra {
    /**
     * The Kāśikā: पुगन्तस्य अङ्गस्य लघूपधस्य च इको गुणो भवति सार्वधातुकार्धधातुकयोः. Stated here is the laghūpadha half, the
     * one this sūtra applies; the पुगन्त half (अर्पयति, ह्रेपयति) goes with the पुक् of 7.3.36. After a root every affix is sārvadhātuka
     * or ārdhadhātuka (3.4.113–114), so the nimitta is any following affix. A light upadhā stands before one consonant.
     */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.UPADHA, antya = Vyanjana.entries.toSet(), upadha = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.L)),
        para = ParaNimitta(),
        karya = Karya.GUNA,
        anuvrtti = "अङ्गस्य (6.4.1) पुगन्तलघूपधस्य इकः (1.1.3) गुणः (7.3.82) सार्वधातुकार्धधातुकयोः (7.3.84)",
    )

    override fun matches(context: DerivationState): Boolean {
        if (!("6.1.36" !in context.appliedSutras)) return false
        // विदेरदन्तत्वप्रतिज्ञानाद् आमि गुणो न भवति (Kāśikā on 3.1.38): विदाञ्चकार.
        if (("3.1.38" in context.appliedSutras || "3.1.41" in context.appliedSutras) && context.terms.any { it.sourceDhatuId == "02.0059" }) return false
        // The उव् of ऊर्णु before an affix that 1.2.3 has made ṅit: ऊर्णुविता.
        if (context.terms.any(dev.panini.ashtadhyayi.adhyaya1.pada2.VibhashornohSutra::makesNgit)) return false
        if (dev.panini.ashtadhyayi.adhyaya1.pada2.VijaItSutra.forbidsGuna(context)) return false
        // समिधिता, दृषदिता: so does the अ of the क्य that 6.4.50 has dropped.
        if ("6.4.50" in context.appliedSutras) return false
        // The अ that 6.4.48 dropped before णि still stands between (1.1.57), so the vowel before it is no upadhā: मृगयते, गृहयते.
        if ("6.4.48" in context.appliedSutras && (context.terms.any { it.matchesAffix(SanadiAffix.NIC) } || "6.4.51" in context.appliedSutras)) return false
        if ("6.4.92" in context.appliedSutras && context.terms.any { it.sourceDhatuId == "01.0887" }) return false // हिडयति
        // Before सन् the इट् is settled first, which decides whether सन् is kit (1.2.10, 1.2.26): सिसिधिषाञ्चकार, सिषित्साञ्चकार.
        if (context.terms.any { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA } && (dev.panini.ashtadhyayi.adhyaya7.pada2.SvaratisutisuyatiSutra.matches(context) ||
                dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context))) return false
        if ("7.4.7" in context.appliedSutras || "7.4.1" in context.appliedSutras || "7.4.3" in context.appliedSutras) return false
        if (NabhyastasyaciSutra.forbids(context)) return false // 7.3.87: वरीवृतीति, नेनिजानि
        // The सन् of 3.1.5–3.1.6 is not ārdhadhātuka (Kāśikā on 3.1.7): जुगुप्सते, चिकित्सति.
        if (context.terms.any { with(dev.panini.ashtadhyayi.adhyaya3.pada1.GupTijKitsadbhyahSanSutra) { it.isNonArdhadhatukaSan() } }) return false
        // The root, not a लिट् abhyāsa in front of it: बुबोध, इयेष.
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        if (pugantaIndex(context, dhatu) != null && context.terms.none { it.itProcessingPending }) return true
        if (context.effectiveContext.rupa.lakara == Lakara.LING &&
            context.terms.none { it.id == "yasut" || it.id == "siyut" || it.upadesha == "सन्" }) return false
        if (beforeShap(context, dhatu) || optionalKtva(context, dhatu) || setSan(context, dhatu))
            return lightUpadhaIndex(dhatu.varnas) != null
        val hasNic = context.terms.any { it.matchesAffix(SanadiAffix.NIC) }
        // 7.3.88 has kept guṇa from सू, so its उवङ् is not open to it either: सुवै.
        if (dhatu.sourceDhatuId == "02.0025" && "6.4.77" in context.appliedSutras && context.terms.last().sourceTingAffix != null) return false
        // The णल् and थल् of 3.4.83 stand for तिप्, सिप् and मिप् (1.1.56): वेद, वेत्थ.
        val ending = TingAffix.entries.firstOrNull { context.terms.lastOrNull()?.hasCurrentAffix(it) == true }
            ?: context.terms.last().takeIf { "3.4.83" in context.appliedSutras && !it.itProcessingPending }?.sourceTingAffix
        // A सन् or यङ् stem is no longer the अदादि root: रुरुदिषति, not *रुरोदिषति.
        val sanadiStem = context.terms.any { it.upadesha == "सन्" || it.upadesha == "यङ्" }
        // The ङित् तातङ् of 7.1.35 has taken the तिप्'s place: स्तुतात्, स्तुवीतात्.
        val isAdadiStrong = ending != null && (dhatu.gana in setOf(DhatuGana.ADADI, DhatuGana.JUHOTYADI) || "2.4.80" in context.appliedSutras) && !sanadiStem && "7.1.35" !in context.appliedSutras && when (context.effectiveContext.rupa.lakara) {
            Lakara.LAT -> ending in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)
            Lakara.LOT -> ending.purusha == Purusha.UTTAMA || ending == TingAffix.TIP
            Lakara.LUNG -> "2.4.80" in context.appliedSutras && ending in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)
            Lakara.LANG -> ending in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)
            else -> false
        }
        val beforeArdhadhatuka = HasDerivationalEnvironment(DerivationalEnvironment.ARDHADHATUKA).matches(context) &&
            // After a सन् or यङ् only that affix stands next to the root; the लकार belongs to the stem: तुतुत्सिता.
            context.terms.dropWhile { it.id != dhatu.id }.drop(1).let { rest -> if (sanadiStem) rest.take(1) else rest }.any {
                setKtvaTakesGuna(context, dhatu, it) ||
                it.kind == TermKind.PRATYAYA &&
                    // The लिट् itself waits for its tiṅ substitute, whose kit-ness 1.2.5 decides.
                    it.id != "lit" && "1.2.5" !in it.establishedBySutras &&
                    // 1.2.1: after कुटादि every affix that is not ñit or ṇit is ṅit (कुटिता, चुकुटिथ).
                    !dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.makesNgit(dhatu, it) &&
                    // 1.2.8 and 1.2.9 make सन् kit (रुरुदिषति, चिकीर्षति).
                    "1.2.8" !in it.establishedBySutras && "1.2.9" !in it.establishedBySutras && "1.2.10" !in it.establishedBySutras &&
                    // 1.1.5 क्ङिति च: no guṇa before a kit or ṅit affix.
                    !it.hasEffectiveMarker(dev.panini.core.ItMarker.KIT) && !it.hasEffectiveMarker(dev.panini.core.ItMarker.NGIT) &&
                    !dev.panini.ashtadhyayi.adhyaya1.pada2.isKitSic(it) &&
                    !(it.upadesha == "सिँच्" && dev.panini.ashtadhyayi.adhyaya1.pada2.LingSicavAtmanepadesuSutra.matches(context)) &&
                    !it.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA, KrtAffix.LYAP)
            } ||
            // लुङ्: इट्-सिच् is ārdhadhātuka (3.4.114) and, being इडादि, not kit by 1.2.11: अदेवीत्, अमोदिष्ट.
            context.terms.dropWhile { it.id != dhatu.id }.drop(1).take(2).let { next ->
                next.size == 2 && next[0].id == "it-agama" && next[1].varnas.isNotEmpty() &&
                    // 1.2.1: the सिच् after कुटादि is ṅit: अकुटीत्.
                    !dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.governs(dhatu) &&
                    // The सीयुट् of āśīrliṅ is the same: मोदिषीष्ट.
                    (next[1].upadesha == "सिँच्" || next[1].id == "siyut" && context.effectiveContext.isAshirling)
            } ||
            // चिण् is ārdhadhātuka: अदर्शि, अलेखि.
            context.terms.any { it.upadesha == "चिण्" && !it.itProcessingPending }
        // 6.1.58: सृज् and दृश् take अम् before तास् and स्य instead, even while the लकार still stands for them.
        if (context.effectiveContext.rupa.lakara in setOf(Lakara.LUT, Lakara.LRT, Lakara.LRNG) && !hasNic &&
            dev.panini.ashtadhyayi.adhyaya6.pada1.SrjidrsorJhalyAmAkitiSutra.governs(dhatu) &&
            // 6.4.62: with the इट् of the चिण्वद्भाव the affix no longer begins with a jhal (दर्शिष्यते).
            context.terms.none { dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.CINVAT in it.establishedBySutras }) return false
        if (dhatu.blocksNicGuna || BhujanyubjauSutra.forbids(dhatu, context)) return false
        // ईयङ् right after the root is ṅit: ऋतीयिता.
        if (context.terms.getOrNull(context.terms.indexOf(dhatu) + 1)?.upadesha == "ईयङ्") return false
        return ((((hasNic && !dhatu.blocksNicGuna) && (ending != null || context.terms.any { it.upadesha == "सन्" } || context.terms.last().let { it.id == "krt" && it.upadesha in dev.panini.ashtadhyayi.shitKrt })) || isAdadiStrong || beforeArdhadhatuka)) &&
            lightUpadhaIndex(dhatu.varnas) != null
    }

    // 1.2.26 रलो व्युपधाद्धलादेः संश्च: the seṭ क्त्वा is optionally kit, so both लिखित्वा and लेखित्वा stand.
    override val hasAlternatives = true

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val dhatu = state.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val guna = guna(state)
        if (!optionalKtva(state, dhatu)) return listOf(guna)
        val index = requireNotNull(lightUpadhaIndex(dhatu.varnas))
        return listOf(DerivationChange(state.retainTermVarna(dhatu.id, index, dhatu.varnas[index], "1.2.26"),
            "1.2.26: the seṭ क्त्वा or सन् counts as kit, so there is no guṇa (one option)."), guna)
    }

    /** A root whose own following affix is शप् (not one that 2.4.72 or 2.4.75 elides): बोधति, वर्तते, रोचते. */
    private fun beforeShap(context: DerivationState, dhatu: DerivationTerm): Boolean {
        if (dhatu.gana in setOf(DhatuGana.ADADI, DhatuGana.JUHOTYADI)) return false
        // पश्यति (7.3.78) and ष्ठीवति (7.3.75): the substitute and the long vowel are taught for this very शित्.
        if (PaghraSthaSutra.matches(context) || ShitiDirghaSutra.matches(context)) return false
        val next = context.terms.getOrNull(context.terms.indexOfFirst { it.id == dhatu.id } + 1) ?: return false
        // आय and णिच् of themselves are ārdhadhātuka: गोपायति.
        return next.upadesha in setOf("शप्", "आय") && next.varnas.isNotEmpty()
    }

    /**
     * A seṭ सन् is ārdhadhātuka and, with its इट्, not kit (1.2.9 needs a झलादि सन्), so the light upadhā takes guṇa:
     * मुमोदिषते, unless 1.2.8 रुदविदमुषग्रहिस्वपिप्रच्छः संश्च makes it kit (रुरुदिषति).
     */
    private fun setSan(context: DerivationState, dhatu: DerivationTerm): Boolean {
        if ("1.2.26" in dhatu.establishedBySutras) return false
        if (dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.governs(dhatu)) return false // ṅit: पुपुटिषति
        if (context.allEffectiveTerms.any { it.matchesAffix(SanadiAffix.NIC) }) return false // तितेजयिषति: the सन् is not right after the root
        val san = context.terms.dropWhile { it.id != dhatu.id }.drop(1).firstOrNull { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA }
            ?: return false
        if (context.terms.none { it.id == "it-agama" && it.augmentTargetId == san.id }) return false
        val upadesha = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha
        return upadesha !in setOf("रुदिँर्", "विदँ", "मुषँ", "ग्रहँ", "ञिष्वपँ", "प्रच्छँ")
    }

    private fun optionalKtva(context: DerivationState, dhatu: DerivationTerm): Boolean {
        // 1.2.26 रलो व्युपधाद्धलादेः संश्च: the seṭ सन् likewise (मुमुदिषते / मुमोदिषते).
        if (setSan(context, dhatu) && RaloVyupadhaddhaladehSutra.names(dhatu)) return true
        if ("1.2.26" in dhatu.establishedBySutras) return false
        if (dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.governs(dhatu)) return false // ṅit: पुडित्वा
        val affix = context.terms.lastOrNull { it.matchesAffix(KrtAffix.KTVA) } ?: return false
        return context.terms.any { it.id == "it-agama" && it.augmentTargetId == affix.id } && !context.isKngit(affix) && RaloVyupadhaddhaladehSutra.names(dhatu)
    }

    private fun guna(context: DerivationState): DerivationChange {
        val dhatu = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val index = pugantaIndex(context, dhatu) ?: requireNotNull(lightUpadhaIndex(dhatu.varnas))
        val source = dhatu.varnas[index] as Svara
        val replacement = requireNotNull(Varnamala.getGuna(source))
        return DerivationChange(
            state = context.replaceTermVarna(dhatu.id, index, replacement, sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.86 applies guṇa to the light upadhā before ṇic or a strong ending.",
        )
    }

    /**
     * 1.2.18 न क्त्वा सेट्: देवित्वा, वर्तित्वा, एषित्वा. For the roots of 1.2.26 see [optionalKtva].
     */
    private fun setKtvaTakesGuna(context: DerivationState, dhatu: DerivationTerm, affix: DerivationTerm): Boolean {
        if (context.terms.none { it.id == "it-agama" && it.augmentTargetId == affix.id }) return false
        if (affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU)) return context.nisthaNotKit(dhatu, affix)
        if (!affix.matchesAffix(KrtAffix.KTVA) || context.isKngit(affix)) return false
        return !RaloVyupadhaddhaladehSutra.names(dhatu)
    }

    /** The इक् before the पुक् of 7.3.36, long or short: ह्रेपयति, अर्पयति. */
    private fun pugantaIndex(context: DerivationState, dhatu: dev.panini.derivation.DerivationTerm): Int? = (dhatu.varnas.lastIndex - 1).takeIf {
        "7.3.36" in context.appliedSutras && "7.4.1" !in context.appliedSutras && it >= 0 && dhatu.varnas.last() == Vyanjana.PA &&
            dhatu.varnas[it] in setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R) }

    private fun lightUpadhaIndex(varnas: List<Varna>): Int? =
        (varnas.lastIndex - 1).takeIf { index ->
            index >= 0 && varnas.last() is Vyanjana &&
                varnas[index] in setOf(Svara.I, Svara.U, Svara.R, Svara.L)
        }
}
