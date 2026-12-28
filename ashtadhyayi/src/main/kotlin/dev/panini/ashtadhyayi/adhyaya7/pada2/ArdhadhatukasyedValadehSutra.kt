package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.hasCurrentAffix
import dev.panini.shiksha.toVarnas

import dev.panini.derivation.isAshirling
import dev.panini.core.Lakara
import dev.panini.core.KrtAffix
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.HasDerivationalEnvironment
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.PhonologicalIdentity
import dev.panini.derivation.TermKind
import dev.panini.derivation.containsCurrentSequence
import dev.panini.derivation.hasAnyCurrentForm
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.matchesAnyAffix
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.35: आर्धधातुकस्येड्वलादेः. */
object ArdhadhatukasyedValadehSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.35", text = "आर्धधातुकस्येड्वलादेः",
    hindiExplanation = "सेट् धातु के बाद वलादि आर्धधातुक प्रत्यय से पहले इट् आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720035,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.IT_PROCESSING,
), DerivationSutra {
    // Ten other sūtras wait for this one, so they ask it of the same state.
    override fun matches(context: DerivationState): Boolean = context.once(this, ::takesIt)

    private fun takesIt(context: DerivationState): Boolean {
        if (dev.panini.ashtadhyayi.adhyaya6.pada4.DaridraterArdhadhatukeSutra.matches(context)) return false // अदरिद्रीत्, अदरिद्रासीत्
        val ending = context.terms.firstOrNull { it.upadesha in setOf("तासि", "स्य") && it.kind == TermKind.PRATYAYA } ?: context.terms.lastOrNull() ?: return false
        // A चुरादि root first takes its णिच् (3.1.25); the इट् of चोरयिता, चोरयिष्यति belongs after that.
        if (context.effectiveContext.rupa.lakara in setOf(Lakara.LUT, Lakara.LRT, Lakara.LRNG) &&
            context.terms.any { it.kind == TermKind.DHATU && it.gana == dev.panini.core.DhatuGana.CURADI } &&
            context.allEffectiveTerms.none { it.matchesAffix(SanadiAffix.NIC) }) return false
        if (context.vrdadiAnit()) return false
        // The markers of a kṛt affix are taken off before its first sound is looked at: शमिन्, not a वलादि घिनुण्.
        if (ending.id == "krt" && ending.itProcessingPending) return false
        if (NedVashiKrtiSutra.forbids(ending) || TitutratathasisusarakasesuCaSutra.forbids(ending)) return false
        // 7.2.11 श्र्युकः किति: भूष्णु.
        if (ending.id == "krt" && ending.hasEffectiveMarker(dev.panini.core.ItMarker.KIT) && context.terms.firstOrNull { it.kind == TermKind.DHATU }?.let(::shriOrUk) == true) return false
        // The stem is made first: चिकामयिषिष्यते, not an इट् before its सन्.
        if (context.effectiveContext.requestedSanadi.any { asked -> (asked == "सन्" || asked == "यङ्") && context.allEffectiveTerms.none { it.upadesha == asked } }) return false
        // In लिट् the इट् of सन् comes while the stem is made, before that of any ending: मुमुषिषाञ्चकार.
        if (context.effectiveContext.rupa.lakara == Lakara.LIT && sanTakesIt(context)) return true
        // After आम् the लिट् is deleted (2.4.81), so its ending takes no इट्: एधाञ्चकृषे.
        if (context.allEffectiveTerms.any { it.upadesha == "आम्" }) return false
        if (context.effectiveContext.rupa.lakara == Lakara.LIT && ending.sourceTingAffix != null) return litTakesIt(context, ending)
        // सिच् stands between the root and the tiṅ ending, so it is the valādi ārdhadhātuka affix here (अपठिषुः).
        if (context.optionalItPending() || StusudhunbhyahParasmaipadesuSutra.matches(context)) return false
        if (SnukramorAnatmanepadanimitteSutra.forbids(context)) return false // 7.2.36: क्रंस्यते
        // After a सन् or यङ् stem the इट् of the next ārdhadhātuka affix goes on that affix (बुभूषिता, अबोभूयिष्ट); the सन् of
        // 3.1.5–3.1.6 is not ārdhadhātuka itself (जुगुप्सिता). The stem has many vowels, so 7.2.10 does not bar it.
        if (sanadiStemIndex(context) != null && !sanTakesIt(context)) return sanadiTarget(context) != null
        if (sicTakesIt(context)) return true
        if (siyutTakesIt(context)) return true
        if (sanTakesIt(context)) return true
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val isTransformedLitEnding = context.effectiveContext.rupa.lakara != Lakara.LIT ||
            ending.hasAnyCurrentForm(
                PhonologicalIdentity.A, PhonologicalIdentity.ATUS, PhonologicalIdentity.US,
                PhonologicalIdentity.ATHUS, PhonologicalIdentity.VA, PhonologicalIdentity.MA,
                PhonologicalIdentity.E, PhonologicalIdentity.AATE, PhonologicalIdentity.IRE,
                PhonologicalIdentity.SE, PhonologicalIdentity.AATHE, PhonologicalIdentity.DHVE,
                PhonologicalIdentity.VAHE, PhonologicalIdentity.MAHE,
            ) || ending.matchesUpadesha("सिप्")
        val isSipLet = context.allEffectiveTerms.any { it.id == "sip-aorist" }
        val isNicEndingDhatu = context.allEffectiveTerms.any { it.matchesAffix(SanadiAffix.NIC) } &&
            !ending.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU)
        val isAniKtvaKtaLyap = (ending.matchesAnyAffix(KrtAffix.KTVA, KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.LYAP) ||
            ending.varnas == listOf(dev.panini.shiksha.Vyanjana.YA, Svara.A)) &&
            (dhatu?.hasAnyCurrentForm(
                PhonologicalIdentity.BHU, PhonologicalIdentity.KR, PhonologicalIdentity.HR,
                PhonologicalIdentity.JI, PhonologicalIdentity.CI, PhonologicalIdentity.NI,
            ) == true || dhatu?.upadesha in setOf("भू", "कृ", "हृ", "जि", "चि", "नी", "भूँ", "डुकृञ्", "हृञ्", "चिञ्", "जिञ्", "नीञ्") || ending.matchesAffix(KrtAffix.LYAP) || ending.id == "lyap_pratyaya")
        if (isAniKtvaKtaLyap && !(ending.matchesAffix(KrtAffix.KTVA) && context.terms.any { it.matchesAffix(SanadiAffix.NIC) })) return false
        // The root that 2.4.53–2.4.56 put in is aniṭ, and it comes first: वक्तुम्, ख्यातुम्, वेतुम्.
        if (context.effectiveContext.requestedKrt.isNotEmpty() && dev.panini.ashtadhyayi.adhyaya2.pada4.AjerVyaghanapohSutra.matches(context)) return false
        if (context.effectiveContext.requestedKrt.isNotEmpty() && context.terms.none { it.matchesAffix(SanadiAffix.NIC) } &&
            (context.appliedSutras.any { it in setOf("2.4.53", "2.4.54") } || dhatu?.varnas == "वी".toVarnas() || dhatu?.varnas == "वे".toVarnas() && dhatu.sourceDhatuId == "02.0043" || dhatu?.sourceDhatuId in setOf("02.0039", "02.0007"))) return false
        // The apṛkta व् of क्विप् is deleted by 6.1.67 before 7.2.35 can see a valādi affix: वेरपृक्तलोप wins over
        // the इट् of वलादि by pūrvavipratiṣedha (Mahābhāṣya on 1.4.2). गिः, पूः, not गिरिः.
        if (ending.matchesAffix(KrtAffix.KVIP)) return false
        // 7.2.8 नेड् वशि कृति: no इट् before a kṛt affix beginning with a वश् sound: याच्ञा, यत्न.
        if (ending.matchesAnyAffix(KrtAffix.NANG, KrtAffix.NAN)) return false
        // 7.2.9 तितुत्रतथसिसुसरकसेषु च: no इट् before the kṛt affix क्तिन् (ति): वृत्तिः, not वृतितिः. The vārttika
        // तितुत्रेष्वग्रहादीनाम् keeps इट् for the ग्रहादि roots (निगृहीतिः), which this guard leaves to the general rule.
        if (ending.matchesAffix(KrtAffix.KTIN) && dhatu?.upadesha?.startsWith("ग्रह") != true) return false
        // 7.2.15 यस्य विभाषा: no इट् before a niṣṭhā for a root whose इट् is optional elsewhere — the उदित् roots
        // (7.2.56 उदितो वा before क्त्वा), the ऊदित् and स्वृ-सू-धू roots (7.2.44) and the रधादि (7.2.45): ततः, शान्तः, गुप्तः.
        if (!context.hasSvarthaStem() && ending.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) && dhatu != null &&
            // So with 7.2.48: इष्ट, सोढ, लुब्ध, रिष्ट. रुष् keeps its option (7.2.28), and लुभ् of the sixth class its इट् (7.2.54).
            (optionalItRoot(dhatu) || dhatu.sourceDhatuId in setOf("06.0078", "01.0988", "04.0023", "04.0153", "01.0790", "04.0144"))) return false
        // 7.2.56 उदितो वा: before क्त्वा an उदित् root takes इट् only optionally; that sūtra gives both branches.
        if (!context.hasSvarthaStem() && ending.matchesAffix(KrtAffix.KTVA) && dhatu != null && uditRoot(dhatu) && context.terms.none { it.matchesAffix(SanadiAffix.NIC) }) return false
        // 7.2.45 रधादिभ्यश्च: the same for the रधादि roots before क्त्वा, तुमुन्, तृच्, तव्यत् (नंष्टुम्, नशितुम्).
        if (!context.hasSvarthaStem() && dhatu != null && radhadiOptionalItAffix(dhatu, ending)) return false
        if (dhatu != null && rushyadiNistha(dhatu, ending)) return false
        // 7.2.14 श्वीदितो निष्ठायाम्: nor for श्वि or an ईदित् root (जनीँ, दीपीँ): जातः, दीप्तः, शूनः.
        if (ending.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) && dhatu != null && shviOrIdit(dhatu)) return false
        // 7.2.11 श्र्युकः किति: nor for श्रि or a one-vowel root that ends in उक् as taught (लून, तीर्ण, वृत), before a kit.
        if (ending.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA) && dhatu != null && shriOrUk(dhatu) &&
            context.allEffectiveTerms.none { it.matchesAffix(SanadiAffix.NIC) }) return false
        // A ṇyanta niṣṭhā takes iṭ after णि and 6.4.52 निष्ठायां सेटि deletes णि, leaving one इ. The engine keeps णि's इ
        // for that इ (शोधित), so the root's own seṭ status adds none: गणित, not गणिइत.
        if (context.allEffectiveTerms.any { it.matchesAffix(SanadiAffix.NIC) } &&
            ending.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU)) return false

        // LIṬ is ārdhadhātuka by 3.4.114 even after the lakāra term has been
        // replaced by a freshly processed tiṅ substitution.
        val isArdhadhatuka = HasDerivationalEnvironment(DerivationalEnvironment.ARDHADHATUKA).matches(context) ||
            context.effectiveContext.rupa.lakara == Lakara.LIT || isSipLet
        val vowelInitialAfterScheduledSubstitution = ending.matchesUpadesha("ल्युट्") ||
            ending.matchesUpadesha("ण्वुल्") || ending.matchesUpadesha("घञ्") ||
            ending.hasAnyCurrentForm(PhonologicalIdentity.YU, PhonologicalIdentity.VU)
        return isArdhadhatuka &&
            // A stem in आय or ईयङ् has more than one vowel, so it is seṭ whatever its root is: गोपायिता.
            (context.hasSvarthaStem() || context.terms.any { it.kind == TermKind.DHATU && (it.itStatus == ItStatus.SET || it.itStatus == ItStatus.VET) } ||
                isNicEndingDhatu) &&
            ending.kind == TermKind.PRATYAYA &&
            !vowelInitialAfterScheduledSubstitution &&
            // वलादि is read without the it-letters: क is अ once 1.3.8 marks its क्. वल् is every hal but य्, so यत् and ण्यत् take no iṭ.
            ending.varnas.withIndex().firstOrNull { (i, _) -> ending.itDesignations.none { i >= it.start && i < it.endExclusive } }?.value.let { it != null && it !is Svara && it != dev.panini.shiksha.Vyanjana.YA } &&
            isTransformedLitEnding &&
            context.allEffectiveTerms.none { it.id == "it-agama" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatuIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val nicIndex = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) || it.matchesAffix(SanadiAffix.AYA) || it.hasCurrentAffix(SanadiAffix.IYANG) }
        val sicIndex = context.terms.indexOfFirst { isLiveSic(it) }
        val targetIndex = if (sanadiStemIndex(context) != null && !sanTakesIt(context)) requireNotNull(sanadiTarget(context))
            else if (sicTakesIt(context)) sicIndex else if (siyutTakesIt(context)) context.terms.indexOfFirst { it.id == "siyut" } else if (sanTakesIt(context)) sanIndex(context) else if (nicIndex > dhatuIndex) nicIndex + 1 else dhatuIndex + 1
        val target = context.terms[targetIndex]
        val itAgama = DerivationTerm(
            "it-agama", "इट्", TermKind.AGAMA,
            upadesha = "इट्",
            createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = target.id,
            mergeIntoAugmentTarget = false,
        )
        // The सन्'s own इट् (पिपठिष) keeps its place under another name; the new one is the इट् of the affix: पिपठिषिता.
        val terms = context.terms.map { if (it.id == "it-agama") it.copy(id = "it-agama-san") else it }
        return DerivationChange(
            context.copy(
                terms = terms.take(targetIndex) + itAgama + terms.drop(targetIndex),
                stage = maxOf(context.stage, DerivationStage.IT_PROCESSED),
            ),
            "7.2.35 inserts इट् after the seṭ root before a consonant-initial (valādi) ārddhadhātuka affix.",
        )
    }
}

/** The लिट् endings that begin with a वल् sound: थल्, व, म, से, ध्वे, वहे, महे. */
private val valadiLit = setOf(dev.panini.shiksha.Vyanjana.THA, dev.panini.shiksha.Vyanjana.VA, dev.panini.shiksha.Vyanjana.MA,
    dev.panini.shiksha.Vyanjana.SA, dev.panini.shiksha.Vyanjana.DHA)

private val kradi = setOf("कृ", "सृ", "भृ", "वृ", "स्तु", "द्रु", "स्रु", "श्रु")

/**
 * लिट् endings. 7.2.13 makes the eight krādi roots the only ones without इट्, so every other root, aniṭ or not, takes it:
 * बिभिदिव, लुलुविव, बबन्धिम. Before थल् 7.2.61 अचस्तास्वत्थल्यनिटो नित्यम् and 7.2.62 उपदेशेऽत्वतः deny it to an aniṭ root
 * that ends in a vowel or has a short अ as taught (ययाथ, पपक्थ), but not to others (बिभेदिथ, चकर्षिथ, रराधिथ), nor to a
 * substitute that तास् never has (जघसिथ, उवयिथ). वृ is krādi, yet in speech it is ववरिथ (Kāśikā on 7.2.64).
 */
private fun litTakesIt(context: DerivationState, ending: DerivationTerm): Boolean {
    if (ending.itProcessingPending || ending.kind != TermKind.PRATYAYA || context.allEffectiveTerms.any { it.id == "it-agama" }) return false
    // The ending has been replaced by its लिट् form (3.4.79–3.4.82).
    if (context.appliedSutras.none { it in setOf("3.4.79", "3.4.80", "3.4.81", "3.4.82") } || ending.varnas.firstOrNull() !in valadiLit) return false
    if (ending.upadesha in setOf("थास्", "वस्", "मस्", "थस्") && ending.varnas == ending.upadesha.toVarnas()) return false
    val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
    // Where आम् is still to come (3.1.35–3.1.37), the लिट् ending is to be deleted.
    if (context.effectiveContext.requestedSanadi.isNotEmpty() || context.hasSvarthaStem() || root.sourceDhatuId in setOf("02.0068", "02.0069") || root.upadesha == "कास्" || root.surface == "कास्" ||
        dev.panini.ashtadhyayi.adhyaya3.pada1.takesIjadiAm(root) || dev.panini.ashtadhyayi.adhyaya3.pada1.DayayasashCaSutra.governs(root)) return false
    if (BabhuthatatanthaSutra.forbidsIt(context)) return false
    val entry = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) }
    val surface = entry?.sourceSurface ?: null
    val thal = ending.upadesha == "थल्"
    // The vārttika on 7.2.13 takes कृ out when it is said with सुट्, before थल् too: संचस्करिथ, संचस्करिव.
    if (with(KrsrbhrvrstudrusrusruvoLitiSutra) { context.isSasutKr(root) }) return true
    if (surface in kradi) return thal && surface == "वृ" && root.itStatus != ItStatus.ANIT
    if (root.itStatus != ItStatus.ANIT || !thal) return true
    if ("2.4.40" in context.appliedSutras || "2.4.41" in context.appliedSutras) return true
    // 7.2.65 विभाषा सृजिदृशोः gives these two their option.
    if (surface in setOf("सृज्", "दृश्")) return false
    val taught = entry?.sourceVarnas ?: root.varnas
    return taught.last() !is Svara && Svara.A !in taught
}

private val vibhashaItRoots = setOf("स्वृ", "षूङ्", "धूञ्", "रधँ", "णशँ", "तृपँ", "दृपँ", "द्रुहँ", "मुहँ", "ष्णुहँ", "ष्णिहँ")

private fun shviOrIdit(dhatu: DerivationTerm): Boolean {
    val upadesha = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha
    // 7.2.16 आदितश्च, for the आदित् roots (ञिमिदाँ: मिन्न). त्वर् has its own option in 7.2.28, and फल् its nipātana फुल्ल.
    val marked = withoutFinalShit(upadesha)
    return marked.endsWith("ीँ") || upadesha.startsWith("ईँ") || upadesha == "टुओँश्वि" ||
        (marked.endsWith("ाँ") && upadesha !in setOf("ञित्वराँ", "ञिफलाँ"))
}

/** A षित् root writes its ष् after the nasalised it-vowel (त्रपूँष्, क्षमूँष्); that vowel still marks it ऊदित्. */
private fun withoutFinalShit(upadesha: String) = if (upadesha.endsWith("ष्")) upadesha.dropLast("ष्".length) else upadesha

private fun shriOrUk(dhatu: DerivationTerm): Boolean {
    val varnas = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceVarnas } ?: return false
    return varnas.count { it is Svara } == 1 &&
        (dhatu.sourceDhatuId == "01.1044" || varnas.last() in setOf(Svara.U, Svara.UU, Svara.R, Svara.RR))
}

/** The Dhātupāṭha upadeśa decides: a kṛdanta request carries the root without anubandhas. */
private fun optionalItRoot(dhatu: DerivationTerm): Boolean {
    val upadesha = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha
    val marked = withoutFinalShit(upadesha)
    return marked.endsWith("ुँ") || marked.endsWith("ूँ") || upadesha.startsWith("उँ") ||
        // Of these the रधादि are the divādi ones (7.2.45): the tudādi तृप् is seṭ, तृपित.
        upadesha in vibhashaItRoots && (upadesha in setOf("स्वृ", "षूङ्", "धूञ्") || radhadiRoot(dhatu))
}

internal fun isLiveSic(term: DerivationTerm): Boolean = term.upadesha == "सिँच्" && term.varnas.isNotEmpty()

/** A seṭ root before सिच्: the root's own iṭ-status decides (7.2.10 makes the ekāc anudātta roots aniṭ). */
private fun sicTakesIt(context: DerivationState): Boolean {
    val sicIndex = context.terms.indexOfFirst { isLiveSic(it) }
    if (sicIndex <= 0 || context.allEffectiveTerms.any { it.id == "it-agama" }) return false
    // 2.4.77 removes सिच् after भू, स्था, घु and the rest first: अभूत्, not अभविषीत्.
    if (dev.panini.ashtadhyayi.adhyaya2.pada4.GatisthaghupabhubhyahSicahParasmaipadesuSutra.matches(context)) return false
    if (YamaramanamatamSakCaSutra.matches(context)) return false
    val dhatu = context.terms.subList(0, sicIndex).lastOrNull { it.kind == TermKind.DHATU } ?: return false
    // With णिच् the stem has more than one vowel (7.2.10): अकारयिषाताम्.
    if (context.terms.subList(0, sicIndex).any { it.matchesAffix(SanadiAffix.NIC) }) return true
    return dhatu.itStatus == ItStatus.SET || context.hasSvarthaStem()
}

/**
 * Āśīrliṅ ātmanepada: सीयुट् is the valādi ārdhadhātuka (3.4.116) after the root, so a seṭ root takes इट् before it:
 * एधिषीष्ट, पविषीष्ट. यासुट् begins with य्, not a वल्, so the parasmaipada takes none: भूयात्.
 */
private fun siyutTakesIt(context: DerivationState): Boolean {
    if (!context.effectiveContext.isAshirling || context.allEffectiveTerms.any { it.id == "it-agama" }) return false
    val index = context.terms.indexOfFirst { it.id == "siyut" && !it.itProcessingPending }
    if (index <= 0 || context.terms[index].varnas.firstOrNull() != dev.panini.shiksha.Vyanjana.SA) return false
    val dhatu = context.terms.subList(0, index).lastOrNull { it.kind == TermKind.DHATU } ?: return false
    // A stem with णिच् has more than one vowel, so 7.2.10 does not bar the इट्: क्षमयिषीष्ट, भावयिषीष्ट.
    if (context.terms.subList(context.terms.indexOf(dhatu) + 1, index).any { it.matchesAffix(SanadiAffix.NIC) }) return true
    return dhatu.itStatus == ItStatus.SET || context.hasSvarthaStem()
}

private fun sanIndex(context: DerivationState) =
    context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }

/**
 * सन् is a valādi ārdhadhātuka affix (3.4.114) after the root, so a seṭ root takes इट् before it: सिसेविषते,
 * पिपठिषति. 7.2.12 सनि ग्रहगुहोश्च: not after ग्रह्, गुह् or a root ending in उक् (उ, ऊ, ऋ, ॠ, ऌ) as taught,
 * बुभूषति, चिकीर्षति.
 */
private fun sanTakesIt(context: DerivationState): Boolean {
    val index = sanIndex(context)
    if (index <= 0 || context.allEffectiveTerms.any { it.id == "it-agama" }) return false
    if (context.terms[index].varnas.firstOrNull() != dev.panini.shiksha.Vyanjana.SA) return false
    if (with(dev.panini.ashtadhyayi.adhyaya3.pada1.GupTijKitsadbhyahSanSutra) { context.terms[index].isNonArdhadhatukaSan() }) return false
    val dhatu = context.terms.subList(0, index).lastOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
    // A stem in णि or आय has more than one vowel (7.2.10): चुचोरयिषति, जुगोपायिषति.
    if (context.terms.subList(context.terms.indexOf(dhatu) + 1, index).any { it.matchesAffix(SanadiAffix.NIC) || it.upadesha == "णिङ्" || it.matchesAffix(SanadiAffix.AYA) })
        return SanivantardhaSutra.decided(context.terms[index]) != false && !SanivantardhaSutra.matches(context)
    // 7.2.49 first decides for its own roots: शिश्रयिषति, शिश्रीषति.
    SanivantardhaSutra.decided(context.terms[index])?.let { return it }
    if (SanivantardhaSutra.governs(dhatu)) return false
    if (dhatu.itStatus != ItStatus.SET) return false
    val entry = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) }
    val taught = entry?.derivationalSurface?.toVarnas() ?: dhatu.varnas
    if (taught.lastOrNull() in setOf(Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L)) return false
    return entry?.upadesha !in setOf("ग्रहँ", "गुहूँ")
}

/** An उदित् root as listed in the Dhātupāṭha (क्रमुँ, शमुँ): 7.2.56 उदितो वा. */
internal fun uditRoot(dhatu: DerivationTerm): Boolean {
    val upadesha = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha
    return upadesha.endsWith("ुँ") || upadesha.startsWith("उँ") // उँबुन्दिँर्: बुन्न
}

/** The stem ends in आय or ईयङ् (3.1.28–3.1.29), which the ārdhadhātuka affix then follows. */
internal fun DerivationState.hasSvarthaStem(): Boolean = terms.any { it.matchesAffix(SanadiAffix.AYA) || it.hasCurrentAffix(SanadiAffix.IYANG) || it.upadesha == "णिङ्" }

/** A सन् or यङ् stem: the affix after the root (and any इट् of the सन्). */
private fun sanadiStemIndex(context: DerivationState): Int? =
    context.terms.indexOfFirst { (it.upadesha == "सन्" || it.upadesha == "यङ्") && it.kind == TermKind.PRATYAYA }
        .takeIf { it > 0 }

/** The ārdhadhātuka तासि, स्य, सिच् or सीयुट् after that stem which has no इट् yet. */
private fun sanadiTarget(context: DerivationState): Int? {
    val stem = sanadiStemIndex(context) ?: return null
    return context.terms.withIndex().drop(stem + 1).firstOrNull { (_, term) ->
        !term.itProcessingPending && (term.kind == TermKind.PRATYAYA && term.upadesha in setOf("स्य", "सिँच्", "तासि", "तासिँ") && term.varnas.isNotEmpty() || term.id == "siyut" && context.effectiveContext.isAshirling)
    }?.index?.takeIf { context.terms[it - 1].id != "it-agama" }
}

/** 7.2.59–7.2.60: after वृत् to कृप् in the parasmaipada, once the affix after the root is known (or is meant by the lakāra). */
internal fun DerivationState.vrdadiAnit(): Boolean {
    val index = terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
    val root = terms.getOrNull(index) ?: return false
    val next = terms.getOrNull(index + 1)
    val meant = when (effectiveContext.rupa.lakara) { Lakara.LRT, Lakara.LRNG -> "स्य"; Lakara.LUT -> "तासि"; else -> null }
        .takeIf { effectiveContext.requestedSanadi.isEmpty() && (next?.sourceTingAffix != null || next?.upadesha in setOf("लृट्", "लृङ्", "लुट्")) }
    val affix = if (meant != null) next?.copy(upadesha = meant) else next
    return NaVrdbhyashCaturbhyahSutra.forbids(this, root, affix) || TasiCaKlpahSutra.forbids(this, root, affix)
}
