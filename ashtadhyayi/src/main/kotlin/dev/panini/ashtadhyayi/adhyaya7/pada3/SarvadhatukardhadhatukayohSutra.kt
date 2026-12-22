package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya7.pada2.optionalItPending
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya1.pada2.AsamyogallitKitSutra
import dev.panini.core.DhatuGana
import dev.panini.core.ItMarker
import dev.panini.core.KrtAffix
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.TingAffix
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.HasDerivationalEnvironment
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.TermKind
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toGunaVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.3.84: sārvadhātukārdhadhātukayoḥ.
 * Substitutes guna for the final ik vowel of an anga before a sarvadhatuka or ardhadhatuka affix.
 * Now correctly checks for the 'Aṅgasya' jurisdiction (6.4.1).
 */
object SarvadhatukardhadhatukayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.84",
    text = "सार्वधातुकार्धधातुकयोः",
    hindiExplanation = "सार्वधातुक या आर्धधातुक प्रत्यय परे होने पर अङ्ग के अन्त्य इक् का गुण होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730084,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
    dependencies = setOf("6.4.1")
), DerivationSutra, dev.panini.ashtadhyayi.vakya.VakyaSutra {
    /**
     * The Kāśikā: सार्वधातुके आर्धधातुके च परतः इगन्तस्याङ्गस्य गुणो भवति. गुणः comes from 7.3.82 मिदेर्गुणः; the
     * paribhāṣā 1.1.3 इको गुणवृद्धी makes the guṇa fall on an इक्, the last sound by 1.1.52.
     * The aṅga is read by 1.4.13, so the इक् may close a णिच् or the उ vikaraṇa (चोरयति, सुनोति).
     * Every affix after a dhātu is sārvadhātuka or ārdhadhātuka (3.4.113–114), so the nimitta is any following affix
     * that is not kit or ṅit (1.1.5 क्ङिति च).
     */
    override val vakya = dev.panini.ashtadhyayi.vakya.Vakya(
        sthani = dev.panini.ashtadhyayi.vakya.Sthani(dev.panini.ashtadhyayi.vakya.Sthana.ANTYA,
            antya = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L, Svara.LL),
            anga = dev.panini.ashtadhyayi.vakya.AngaScope.PURVA),
        para = dev.panini.ashtadhyayi.vakya.ParaNimitta(notKngit = true),
        karya = dev.panini.ashtadhyayi.vakya.Karya.GUNA,
        anuvrtti = "अङ्गस्य (6.4.1) इकः (1.1.3) गुणः (7.3.82) सार्वधातुकार्धधातुकयोः",
    )

    override fun matches(context: DerivationState): Boolean {
        // 3.1.36 gives आम् to the listed root first, and the guṇa is before that: अराञ्चकार.
        if (dev.panini.ashtadhyayi.adhyaya3.pada1.IjashChaSutra.matches(context)) return false
        if ("7.4.1" in context.appliedSutras || "7.4.3" in context.appliedSutras) return false
        // Jurisdictional check: Must be in the Aṅga section
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.effectiveContext.requestedKrt.isNotEmpty() && context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("02.0071", "02.0072") }) return false // 1.1.6: दीध्यन

        // 6.4.62 decides first whether the affix is treated as चिण्, which gives vṛddhi instead (कारिष्यते).
        if (dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.pending(context) != null) return false
        if (context.terms.any { dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.CINVAT in it.establishedBySutras }) return false
        // 1.1.5: यक् is kit, and 6.4.51 drops a णि before it.
        if (context.terms.any { it.upadesha == "यक्" }) return false

        val nic = context.terms.firstOrNull { it.matchesAffix(SanadiAffix.NIC) && it.varnas == listOf(Svara.I) }
        if (nic != null && gradesNicEnding(context, nic.id)) return true

        val strongUGrade = strongUGrade(context)
        if (strongUGrade != null && krRootBeforeStrongU(context) != null) return true
        if (strongUGrade != null) return strongUGrade.varnas.lastOrNull() in ikVowels

        val stemIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (stemIndex < 0) return false
        val stem = context.terms[stemIndex]
        // With सन् the root meets that affix, whatever the lakāra: शिश्रयिषिता, शिश्रयिष्यात्.
        val sanStem = context.terms.drop(stemIndex + 1).firstOrNull { it.kind == TermKind.PRATYAYA }?.upadesha == "सन्"
        if (context.effectiveContext.rupa.lakara in setOf(Lakara.LRT, Lakara.LRNG) &&
            !sanStem && context.allEffectiveTerms.none { it.upadesha == "स्य" }) return false
        // In लुट् the aṅga meets तास् (3.1.33), not the lakāra: only then can 6.4.62 make it चिण्वत् (कारिता).
        if (context.effectiveContext.rupa.lakara == Lakara.LUT && !sanStem && context.allEffectiveTerms.none { it.upadesha == "तासि" }) return false
        if (context.substitutions.any { it.targetId == stem.id && it.sutra == "6.1.78" }) return false
        if (stem.gana == DhatuGana.JUHOTYADI && context.effectiveContext.rupa.lakara != null && !isFutureArdhadhatuka(context) && context.droppedTerms.none { it.upadesha == "शप्" }) return false
        // Before a tiṅ ending of a sārvadhātuka lakāra the aṅga is fixed only once the vikaraṇa is placed (3.1.68 ff.):
        // otherwise अदादि स्तु would take guṇa before its शप् is even introduced and lost by luk (स्तौति, 7.3.89).
        if (context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG) &&
            context.terms.drop(stemIndex + 1).firstOrNull { it.kind == TermKind.PRATYAYA }?.sourceTingAffix != null &&
            context.appliedSutras.none { it in setOf("3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81", "3.1.70", "3.1.74", "3.1.71", "3.1.75", "3.1.76", "3.1.82", "3.1.80") }) return false
        if (PaghraSthaSutra.matches(context)) return false // 7.3.78: ऋच्छति, धावति
        if (context.optionalItPending()) return false
        if (UtoVrddhirLukiHaliSutra.matches(context)) return false // 7.3.89 is the apavāda: स्तौति
        // A शप् still awaiting 2.4.72 luk is not the affix guṇa is read before: अदादि roots meet the ending itself.
        if (context.terms.any { it.upadesha == "शप्" && it.varnas.isNotEmpty() } &&
            dev.panini.ashtadhyayi.adhyaya2.pada4.AdiprabhritibhyahShapahSutra.matches(context)) return false
        if (stem.gana == DhatuGana.BHVADI &&
            context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG, Lakara.LING, Lakara.LET) &&
            !context.effectiveContext.isAshirling &&
            context.allEffectiveTerms.none { it.upadesha == "शप्" } &&
            // A सन् after the root is the ārdhadhātuka guṇa is read before (पिपविषते), not the later vikaraṇa.
            context.terms.drop(stemIndex + 1).firstOrNull { it.kind == TermKind.PRATYAYA }?.matchesAffix(SanadiAffix.SAN) != true
        ) return false
        val affix = context.terms.drop(stemIndex + 1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        // 7.3.88 भूसुवोस्तिङि: nor for सू of the अदादि before the tiṅ itself: सुवै, सुवावहै.
        if (!context.effectiveContext.isAshirling && isSutiBeforeTin(stem, affix)) return false
        // 1.2.9 इको झल्: a jhal-initial सन् after an ik-final root is kit, so 1.1.5 bars guṇa (जिगीषाञ्चकार, चिकीर्षति).
        // 1.1.59 द्विर्वचनेऽचि: before the vowel-initial (इट्) सन् the root is doubled as it stands, so guṇa waits for 6.1.9:
        // पू → पुपू → पुपविषते (7.4.80 पिपविषते), not a doubled पव्.
        // A vowel-initial root takes guṇa first: its second syllable is then doubled by 6.1.2 (अरिरिषति, Kāśikā).
        if (affix.matchesAffix(SanadiAffix.SAN) && context.terms.none { it.id == "abhyasa" } &&
            (stem.varnas.firstOrNull() is dev.panini.shiksha.Vyanjana || stem.sourceDhatuId == "02.0034")) return false
        // A सन् that has taken इट् (7.2.74: पिपविषते) begins with इ, so it is not jhal-initial and guṇa applies.
        if (affix.matchesAffix(SanadiAffix.SAN) && affix.varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.SA &&
            context.terms.none { it.id == "it-agama" && it.augmentTargetId == affix.id } &&
            stem.varnas.lastOrNull() in ikVowels) return false
        if (stem.gana == DhatuGana.KRYADI && context.terms.any { it.upadesha == "श्ना" }) return false
        if (stem.gana == DhatuGana.JUHOTYADI && context.effectiveContext.rupa.lakara != null && !isFutureArdhadhatuka(context)) {
            val isLangJus = context.effectiveContext.rupa.lakara == Lakara.LANG &&
                context.terms.lastOrNull()?.upadesha == TingAffix.JHI.upadesha
            if ((!isLangJus && context.terms.lastOrNull()?.upadesha !in strongAffixes(context).map { it.upadesha }) ||
                !lotAtmanepadaReady(context)
            ) return false
        }
        if (affix.kind != TermKind.PRATYAYA) return false
        // 1.1.5 with 3.4.104: the kit यासुट् of āśīrliṅ is part of the ending (1.1.46), so no guṇa: भूयात्, चीयात्.
        if (context.effectiveContext.isAshirling && context.terms.any { it.id == "yasut" && it.hasEffectiveMarker(ItMarker.KIT) }) return false
        if (context.effectiveContext.isAshirling && dev.panini.ashtadhyayi.adhyaya1.pada2.isKitLingSiyut(context)) return false
        // Guṇa is read before the liṅ augment, so wait for it (and for 1.2.11–12 to settle whether it is kit).
        if (context.effectiveContext.isAshirling && !sanStem && (context.terms.none { it.id == "yasut" || it.id == "siyut" } ||
                context.terms.any { it.itProcessingPending } || dev.panini.ashtadhyayi.adhyaya1.pada2.lingSicKitPending(context))) return false
        // 1.2.18 न क्त्वा सेट्: a क्त्वा with इट् is not kit, so the root's final ik takes guṇa: श्वयित्वा, डयित्वा.
        // 1.2.19 निष्ठा शीङ्स्विदिमिदिक्ष्विदिधृषः: nor is a seṭ niṣṭhā after शीङ्: शयितः. 7.3.85 जाग्रोऽविचिण्णल्ङित्सु
        // gives जागृ guṇa even before a kit: जागरितः. 1.1.6 दीधीवेवीटाम् bars guṇa for दीधी and वेवी.
        val stemUpadesha = stem.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: stem.upadesha
        val takesIt = context.terms.any { it.id == "it-agama" && it.augmentTargetId == affix.id }
        val setKtva = stem.varnas.lastOrNull() in ikVowels && takesIt && stemUpadesha !in setOf("दीधीङ्", "वेवीङ्") && (
            (affix.matchesUpadesha("क्त्वा") && !context.isKngit(affix)) ||
            (stemUpadesha in setOf("शीङ्", "जागृ", "पूङ्") && (affix.matchesUpadesha("क्त") || affix.matchesUpadesha("क्तवतुँ"))) ||
            (stemUpadesha == "जागृ" && affix.matchesUpadesha("क्त्वा")))
        if ((affix.matchesUpadesha("क्त") || affix.matchesUpadesha("क्तवतुँ") || affix.matchesUpadesha("क्त्वा")) && !setKtva ||
            affix.matchesUpadesha("ल्यप्")) return false
        if ("1.2.5" in affix.establishedBySutras || !sanStem && AsamyogallitKitSutra.matches(context)) return false
        if (affix.upadesha !in setOf("शप्", "श") && dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.makesNgit(stem, affix) || dev.panini.ashtadhyayi.adhyaya1.pada2.VibhashornohSutra.makesNgit(affix)) return false
        // After ऊर्णु the इट् comes first, since 1.2.3 asks for it: ऊर्णुनुविथ.
        if (stem.sourceDhatuId == "02.0034" && context.effectiveContext.rupa.lakara == Lakara.LIT && affix.sourceTingAffix == TingAffix.SIP &&
            context.allEffectiveTerms.none { it.id == "it-agama" }) return false
        // 3.4.103 यासुट् परस्मैपदेषूदात्तो ङिच्च: the यासुट् after an अदादि stem is ṅit: बोभूयात्.
        if (context.effectiveContext.rupa.lakara == Lakara.LING && !context.effectiveContext.isAshirling && stem.gana == DhatuGana.ADADI &&
            context.terms.any { it.id == "yasut" }) return false
        if (dev.panini.ashtadhyayi.adhyaya1.pada2.isKitSic(affix) ||
            dev.panini.ashtadhyayi.adhyaya1.pada2.UshcaSutra.matches(context)) return false
        // 1.1.5 क्ङिति च: no guṇa before an affix whose own it-letter is क् or ङ् (इक्, कि).
        // The ङ् of a tiṅ upadeśa (महिङ्) only closes the pratyāhāra तिङ्, so tiṅ affixes are not covered here.
        if (!setKtva && affix.sourceTingAffix == null && (affix.hasEffectiveMarker(ItMarker.KIT) || affix.hasEffectiveMarker(ItMarker.NGIT))) return false
        // 3.4.87: the लोट् सिप् is always replaced by the apit हि, so guṇa does not read the pit सिप् first (इहि).
        if (context.effectiveContext.rupa.lakara == Lakara.LOT && affix.matchesUpadesha("सिप्") && "3.4.87" !in context.appliedSutras &&
            affix.sourceTingAffix != null && context.terms.lastOrNull() === affix) return false
        // 1.2.4 सार्वधातुकमपित् with 1.1.5: an apit sārvadhātuka tiṅ ending that follows the root itself (the शप् gone
        // by 2.4.72 luk) is ṅit, so no guṇa: इतः, इहि, but एति before the pit तिप्.
        if (affix.sourceTingAffix != null && context.effectiveContext.rupa.lakara !in setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG) &&
            context.samjnas.any { it.targetId == affix.id && it.samjna == dev.panini.shiksha.Samjna.SARVADHATUKA } &&
            !affix.hasEffectiveMarker(ItMarker.P) &&
            // 7.3.83 जुसि च and 7.4.21 शीङः सार्वधातुके गुणः prescribe guṇa before these ṅit endings themselves.
            !affix.matchesUpadesha("जुस्") && !(context.terms.lastOrNull()?.upadesha == TingAffix.JHI.upadesha && (stem.gana == DhatuGana.JUHOTYADI || stem.sourceDhatuId == "02.0067") &&
                context.effectiveContext.rupa.lakara == Lakara.LANG) && stem.upadesha != "शीङ्" &&
            !(context.effectiveContext.rupa.lakara == Lakara.LOT && context.effectiveContext.rupa.purusha == dev.panini.core.Purusha.UTTAMA)
        ) return false
        // In LIṬ, tip is first replaced by fresh ṇal (3.4.82); its ṇ-it
        // designation must govern the stronger 7.2.115 vṛddhi before guṇa is considered.
        if (context.effectiveContext.rupa.lakara == Lakara.LIT &&
            (affix.hasCurrentAffix(TingAffix.TIP) || affix.hasCurrentAffix(TingAffix.MIP))) return false
        if (context.effectiveContext.rupa.lakara == Lakara.LIT &&
            (affix.itProcessingPending || affix.itDesignations.isNotEmpty() || affix.deferredItDesignations.isNotEmpty())) return false
        // भू takes वुक् before the kit लिट् endings (1.2.6, 6.4.88); दीधी and वेवी take no guṇa (1.1.6).
        if (context.effectiveContext.rupa.lakara == Lakara.LIT && stem.matchesUpadesha("भू") || stemUpadesha in setOf("दीधीङ्", "वेवीङ्")) return false
        // 7.3.88 भूसुवोस्तिङि: भू meets the tiṅ itself once सिच् is gone (अभूत्); before इट्-सिच् it takes guṇa (अभविषाताम्).
        if (context.effectiveContext.rupa.lakara == Lakara.LUNG && stem.matchesUpadesha("भू") &&
            // In the parasmaipada 2.4.77 takes the सिच् away, so 7.3.88 governs even while it still stands.
            (context.terms.none { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() } ||
                context.terms.lastOrNull()?.sourceTingAffix?.pada == dev.panini.core.PadaType.PARASMAIPADA)) return false
        // In लुङ् the root first meets च्लि or its substitute (3.1.43 ff.), not the tiṅ ending; before parasmaipada
        // सिच् the vṛddhi of 7.2.1 then supersedes guṇa: अनैषीत्, not अनेषीत्.
        if (context.effectiveContext.rupa.lakara == Lakara.LUNG && affix.sourceTingAffix != null &&
            context.terms.none { it.upadesha in setOf("च्लि", "सिँच्", "क्स", "चङ्", "अङ्", "चिण्") }) return false
        if (dev.panini.ashtadhyayi.adhyaya7.pada2.SiciVrddhihParasmaipadesuSutra.matches(context)) return false

        val isSarvaOrArdha = HasDerivationalEnvironment(DerivationalEnvironment.ARDHADHATUKA).matches(context) ||
            affix.id == "shap" || affix.sourceTingAffix != null || affix.upadesha == "उ" ||
            // सिच् is ārdhadhātuka by 3.4.114: अनेष्ट, अजागरीत्.
            (affix.upadesha == "सिँच्" && affix.varnas.isNotEmpty()) ||
            // सन् is ārdhadhātuka by 3.4.114; 1.2.9 above has already kept the kit (jhal-initial) सन् out: पिपविषते.
            affix.matchesAffix(SanadiAffix.SAN)

        if (!isSarvaOrArdha) return false

        return stem.varnas.lastOrNull() in ikVowels
    }

    override fun apply(context: DerivationState): DerivationChange {
        val nic = context.terms.firstOrNull { it.matchesAffix(SanadiAffix.NIC) && it.varnas == listOf(Svara.I) }
        if (nic != null && gradesNicEnding(context, nic.id)) {
            return DerivationChange(
                state = context.replaceTermVarna(nic.id, 0, listOf(Svara.E), sutra)
                    .copy(stage = DerivationStage.ANGAKARYA),
                explanation = "7.3.84 applies guṇa to the final इ of the ṇic-ending aṅga before a sārvadhātuka or ārdhadhātuka suffix.",
            )
        }
        val stem = krRootBeforeStrongU(context) ?: strongUGrade(context)
            ?: context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val source = stem.varnas.last() as Svara
        val replacement = source.toGunaVarnas()

        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, replacement, sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.84: Applied guṇa (${replacement.toDevanagari()}) within Aṅgasya jurisdiction."
        )
    }

    /** करोति: the root कृ also takes guṇa before उ and a strong ending; weak forms keep कुरु. */
    private fun krRootBeforeStrongU(context: DerivationState) =
        context.terms.firstOrNull { it.id == "tanadi-u" }?.let {
            context.terms.firstOrNull { term -> term.kind == TermKind.DHATU && term.id != "abhyasa" &&
                term.varnas.size == 2 && term.varnas.first() == dev.panini.shiksha.Vyanjana.KA && term.varnas.last() == Svara.R }
        }?.takeIf { strongUGrade(context) != null }

    private fun strongUGrade(context: DerivationState) =
        context.terms.firstOrNull { it.id in setOf("shnu", "tanadi-u") }?.takeIf {
            context.terms.none { term -> term.id == "yasut" || term.id == "siyut" } &&
                context.terms.lastOrNull()?.upadesha in strongAffixes(context).map { affix -> affix.upadesha } &&
                lotAtmanepadaReady(context)
        }

    /** लुट्, लृट्, लृङ् take तास् or स्य, and लिट् is ārdhadhātuka itself, with no शप् or its श्लु: होता, होष्यति, जुहोथ. */
    private fun isFutureArdhadhatuka(context: DerivationState) =
        context.effectiveContext.rupa.lakara in setOf(Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LIT)

    private fun gradesNicEnding(context: DerivationState, nicId: String): Boolean {
        val nicIndex = context.terms.indexOfFirst { it.id == nicId }
        if (nicIndex < 0) return false
        val followingAffix = context.terms.drop(nicIndex + 1).lastOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        // 1.1.5 क्ङिति च: ल्यप्, the substitute of kit क्त्वा, gives no guṇa to णि, so 6.4.51 can delete it (विभाज्य).
        if (followingAffix.matchesAffix(KrtAffix.LYAP)) return false
        val isArdhadhatukaKrt = followingAffix.upadesha in setOf(
            // Before an affix that takes no इट् 6.4.51 drops the णि: चारक, चारणीय, चारण, चार्य.
            "क्त", "क्तवतुँ", "क्त्वा", "ल्यप्", "तुमुँन्", "तव्यत्", "तृच्",
        )
        if (followingAffix.upadesha in setOf("क्त", "क्तवतुँ") && followingAffix.hasEffectiveMarker(ItMarker.KIT)) return false
        // In the passive 6.4.62 first decides whether that affix, once it stands, is as चिण् (चोरिता, चोरयिता).
        if (dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.awaits(context)) return false
        // A vowel-initial stem is doubled with its णि first (6.1.2): अर्चिचयिषति, अर्तिथयिषते.
        if (context.terms.getOrNull(nicIndex + 2)?.upadesha == "सन्" && context.terms.none { it.id == "abhyasa" } &&
            context.terms.getOrNull(nicIndex - 1)?.varnas?.firstOrNull() is Svara) return false
        // चोरयिता, चोरयिष्यति, अचोरयिषाताम्: णि before the इट् of an ārdhadhātuka तास् or स्य.
        if (context.terms.getOrNull(nicIndex + 1)?.id == "it-agama" &&
            (context.effectiveContext.rupa.lakara in setOf(Lakara.LUT, Lakara.LRT, Lakara.LRNG) || context.effectiveContext.isAshirling ||
                context.terms.getOrNull(nicIndex + 2)?.upadesha in setOf("सिँच्", "सन्"))) return true
        return context.allEffectiveTerms.any { it.id == "shap" } ||
            (isArdhadhatukaKrt && HasDerivationalEnvironment(DerivationalEnvironment.ARDHADHATUKA).matches(context))
    }

    private fun strongAffixes(context: DerivationState): Set<TingAffix> =
        when (context.effectiveContext.rupa.lakara) {
            Lakara.LOT -> setOf(
                TingAffix.TIP, TingAffix.MIP, TingAffix.VAS, TingAffix.MAS,
                TingAffix.IT, TingAffix.VAHI, TingAffix.MAHING,
            )
            Lakara.LING -> emptySet()
            else -> setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)
        }

    private fun lotAtmanepadaReady(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != Lakara.LOT) return true
        val affix = TingAffix.entries.firstOrNull { it.upadesha == context.terms.lastOrNull()?.upadesha } ?: return true
        return affix.pada != PadaType.ATMANEPADA ||
            context.allEffectiveTerms.any { it.id == "lot-at-agama" || "3.4.92" in it.establishedBySutras }
    }

    private val ikVowels = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L, Svara.LL)
}

/** 7.3.88 भूसुवोस्तिङि, the सू half: सूति of the अदादि (सूतेर्लुग्विकरणस्येदं ग्रहणम्) directly before a sārvadhātuka tiṅ ending. */
internal fun isSutiBeforeTin(stem: dev.panini.derivation.DerivationTerm, affix: dev.panini.derivation.DerivationTerm): Boolean =
    stem.sourceDhatuId == "02.0025" && affix.sourceTingAffix != null
