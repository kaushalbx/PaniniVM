package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** A compound boundary whose right member begins with वन (वनम्, वने…), and the left member before it. */
private fun vanaBoundary(state: DerivationState, accept: (DerivationTerm) -> Boolean): DerivationTerm? {
    if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (right.varnas.take(3) == listOf(Vyanjana.VA, Svara.A, Vyanjana.NA) && accept(left)) return right
    }
    return null
}

private fun vanaNatva(state: DerivationState, right: DerivationTerm, sutra: String, why: String) =
    DerivationChange(state.replaceTermVarna(right.id, 2, listOf(Vyanjana.NNA), sutra), "$sutra: ण् for the न् of वन $why.")

/**
 * 8.4.5 प्रनिरन्तःशरेक्षुप्लक्षाम्रकार्ष्यखदिरपीयूक्षाभ्योऽसंज्ञायामपि: after these prior members the न् of वन
 * becomes ण्, even when the compound is not a name. Kāśikā: प्रवणम्, निर्वणम्, अन्तर्वणम्, शरवणम्, इक्षुवणम्,
 * प्लक्षवणम्, आम्रवणम्, कार्ष्यवणम्, खदिरवणम्, पीयूक्षावणम्.
 */
object PraNirAntahSharaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.5", text = "प्रनिरन्तःशरेक्षुप्लक्षाम्रकार्ष्यखदिरपीयूक्षाभ्योऽसंज्ञायामपि",
    hindiExplanation = "प्र, निर्, अन्तर्, शर, इक्षु, प्लक्ष, आम्र, कार्ष्य, खदिर, पीयूक्षा से परे वन के नकार को असंज्ञा में भी णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840005,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val members = setOf("प्र", "निर्", "निस्", "अन्तर्", "शर", "इक्षु", "प्लक्ष", "आम्र", "कार्ष्य", "खदिर", "पीयूक्षा")
    private fun target(state: DerivationState) = vanaBoundary(state) { it.upadesha in members }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = vanaNatva(context, requireNotNull(target(context)), sutra, "after a listed prior member")
}

/**
 * 8.4.6 विभाषौषधिवनस्पतिभ्यः: after a prior member naming a herb or a tree, optionally. Vārttika
 * द्व्यक्षरत्र्यक्षरेभ्य इति वक्तव्यम्: only one of two or three syllables. Kāśikā: दूर्वावणम् / दूर्वावनम्,
 * शिरीषवणम् / शिरीषवनम्. The meaning is supplied (OSHADHI_VANASPATI); the इरिकादि exceptions are not listed.
 */
object VibhashaushadhiVanaspatibhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.6", text = "विभाषौषधिवनस्पतिभ्यः",
    hindiExplanation = "ओषधि और वनस्पति वाचक पूर्वपद से परे वन के नकार को विकल्प से णकार होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 4, optional = true, kramaValue = 840006,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) =
        if (DerivationalEnvironment.OSHADHI_VANASPATI !in state.context.environments) null
        else vanaBoundary(state) { left -> left.varnas.count { it is Svara } in 2..3 }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = vanaNatva(context, requireNotNull(target(context)), sutra, "after a herb or tree")
}

/**
 * 8.4.7 अह्नोऽदन्तात्: the न् of अह्न (5.4.88) after an अ-final prior member with र् or ष् becomes ण्.
 * Kāśikā: पूर्वाह्णः, अपराह्णः. The members have merged (पूर्व + अह्नः → पूर्वाह्नः), so the sounds are traced to the
 * padas they came from.
 */
object AhnoDantatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.7", text = "अह्नोऽदन्तात्",
    hindiExplanation = "अदन्त पूर्वपद से परे अह्न के नकार को णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840007,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): Pair<DerivationTerm, Int>? {
        if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
        for (term in state.terms) {
            val origins = term.completedPadaOrigins
            if (origins.size != term.varnas.size) continue
            val at = (1 until term.varnas.size).firstOrNull { i ->
                term.varnas[i] == Vyanjana.NA && term.varnas[i - 1] == Vyanjana.HA && i >= 2 && term.varnas[i - 2] == Svara.AA &&
                    origins[i - 2].size == 2 // the आ joins the prior member's अ and the अ of अह्न
            } ?: continue
            val leftId = origins[at - 2].firstOrNull { it != origins[at].singleOrNull() } ?: continue
            val prior = (0 until at - 2).filter { leftId in origins[it] }.map { term.varnas[it] }
            if (prior.any { it == Vyanjana.RA || it == Vyanjana.SSA }) return term to at
        }
        return null
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (term, at) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, at, listOf(Vyanjana.NNA), sutra),
            "8.4.7: ण् for the न् of अह्न after an अ-final prior member.")
    }
}

/**
 * Across a compound boundary, the न् of the right member that a र्, ष् or ऋ-vowel of the left member reaches with
 * only the interveners of 8.4.2 (अट्, कु, पु, आङ्, नुम्) between. A pada-final न् is excluded (8.4.37).
 */
internal fun crossMemberNa(state: DerivationState, left: DerivationTerm, right: DerivationTerm): Int? {
    val triggers = setOf(Vyanjana.RA, Vyanjana.SSA, Svara.R, Svara.RR)
    val trigger = left.varnas.indexOfLast { it in triggers }.takeIf { it >= 0 } ?: return null
    val ku = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA)
    val pu = setOf(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA)
    val at = setOf(Vyanjana.HA, Vyanjana.YA, Vyanjana.VA, Vyanjana.RA)
    fun passable(v: Varna) = v is Svara || v in at || v in ku || v in pu || v == Ayogavaha.ANUSVARA
    if (!left.varnas.drop(trigger + 1).all(::passable)) return null
    val target = right.varnas.indexOfFirst { !passable(it) }
    if (target < 0 || right.varnas[target] != Vyanjana.NA || target == right.varnas.lastIndex) return null
    return target
}

/** The first compound boundary passing [accept], with the न् of its right member that the left member reaches. */
private fun memberNatvaSite(state: DerivationState, needs: DerivationalEnvironment?, accept: (DerivationTerm, DerivationTerm) -> Boolean): Pair<DerivationTerm, Int>? {
    if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
    if (needs != null && needs !in state.context.environments) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (!accept(left, right)) continue
        val na = crossMemberNa(state, left, right) ?: continue
        return right to na
    }
    return null
}

private fun memberNatva(state: DerivationState, site: Pair<DerivationTerm, Int>, sutra: String, why: String) =
    DerivationChange(state.replaceTermVarna(site.first.id, site.second, listOf(Vyanjana.NNA), sutra),
        "$sutra: ण् for the न् of ${site.first.surface} $why.")

/**
 * 8.4.3 पूर्वपदात्संज्ञायामगः: in a name, a र्/ष् of the prior member makes the न् of the later one ण्, unless the
 * prior member ends in ग्. Kāśikā: द्रुणसः, वार्ध्रीणसः, खरणसः; अगः: ऋगयनम्.
 */
object PurvapadatSamjnayamAgahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.3", text = "पूर्वपदात्संज्ञायामगः",
    hindiExplanation = "संज्ञा में गकारान्त से भिन्न पूर्वपद के र्/ष् से परे उत्तरपद के नकार को णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840003,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = memberNatvaSite(state, DerivationalEnvironment.SAMJNA) { left, _ -> left.varnas.lastOrNull() != Vyanjana.GA }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(site(context)), sutra, "in a name")
}

/**
 * 8.4.4 वनं पुरगामिश्रकासिध्रकाशारिकाकोटराग्रेभ्यः: in a name, the न् of वन after पुरगा, मिश्रका, सिध्रका, शारिका,
 * कोटरा, अग्रे becomes ण्: पुरगावणम्, मिश्रकावणम्, सिध्रकावणम्, शारिकावणम्, कोटरावणम्, अग्रेवणम्. The long vowels
 * (6.3.117) are given with the member.
 */
object VanamPuragaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.4", text = "वनं पुरगामिश्रकासिध्रकाशारिकाकोटराग्रेभ्यः",
    hindiExplanation = "संज्ञा में पुरगा, मिश्रका, सिध्रका, शारिका, कोटरा, अग्रे से परे वन के नकार को णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840004,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val members = setOf("पुरगा", "मिश्रका", "सिध्रका", "शारिका", "कोटरा", "अग्रे")
    private fun target(state: DerivationState) =
        if (DerivationalEnvironment.SAMJNA !in state.context.environments) null else vanaBoundary(state) { it.upadesha in members }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = vanaNatva(context, requireNotNull(target(context)), sutra, "in a name")
}

/** 8.4.8 वाहनमाहितात्: वाहन after what is loaded on it: इक्षुवाहणम्, शरवाहणम्. */
object VahanamAhitatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.8", text = "वाहनमाहितात्",
    hindiExplanation = "आहित (लदी वस्तु) वाचक पूर्वपद से परे वाहन के नकार को णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840008,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = memberNatvaSite(state, DerivationalEnvironment.AHITA) { _, right -> right.varnas.startsWith(vahana) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(site(context)), sutra, "after what it carries")
}

/** 8.4.9 पानं देशे: पान in the name of a country's people: क्षीरपाणा उशीनराः, सुरापाणाः प्राच्याः. */
object PanamDesheSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.9", text = "पानं देशे",
    hindiExplanation = "देश अर्थ में पूर्वपद से परे पान के नकार को णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840009,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = memberNatvaSite(state, DerivationalEnvironment.DESHA) { _, right -> right.varnas.startsWith(pana) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(site(context)), sutra, "naming a country")
}

/** 8.4.10 वा भावकरणयोः: पान meaning drinking or its instrument, optionally: क्षीरपाणम् / क्षीरपानम्. */
object VaBhavaKaranayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.10", text = "वा भावकरणयोः",
    hindiExplanation = "भाव और करण अर्थ में पूर्वपद से परे पान के नकार को विकल्प से णकार होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 4, optional = true, kramaValue = 840010,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = memberNatvaSite(state, DerivationalEnvironment.BHAVA_KARANA) { _, right -> right.varnas.startsWith(pana) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(site(context)), sutra, "meaning drinking")
}

/**
 * 8.4.16 आनि लोट्: after an upasarga with र्, the न् of the loṭ ending आनि becomes ण्. Kāśikā: प्रवपाणि, परिवपाणि,
 * प्रयाणि, परियाणि. A finished verb (one with its dhātu given) ending in आनि is that loṭ ending.
 */
object AniLotSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.16", text = "आनि लोट्",
    hindiExplanation = "उपसर्गस्थ निमित्त से परे लोट् के आनि के नकार को णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840016,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState): Pair<DerivationTerm, Int>? {
        for (index in 0 until state.terms.lastIndex) {
            val left = state.terms[index]
            val verb = state.terms[index + 1]
            if (state.samjnas.none { it.targetId == left.id && it.samjna == Samjna.UPASARGA } || verb.sourceDhatuId == null) continue
            if (verb.varnas.takeLast(3) != listOf(Svara.AA, Vyanjana.NA, Svara.I)) continue
            val na = crossMemberNa(state, left, verb) ?: continue
            if (na == verb.varnas.lastIndex - 1) return verb to na
        }
        return null
    }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (verb, na) = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarna(verb.id, na, listOf(Vyanjana.NNA), sutra),
            "8.4.16: ण् for the न् of the loṭ ending आनि after an upasarga with र्.")
    }
}

private val vahana = "वाहन्".toVarnas()
private val pana = "पान्".toVarnas()
private fun List<Varna>.startsWith(prefix: List<Varna>) = size > prefix.size && subList(0, prefix.size) == prefix

private val ku = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA)

/** Vārttika on 8.4.11 (युवादीनां प्रतिषेधः): आर्ययूना, क्षत्रिययूना, प्रपक्वानि, दीर्घाह्नी keep न्. */
private val yuvadi = listOf("यू", "युव", "पक्व", "अह्न", "अहन्").map { it.toVarnas() }

/**
 * The site of 8.4.11–8.4.13: across a compound boundary, a न् of the right member that the left member's र्, ष् or
 * ऋ reaches, standing at the end of the stem (prātipadikānta or नुम्) or in the sup ending. Needs the right
 * member's [DerivationTerm.completedStem]; returns the member, the न् and the stem.
 */
private fun stemEndingNa(state: DerivationState): Triple<DerivationTerm, Int, List<Varna>>? {
    if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        val stem = right.completedStem ?: continue
        // A stem-final vowel may have merged with the ending (वाप + इन → वापेन).
        if (stem.isEmpty() || right.varnas.size < stem.size || right.varnas.take(stem.size - 1) != stem.dropLast(1)) continue
        if (yuvadi.any { right.varnas.take(it.size) == it }) continue
        val na = crossMemberNa(state, left, right) ?: continue
        if (na == stem.size - 1 || na >= stem.size) return Triple(right, na, stem)
    }
    return null
}

private fun stemEndingNatva(state: DerivationState, site: Triple<DerivationTerm, Int, List<Varna>>, sutra: String, why: String) =
    DerivationChange(state.replaceTermVarna(site.first.id, site.second, listOf(Vyanjana.NNA), sutra),
        "$sutra: ण् for the न् of ${site.first.surface} $why.")

private fun ekac(stem: List<Varna>) = stem.count { it is Svara } == 1

/**
 * 8.4.11 प्रातिपदिकान्तनुम्विभक्तिषु च: after a prior member with the cause, a न् at the end of the later member's
 * stem, or of नुम्, or in its ending, optionally becomes ण्. Kāśikā: माषवापिणौ/माषवापिनौ, माषवापाणि/माषवापानि,
 * माषवापेण/माषवापेन.
 */
object PratipadikantaNumVibhaktishuSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.11", text = "प्रातिपदिकान्तनुम्विभक्तिषु च",
    hindiExplanation = "पूर्वपद में निमित्त होने पर उत्तरपद के प्रातिपदिकान्त, नुम् और विभक्ति के नकार को विकल्प से णकार होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 4, optional = true, kramaValue = 840011,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = stemEndingNa(state)?.takeIf { (_, _, stem) -> !ekac(stem) && stem.none { it in ku } }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = stemEndingNatva(context, requireNotNull(site(context)), sutra, "at the stem's end or in its ending")
}

/** 8.4.12 एकाजुत्तरपदे णः: when the later member is of one vowel, always ण्: वृत्रहणौ, क्षीरपाणि, सुरापेण. */
object EkajUttarapadeNahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.12", text = "एकाजुत्तरपदे णः",
    hindiExplanation = "एकाच् उत्तरपद होने पर प्रातिपदिकान्त, नुम् और विभक्ति के नकार को नित्य णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840012,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = stemEndingNa(state)?.takeIf { ekac(it.third) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = stemEndingNatva(context, requireNotNull(site(context)), sutra, "after a one-vowel later member")
}

/** 8.4.13 कुमति च: when the later member has a k-class sound, always ण्: वस्त्रयुगिणौ, खरयुगाणि, वस्त्रयुगेण. */
object KumatiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.13", text = "कुमति च",
    hindiExplanation = "कवर्गयुक्त उत्तरपद होने पर प्रातिपदिकान्त, नुम् और विभक्ति के नकार को नित्य णकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840013,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = stemEndingNa(state)?.takeIf { (_, _, stem) -> !ekac(stem) && stem.any { it in ku } }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = stemEndingNatva(context, requireNotNull(site(context)), sutra, "after a later member with a k-class sound")
}
