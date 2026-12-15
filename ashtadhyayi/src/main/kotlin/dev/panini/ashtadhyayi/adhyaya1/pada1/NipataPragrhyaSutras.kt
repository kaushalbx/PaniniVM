package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** A completed pada that is a nipāta: the saṃjñā is given (1.4.57 चादयोऽसत्त्वे, 1.4.58 प्रादयः), never read from spelling. */
private fun nipatas(context: DerivationState): List<DerivationTerm> = context.terms.filter { term ->
    context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.NIPATA } &&
        context.samjnas.none { it.targetId == term.id && it.samjna == Samjna.PRAGRHYA }
}

/**
 * 1.1.14 निपात एकाजनाङ्: a nipāta that is a single vowel, other than आङ्, is pragṛhya. Kāśikā: इ इन्द्रं पश्य,
 * उ उत्तिष्ठ, आ एवं नु मन्यसे; but आङ् (ईषदर्थे क्रियायोगे मर्यादाभिविधौ च) joins: आ + उदकान्तात् is ओदकान्तात्.
 */
object NipataEkajAnangSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.14", text = "निपात एकाजनाङ्",
    hindiExplanation = "आङ् को छोड़कर केवल एक स्वर वाला निपात प्रगृह्य होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110014,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = nipatas(context).filter { term ->
        term.varnas.size == 1 && term.varnas.single() is Svara && term.upadesha != "आङ्" &&
            !isUnBeforeIti(context, term) // 1.1.17 उञः makes that one optional
    }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.14 designates a nipāta of a single vowel, not आङ्, as pragṛhya.")
}

/** 1.1.15 ओत्: a nipāta ending in ओ (1.1.72 येन विधिस्तदन्तस्य) is pragṛhya. Kāśikā: अहो इति, उताहो इति. */
object OtSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.15", text = "ओत्",
    hindiExplanation = "ओकारान्त निपात प्रगृह्य होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110015,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = nipatas(context).filter { it.varnas.lastOrNull() == Svara.O }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.15 designates a nipāta ending in ओ as pragṛhya.")
}

/**
 * 1.1.16 सम्बुद्धौ शाकल्यस्येतावनार्षे: in Śākalya's view the ओ of a sambuddhi (the vocative singular) is pragṛhya
 * before a non-Vedic इति, so the option stands beside ordinary sandhi. Kāśikā: वायो इति, वायविति; with 8.3.19, वाय इति.
 */
object SambuddhauShakalyasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.16", text = "सम्बुद्धौ शाकल्यस्येतावनार्षे",
    hindiExplanation = "शाकल्य के मत में अनार्ष इति परे होने पर सम्बुद्धि-निमित्तक ओकार प्रगृह्य होता है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110016,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = context.terms.zipWithNext().filter { (left, right) ->
        val rupa = left.formedPadaRupa
        rupa != null && rupa.isVocative && rupa.vacana == dev.panini.core.Vacana.EKAVACANA &&
            left.varnas.lastOrNull() == Svara.O && right.surface == "इति" &&
            context.samjnas.none { it.targetId == left.id && it.samjna == Samjna.PRAGRHYA }
    }.map { it.first }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.16 optionally designates the ओ of a sambuddhi before इति as pragṛhya (Śākalya).")
}

/** उञ्, the nipāta उ, directly before the pada इति. */
private fun isUnBeforeIti(context: DerivationState, term: DerivationTerm): Boolean {
    val index = context.terms.indexOf(term)
    return term.varnas == listOf(Svara.U) && context.terms.getOrNull(index + 1)?.surface == "इति"
}

/**
 * 1.1.17 उञः: in Śākalya's view (शाकल्यस्य इतावनार्षे from 1.1.16) उञ् is pragṛhya before a non-Vedic इति, so
 * beside it ordinary sandhi stands. Kāśikā: उ इति, विति. The third form, ऊँ इति, is 1.1.18 (UmSutra).
 */
object UnahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.17", text = "उञः",
    hindiExplanation = "शाकल्य के मत में अनार्ष इति परे होने पर उञ् प्रगृह्य होता है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110017,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = nipatas(context).filter { isUnBeforeIti(context, it) }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.17 optionally designates उञ् before इति as pragṛhya (Śākalya).")
}

/**
 * 1.1.18 ऊँ: in Śākalya's view उञ् before a non-Vedic इति optionally takes the substitute ऊँ (long, nasal),
 * which is itself pragṛhya. Kāśikā: ऊँ इति, beside उ इति and विति of 1.1.17.
 */
object UmSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.18", text = "ऊँ",
    hindiExplanation = "शाकल्य के मत में अनार्ष इति परे होने पर उञ् को विकल्प से प्रगृह्य ऊँ आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110018,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = nipatas(context).filter { isUnBeforeIti(context, it) }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange {
        var state = context
        for (term in targets(context)) state = state.replaceTermVarna(term.id, 0, listOf(Svara.UU), sutra, nasalizedReplacement = true)
            .withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.PRAGRHYA)))
        return DerivationChange(state, "1.1.18 optionally substitutes the pragṛhya ऊँ for उञ् before इति (Śākalya).")
    }
}

/**
 * 1.1.19 ईदूतौ च सप्तम्यर्थे: a word ending in ई or ऊ that stands in the sense of the locative is pragṛhya. Such a
 * form arises where the locative ending is dropped (7.1.39 सुपां सुलुक्…, a Vedic rule). Kāśikā: सोमो गौरी अधि
 * श्रितः (गौरी for गौर्याम्), मामकी तनू इति. The locative sense is read from the pada's supplied rūpa: no regular
 * locative ends in ई or ऊ, so such a form can only be the one this sūtra names.
 */
object IdutauCaSaptamyartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.19", text = "ईदूतौ च सप्तम्यर्थे",
    hindiExplanation = "सप्तमी के अर्थ में वर्तमान ईकारान्त और ऊकारान्त शब्द प्रगृह्य होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110019,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = context.terms.filter { term ->
        term.formedPadaRupa?.vibhakti == dev.panini.core.Vibhakti.SAPTAMI &&
            term.varnas.lastOrNull() in setOf(Svara.II, Svara.UU) &&
            context.samjnas.none { it.targetId == term.id && it.samjna == Samjna.PRAGRHYA }
    }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.19 designates an ई/ऊ-final word in the locative sense as pragṛhya.")
}
