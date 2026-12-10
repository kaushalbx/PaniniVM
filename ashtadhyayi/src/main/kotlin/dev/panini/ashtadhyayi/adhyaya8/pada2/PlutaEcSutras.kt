package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.*
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.*
import dev.panini.sutra.*

private fun DerivationState.has(term: DerivationTerm, samjna: Samjna) = samjnas.any { it.targetId == term.id && it.samjna == samjna }

/**
 * 8.2.107 एचोऽप्रगृह्यस्यादूराद्धूते पूर्वस्यार्धस्यादुत्तरस्येदुतौ: of a pluta एच् that is not pragṛhya, and not in
 * calling from afar, the first half becomes (pluta) आ and the second half इ (for ए, ऐ) or उ (for ओ, औ).
 * Kāśikā: अग्निभूते → अग्निभूता३इ, पटो → पटा३उ. Only in the five situations of [ecSplitAllowed]; not in calling from afar.
 */
object EcoApragrhyasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.107", text = "एचोऽप्रगृह्यस्यादूराद्धूते पूर्वस्यार्धस्यादुत्तरस्येदुतौ",
    hindiExplanation = "दूर से बुलाने के अतिरिक्त अप्रगृह्य प्लुत एच् के पूर्वार्ध को आ और उत्तरार्ध को इ/उ होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820107,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val halves = mapOf(Svara.E to Svara.I, Svara.AI to Svara.I, Svara.O to Svara.U, Svara.AU to Svara.U)
    private fun target(state: DerivationState) = if (!ecSplitAllowed(state)) null else state.terms.firstOrNull { term ->
        term.varnas.lastOrNull() in halves && state.has(term, Samjna.Phono.PLUTA) && !state.has(term, Samjna.PRAGRHYA) &&
            state.substitutions.none { it.targetId == term.id && it.sutra == sutra }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        val second = halves.getValue(term.varnas.last() as Svara)
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(Svara.AA, second), sutra),
            "8.2.107 splits the pluta ${term.varnas.last().devanagari} of ${term.surface} into आ३ and ${second.devanagari}.")
    }
}

/**
 * 8.2.108 तयोर्य्वावचि संहितायाम्: the इ and उ of 8.2.107 become य् and व् before a vowel, in close contact.
 * Kāśikā: अग्ना३यिन्द्रम्, पटा३वुदकम्.
 */
object TayorYvavAciSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.108", text = "तयोर्य्वावचि संहितायाम्",
    hindiExplanation = "प्लुत एच् से बने इ और उ को अच् परे होने पर संहिता में क्रमशः य् और व् होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820108,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): DerivationTerm? = (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val term = state.terms[i]
        val next = state.terms[i + 1].varnas.firstOrNull()
        term.takeIf {
            term.varnas.lastOrNull() in setOf(Svara.I, Svara.U) && next != null && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AC, next) &&
                state.substitutions.any { it.targetId == term.id && it.sutra == "8.2.107" }
        }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        val semivowel = if (term.varnas.last() == Svara.I) Vyanjana.YA else Vyanjana.VA
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(semivowel), sutra),
            "8.2.108 makes the ${term.varnas.last().devanagari} of the split pluta ${semivowel.devanagari} before a vowel.")
    }
}

/** Whether [term] carries a pluta, on its ṭi (the term itself) or on one vowel (`id@-k`, k counted from the word end, 8.2.86, 8.2.91, 8.2.92). */
internal fun DerivationState.hasAnyPluta(term: DerivationTerm) = samjnas.any {
    it.samjna == Samjna.Phono.PLUTA && (it.targetId == term.id || it.targetId.startsWith(term.id + "@"))
}

/* Counted from the end, since sandhi at the start of the word (पूर्वरूप, एकादेश) would shift an index from the start. */
private fun vowelPluta(term: DerivationTerm, index: Int) = SamjnaAssignment("${term.id}@-${term.varnas.size - index}", Samjna.Phono.PLUTA)

/** The word as given, before tripādī changes such as jaśtva (श्रौषट् → श्रौषड्) alter its sounds. */
private fun DerivationTerm.word() = upadesha.toVarnas()

/**
 * The vowel sandhis a pluta word would otherwise undergo first. 6.1.125 प्लुतप्रगृह्या अचि नित्यम् names the pluta, so
 * by its own statement the tripādī pluta counts as made before them (अङ्ग कूज३ इदानीम्, not कूजेदानीम्).
 */
internal val vowelSandhiBeforePluta = setOf("6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.101", "6.1.109")

private fun DerivationState.env(e: DerivationalEnvironment) = e in context.environments

private val ecSplitSituations = setOf(DerivationalEnvironment.PRASHNANTA, DerivationalEnvironment.ABHIPUJITA,
    DerivationalEnvironment.VICARYAMANA, DerivationalEnvironment.PRATYABHIVADA, DerivationalEnvironment.YAJYANTA)
private val plutaSituations = ecSplitSituations + setOf(DerivationalEnvironment.DURAD_DHUTA, DerivationalEnvironment.BHARTSANA,
    DerivationalEnvironment.PRATISHRAVANA, DerivationalEnvironment.NIGRHYANUYOGA, DerivationalEnvironment.PRSHTA_PRATIVACANA,
    DerivationalEnvironment.ABHYADANA, DerivationalEnvironment.YAJNAKARMA, DerivationalEnvironment.PRANAVA,
    DerivationalEnvironment.AGNIT_PRESHANA, DerivationalEnvironment.UPAMA, DerivationalEnvironment.ASUYA,
    DerivationalEnvironment.SAMMATI, DerivationalEnvironment.KOPA, DerivationalEnvironment.KUTSANA,
    DerivationalEnvironment.KSHIYA, DerivationalEnvironment.ASHIH, DerivationalEnvironment.PRAISHA, DerivationalEnvironment.AKHYANA)

/**
 * The Kāśikā on 8.2.107 limits the split to a pluta made in a question, in praise, in weighing alternatives, in
 * answering a greeting, or at the end of a yājyā; अदूराद्धूते is then implied. A pluta the caller gives with no
 * situation is taken as one of these.
 */
internal fun ecSplitAllowed(state: DerivationState) = state.context.environments.let { envs ->
    envs.none { it in plutaSituations } || envs.any { it in ecSplitSituations }
}

/**
 * 8.2.82 वाक्यस्य टेः प्लुत उदात्तः (adhikāra): the ṭi of the sentence, here the last pada, becomes pluta in the
 * situations that follow. The pluta is marked with the PLUTA saṃjñā; 8.2.107 then splits an एच्.
 */
private fun sentenceFinalPluta(state: DerivationState, situations: Set<DerivationalEnvironment>): DerivationTerm? {
    if (situations.none { it in state.context.environments }) return null
    val last = state.terms.lastOrNull { it.surface.isNotEmpty() } ?: return null
    return last.takeIf { term -> term.varnas.any { it is Svara } && unmarked(state, term) }
}

private fun unmarked(state: DerivationState, term: DerivationTerm) = term.varnas.any { it is Svara } &&
    !state.hasAnyPluta(term) && state.substitutions.none { it.targetId == term.id && it.sutra == "8.2.107" }

private fun markPluta(state: DerivationState, term: DerivationTerm, why: String, sutra: String) =
    DerivationChange(state.withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.Phono.PLUTA))), "$sutra: the ṭi of ${term.surface} is pluta $why.")

private fun isTinanta(term: DerivationTerm) = term.formedPadaRupa?.lakara != null || term.sourceTingAffix != null

/** 8.2.83 प्रत्यभिवादेऽशूद्रे: in answering a greeting, except to a śūdra. Kāśikā: आयुष्मानेधि देवदत्त३. */
object PratyabhivadeAshudreSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.83", text = "प्रत्यभिवादेऽशूद्रे",
    hindiExplanation = "शूद्र से भिन्न के प्रत्यभिवादन वाक्य की टि को प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820083,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val situations = setOf(DerivationalEnvironment.PRATYABHIVADA)
    override fun matches(context: DerivationState) = sentenceFinalPluta(context, situations) != null
    override fun apply(context: DerivationState) =
        markPluta(context, requireNotNull(sentenceFinalPluta(context, situations)), "in answering a greeting", sutra)
}

private val haiHe = setOf("है".toVarnas(), "हे".toVarnas())

/** 8.2.84 दूराद्धूते च: also in calling from afar. Kāśikā: आगच्छ भो माणवक देवदत्त३. 8.2.107 does not split it. */
object DuradDhuteCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.84", text = "दूराद्धूते च",
    hindiExplanation = "दूर से बुलाने में वाक्य की टि को प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820084,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val situations = setOf(DerivationalEnvironment.DURAD_DHUTA)
    override fun matches(context: DerivationState) = context.terms.none { it.word() in haiHe } && sentenceFinalPluta(context, situations) != null
    override fun apply(context: DerivationState) =
        markPluta(context, requireNotNull(sentenceFinalPluta(context, situations)), "in calling from afar", sutra)
}

/**
 * A sūtra of 8.2.83–8.2.105 that makes a ṭi pluta in a speech situation; by default the sentence-final one,
 * or the word [target] picks.
 */
class SituationPlutaSutra(number: String, text: String, hindi: String, krama: Int,
    private val situations: Set<DerivationalEnvironment>, private val why: String,
    optional: Boolean = false,
    private val target: (DerivationState) -> DerivationTerm? = { sentenceFinalPluta(it, situations) },
) : Sutra<DerivationState, DerivationChange>(
        number = number, text = text, hindiExplanation = hindi,
        type = if (optional) SutraType.VIBHASHA else SutraType.NITYA, chapter = 8, pada = 2, optional = optional, kramaValue = krama,
        role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
        stage = SutraStage.VOWEL_SANDHI, blocks = vowelSandhiBeforePluta,
    ), DerivationSutra {
        override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null
        override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), why, sutra)
    }

/** 8.2.95 आम्रेडितं भर्त्सने: in a threat the repeated word (the āmreḍita, last) is pluta: चौर चौर३, दस्यो दस्यो३. */
/**
 * 8.2.95 आम्रेडितं भर्त्सने: in a threat the repeated word (the āmreḍita) is pluta, wherever the pair stands: चौरचौर३,
 * दस्यो दस्यो३ घातयिष्यामि त्वा. Vārttika भर्त्सने पर्यायेण: either one may be, so also चौर३ चौर.
 */
object AmreditamBhartsaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.95", text = "आम्रेडितं भर्त्सने",
    hindiExplanation = "भर्त्सन में आम्रेडित की टि को प्लुत होता है; वार्त्तिक से पर्याय से पूर्व को भी।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820095,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI, blocks = vowelSandhiBeforePluta,
), DerivationSutra {
    override val hasAlternatives = true
    private fun pair(state: DerivationState) = if (!state.env(DerivationalEnvironment.BHARTSANA)) null
        else state.terms.filter { it.surface.isNotEmpty() }.zipWithNext().firstOrNull { (a, b) ->
            a.word() == b.word() && unmarked(state, a) && unmarked(state, b)
        }
    override fun matches(context: DerivationState) = pair(context) != null
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (first, second) = requireNotNull(pair(state))
        return listOf(markPluta(state, second, "as the āmreḍita of a threat", sutra),
            markPluta(state, first, "as the first of the pair in a threat (vārttika भर्त्सने पर्यायेण)", sutra))
    }
    override fun apply(context: DerivationState) = applyAll(context).first()
}

private val nu = "नु".toVarnas()
private fun nuAlternatives(state: DerivationState) = state.terms.filter { it.varnas.size > nu.size && it.varnas.takeLast(nu.size) == nu || it.word() == nu }

/**
 * 8.2.97 विचार्यमाणानाम्: in weighing alternatives: होतव्यं दीक्षितस्य गृहा३इ (8.2.107 splits the ए). Where
 * the alternatives are set out with नु, in the Veda each is pluta; in ordinary speech 8.2.98 restricts it.
 */
val VicaryamananamSutra = SituationPlutaSutra("8.2.97", "विचार्यमाणानाम्",
    "विचार किए जाते वाक्यों की टि को प्लुत होता है।", 820097, setOf(DerivationalEnvironment.VICARYAMANA), "in weighing alternatives") { state ->
    val alternatives = nuAlternatives(state)
    when {
        alternatives.size < 2 -> sentenceFinalPluta(state, setOf(DerivationalEnvironment.VICARYAMANA))
        state.env(DerivationalEnvironment.CHANDAS) -> alternatives.firstOrNull { unmarked(state, it) }
        else -> null
    }
}

/** 8.2.98 पूर्वं तु भाषायाम्: in ordinary speech only the first alternative is pluta: अहिर्नु३ रज्जुर्नु, लोष्ठो नु३ कपोतो नु. */
val PurvamTuBhashayamSutra = SituationPlutaSutra("8.2.98", "पूर्वं तु भाषायाम्",
    "भाषा में विचार्यमाण वाक्यों में से पूर्व की ही टि को प्लुत होता है।", 820098, setOf(DerivationalEnvironment.VICARYAMANA), "as the first alternative") { state ->
    val alternatives = nuAlternatives(state)
    alternatives.firstOrNull()?.takeIf { alternatives.size >= 2 && !state.env(DerivationalEnvironment.CHANDAS) && unmarked(state, it) }
}

/** 8.2.99 प्रतिश्रवणे च: in answering a call or granting a request: गां मे देहि भोः — हन्त ते ददामि३. */
val PratishravaneCaSutra = SituationPlutaSutra("8.2.99", "प्रतिश्रवणे च",
    "प्रतिश्रवण (अभ्युपगम, प्रतिज्ञा, श्रवणाभिमुख्य) में वाक्य की टि को प्लुत होता है।", 820099, setOf(DerivationalEnvironment.PRATISHRAVANA), "in answering")

/** 8.2.100 अनुदात्तं प्रश्नान्ताभिपूजितयोः: at the end of a question, or in praise: …अग्निभूता३इ. The accent is not modelled. */
val PrashnantaSutra = SituationPlutaSutra("8.2.100", "अनुदात्तं प्रश्नान्ताभिपूजितयोः",
    "प्रश्न के अन्त में और अभिपूजित में वाक्य की टि को अनुदात्त प्लुत होता है।", 820100,
    setOf(DerivationalEnvironment.PRASHNANTA, DerivationalEnvironment.ABHIPUJITA), "at the end of a question or in praise")

/** The है or हे of a call from afar that has not yet been made pluta. */
private fun haiHeTerm(state: DerivationState): DerivationTerm? =
    if (!state.env(DerivationalEnvironment.DURAD_DHUTA)) null
    else state.terms.firstOrNull { it.word() in haiHe && !state.hasAnyPluta(it) }

/**
 * 8.2.85 हैहेप्रयोगे हैहयोः: in calling from afar (anuvṛtti of 8.2.84), when है or हे is used, that है/हे is
 * pluta instead of the sentence's ṭi. Kāśikā: है३ देवदत्त, देवदत्त है३. Being a call from afar, 8.2.107 does not split it.
 */
object HaiHePrayogeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.85", text = "हैहेप्रयोगे हैहयोः",
    hindiExplanation = "दूर से बुलाने में है/हे का प्रयोग होने पर उन्हीं है/हे को प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820085,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = haiHeTerm(context) != null
    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(haiHeTerm(context)), "as the है/हे of a call", sutra)
}

/**
 * 8.2.86 गुरोरनृतोऽनन्त्यस्याप्येकैकस्य प्राचाम्: in a call from afar, in the view of the eastern teachers, a heavy
 * vowel other than ऋ may be pluta even when it is not the last, one at a time. Kāśikā: दे३वदत्त, देवद३त्त, देवदत्त३;
 * य३ज्ञदत्त, यज्ञद३त्त; कृष्णमि३त्र (not the ऋ). Optional: declining keeps the last-vowel pluta of 8.2.84.
 */
object GurorAnrtahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.86", text = "गुरोरनृतोऽनन्त्यस्याप्येकैकस्य प्राचाम्",
    hindiExplanation = "दूर से बुलाने में प्राचीन आचार्यों के मत से ऋ से भिन्न अनन्त्य गुरु वर्ण को भी एक-एक करके प्लुत होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = true, kramaValue = 820086,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val long = setOf(Svara.AA, Svara.II, Svara.UU, Svara.LL, Svara.E, Svara.AI, Svara.O, Svara.AU)
    private fun term(state: DerivationState) = if (!state.env(DerivationalEnvironment.DURAD_DHUTA)) null
        else state.terms.lastOrNull { it.surface.isNotEmpty() }?.takeIf { t -> state.samjnas.any { it.targetId == t.id && it.samjna == Samjna.Phono.PLUTA } }
    private fun candidates(term: DerivationTerm): List<Int> {
        val v = term.varnas
        val last = v.indexOfLast { it is Svara }
        return v.indices.filter { i ->
            val s = v[i]
            i < last && s is Svara && s != Svara.R && s != Svara.RR &&
                (s in long || (v.getOrNull(i + 1).let { it != null && it !is Svara } && v.getOrNull(i + 2).let { it != null && it !is Svara }))
        }
    }
    override fun matches(context: DerivationState) = term(context)?.let { candidates(it).isNotEmpty() } == true
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val term = requireNotNull(term(state))
        val keepLast = DerivationChange(state.copy(samjnas = state.samjnas - SamjnaAssignment(term.id, Samjna.Phono.PLUTA) + SamjnaAssignment("${term.id}@last", Samjna.Phono.PLUTA)),
            "$sutra: the last vowel of ${term.surface} stays pluta (8.2.84).")
        return listOf(keepLast) + candidates(term).map { i ->
            DerivationChange(state.copy(samjnas = state.samjnas - SamjnaAssignment(term.id, Samjna.Phono.PLUTA) + vowelPluta(term, i)),
                "$sutra: the heavy ${term.varnas[i].devanagari} of ${term.surface} is pluta instead of its last vowel.")
        }
    }
    override fun apply(context: DerivationState) = applyAll(context).first()
}

/** 8.2.87 ओमभ्यादाने: the ओम् that begins a recitation is pluta: ओ३म् अग्निमीळे पुरोहितम्; not ओमित्येतदक्षरम्. */
val OmAbhyadaneSutra = SituationPlutaSutra("8.2.87", "ओमभ्यादाने",
    "आरम्भ में ओम् को प्लुत होता है।", 820087, setOf(DerivationalEnvironment.ABHYADANA), "at the start of a recitation") { state ->
    state.terms.firstOrNull { it.surface.isNotEmpty() }?.takeIf { it.word() == "ओम्".toVarnas() && unmarked(state, it) }
}

/** 8.2.88 ये यज्ञकर्मणि: in a sacrificial act ये is pluta; the Kāśikā allows it only in ये३ यजामहे. */
val YeYajnakarmaniSutra = SituationPlutaSutra("8.2.88", "ये यज्ञकर्मणि",
    "यज्ञकर्म में (ये यजामहे में) ये को प्लुत होता है।", 820088, setOf(DerivationalEnvironment.YAJNAKARMA), "in ये यजामहे") { state ->
    state.terms.zipWithNext().firstOrNull { (ye, next) -> ye.word() == "ये".toVarnas() && next.word() == "यजामहे".toVarnas() && unmarked(state, ye) }?.first
}

/**
 * 8.2.89 प्रणवष्टेः: in a sacrificial act, the ṭi at the end of a ṛc's pāda is replaced by the praṇava ओम्, pluta:
 * अपां रेतांसि जिन्वतो३म् (for जिन्वति). The caller says with PRANAVA that the pāda is so recited.
 */
object PranavaTehSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.89", text = "प्रणवष्टेः",
    hindiExplanation = "यज्ञकर्म में पाद के अन्त की टि के स्थान पर प्लुत प्रणव (ओ३म्) होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820089,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = if (!state.env(DerivationalEnvironment.PRANAVA)) null
        else state.terms.lastOrNull { it.surface.isNotEmpty() }?.takeIf { t ->
            t.varnas.any { it is Svara } && state.substitutions.none { it.targetId == t.id && it.sutra == sutra }
        }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        val ti = term.varnas.indexOfLast { it is Svara }
        val replaced = context.replaceTermVarnaRange(term.id, ti, term.varnas.size - ti, listOf(Svara.O, Vyanjana.MA), emptyMap(), sutra)
        return DerivationChange(replaced.withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.Phono.PLUTA))),
            "$sutra: the ṭi of ${term.surface} becomes the pluta praṇava ओ३म्.")
    }
}

/** 8.2.90 याज्यान्तः: in a sacrificial act, the ṭi at the end of the yājyā is pluta: स्तोमैर्विधेमाग्नया३इ (8.2.107). */
val YajyantahSutra = SituationPlutaSutra("8.2.90", "याज्यान्तः",
    "यज्ञकर्म में याज्या के अन्त की टि को प्लुत होता है।", 820090, setOf(DerivationalEnvironment.YAJYANTA), "at the end of the yājyā")

/**
 * 8.2.91 ब्रूहिप्रेष्यश्रौषड्वौषडावहानामादेः: in a sacrificial act, the first vowel of ब्रूहि, प्रेष्य, श्रौषट्,
 * वौषट्, आवह is pluta: अग्नयेऽनुब्रू३हि, प्रे३ष्य, श्रौ३षट्, वौ३षट्. Optional, as the Kāśikā takes these in the Veda.
 */
object BruhiPreshyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.91", text = "ब्रूहिप्रेष्यश्रौषड्वौषडावहानामादेः",
    hindiExplanation = "यज्ञकर्म में ब्रूहि, प्रेष्य, श्रौषट्, वौषट्, आवह के आदि को प्लुत होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = true, kramaValue = 820091,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val words = listOf("ब्रूहि", "प्रेष्य", "श्रौषट्", "वौषट्", "आवह").map { it.toVarnas() }
    private fun site(state: DerivationState): Pair<DerivationTerm, Int>? = if (!state.env(DerivationalEnvironment.YAJNAKARMA)) null
        else state.terms.firstNotNullOfOrNull { t ->
            val word = words.firstOrNull { t.word().size >= it.size && t.word().takeLast(it.size) == it } ?: return@firstNotNullOfOrNull null
            val start = t.varnas.size - word.size
            (start + word.indexOfFirst { it is Svara }).takeIf { !state.hasAnyPluta(t) }?.let { t to it }
        }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (term, i) = requireNotNull(site(context))
        return DerivationChange(context.withSamjnas(setOf(vowelPluta(term, i))), "$sutra: the first vowel of ${term.surface} is pluta.")
    }
}

/**
 * 8.2.92 अग्नीत्प्रेषणे परस्य च: in the dispatch of the agnīdh, the first vowel and the next are pluta: ओ३ श्रा३वय,
 * आ३ श्रा३वय. The Kāśikā limits it to this call by vyavasthita vibhāṣā.
 */
object AgnitPreshaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.92", text = "अग्नीत्प्रेषणे परस्य च",
    hindiExplanation = "अग्नीत् के प्रेषण में आदि और उसके परवर्ती को प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820092,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val openers = setOf("ओ".toVarnas(), "आ".toVarnas())
    private fun site(state: DerivationState) = if (!state.env(DerivationalEnvironment.AGNIT_PRESHANA)) null
        else state.terms.zipWithNext().firstOrNull { (a, b) -> a.word() in openers && b.word() == "श्रावय".toVarnas() && !state.hasAnyPluta(a) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (first, next) = requireNotNull(site(context))
        return DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(first.id, Samjna.Phono.PLUTA), vowelPluta(next, next.varnas.indexOfFirst { it is Svara }))),
            "$sutra: ${first.surface} and the first vowel of ${next.surface} are pluta.")
    }
}

/** 8.2.94 निगृह्यानुयोगे च: repeating an opponent's claim as a question, to refute it; optional (विभाषा, from 8.2.93): अद्य श्राद्धमित्यात्थ३ / इत्यात्थ. */
val NigrhyanuyogeSutra = SituationPlutaSutra("8.2.94", "निगृह्यानुयोगे च",
    "निग्रह करके अनुयोग में वाक्य की टि को प्लुत होता है।", 820094, setOf(DerivationalEnvironment.NIGRHYANUYOGA), "in questioning to refute", optional = true)

private val hi = "हि".toVarnas()

/** 8.2.93 विभाषा पृष्टप्रतिवचने हेः: in answering a question, हि is optionally pluta: अकार्षं हि३ / अकार्षं हि. */
val HerPrshtaPrativacaneSutra = SituationPlutaSutra("8.2.93", "विभाषा पृष्टप्रतिवचने हेः",
    "पूछे गए प्रश्न के उत्तर में हि को विकल्प से प्लुत होता है।", 820093, setOf(DerivationalEnvironment.PRSHTA_PRATIVACANA),
    "as the हि of an answer", optional = true) { state -> state.terms.firstOrNull { it.word() == hi && unmarked(state, it) } }

/** A finite verb that the sentence continues past (ākāṅkṣa). */
private fun expectantTin(state: DerivationState, after: (Int) -> Boolean = { true }): DerivationTerm? {
    val words = state.terms.filter { it.surface.isNotEmpty() }
    return words.indices.firstOrNull { i -> i < words.lastIndex && isTinanta(words[i]) && after(i) && unmarked(state, words[i]) }?.let(words::get)
}

/** 8.2.96 अङ्गयुक्तं तिङ् आकाङ्क्षम्: in a threat, a verb with अङ्ग that the sentence continues is pluta: अङ्ग कूज३, इदानीं ज्ञास्यसि जाल्म. */
val AngaYuktamTinSutra = SituationPlutaSutra("8.2.96", "अङ्गयुक्तं तिङ् आकाङ्क्षम्",
    "भर्त्सन में अङ्ग से युक्त साकाङ्क्ष तिङन्त को प्लुत होता है।", 820096, setOf(DerivationalEnvironment.BHARTSANA), "as a verb with अङ्ग in a threat") { state ->
    val words = state.terms.filter { it.surface.isNotEmpty() }
    expectantTin(state) { i -> i > 0 && words[i - 1].word() == "अङ्ग".toVarnas() }
}

/** 8.2.101 चिदिति चोपमार्थे प्रयुज्यमाने: with चित् meaning "like": अग्निचिद् भाया३त् (अग्निरिव भायात्). */
val CidUpamartheSutra = SituationPlutaSutra("8.2.101", "चिदिति चोपमार्थे प्रयुज्यमाने",
    "उपमा के अर्थ में चित् का प्रयोग होने पर वाक्य की टि को अनुदात्त प्लुत होता है।", 820101, setOf(DerivationalEnvironment.UPAMA), "with चित् of comparison") { state ->
    if (state.terms.none { it.word() == "चित्".toVarnas() || it.word() == "चिद्".toVarnas() }) null
    else sentenceFinalPluta(state, setOf(DerivationalEnvironment.UPAMA))
}

/** 8.2.102 उपरिस्विदासीदिति च: the ṭi of उपरि स्विदासीत् is pluta: उपरि स्विदासी३त्. */
object UparisvidasidSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.102", text = "उपरिस्विदासीदिति च",
    hindiExplanation = "उपरि स्विदासीत् की टि को अनुदात्त प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820102,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val phrase = listOf("उपरि", "स्वित्", "आसीत्").map { it.toVarnas() }
    private fun same(a: List<Varna>, b: List<Varna>) = a == b || (a.size == b.size && a.dropLast(1) == b.dropLast(1) && a.last() == Vyanjana.DA && b.last() == Vyanjana.TA)
    private fun target(state: DerivationState) = state.terms.windowed(3).firstOrNull { w ->
        w.indices.all { same(w[it].word(), phrase[it]) } && unmarked(state, w[2])
    }?.get(2)
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "in उपरि स्विदासीत्", sutra)
}

/**
 * 8.2.103 स्वरितमाम्रेडितेऽसूयासम्मतिकोपकुत्सनेषु: with envy, approval, anger or contempt, the word before its
 * repetition is (svarita) pluta: माणवक३ माणवक. The Kāśikā allows the unpluta repetition too, so it is optional.
 */
val SvaritamAmreditaSutra = SituationPlutaSutra("8.2.103", "स्वरितमाम्रेडितेऽसूयासम्मतिकोपकुत्सनेषु",
    "असूया, सम्मति, कोप, कुत्सन में आम्रेडित परे होने पर पूर्व की टि को स्वरित प्लुत होता है।", 820103,
    setOf(DerivationalEnvironment.ASUYA, DerivationalEnvironment.SAMMATI, DerivationalEnvironment.KOPA, DerivationalEnvironment.KUTSANA),
    "before its repetition", optional = true) { state ->
    state.terms.filter { it.surface.isNotEmpty() }.zipWithNext().firstOrNull { (a, b) -> a.word() == b.word() && unmarked(state, a) }?.first
}

/** 8.2.104 क्षियाशीःप्रैषेषु तिङ् आकाङ्क्षम्: in reproach, blessing or command, a verb the sentence continues is pluta: कटं कुरु३ ग्रामं च गच्छ. */
val KshiyashihPraisheshuSutra = SituationPlutaSutra("8.2.104", "क्षियाशीःप्रैषेषु तिङ् आकाङ्क्षम्",
    "क्षिया, आशीः, प्रैष में साकाङ्क्ष तिङन्त को स्वरित प्लुत होता है।", 820104,
    setOf(DerivationalEnvironment.KSHIYA, DerivationalEnvironment.ASHIH, DerivationalEnvironment.PRAISHA), "as a verb awaiting its sequel") { expectantTin(it) }

/** 8.2.105 अनन्त्यस्यापि प्रश्नाख्यानयोः: in a question or a report, every word's ṭi is pluta: अगम३ः पूर्वा३न् ग्रामा३न् अग्निभूता३इ. */
val AnantyasyapiSutra = SituationPlutaSutra("8.2.105", "अनन्त्यस्यापि प्रश्नाख्यानयोः",
    "प्रश्न और आख्यान में अनन्त्य पद की टि को भी स्वरित प्लुत होता है।", 820105,
    setOf(DerivationalEnvironment.PRASHNANTA, DerivationalEnvironment.AKHYANA), "in a question or report") { state ->
    state.terms.firstOrNull { it.surface.isNotEmpty() && unmarked(state, it) }
}
