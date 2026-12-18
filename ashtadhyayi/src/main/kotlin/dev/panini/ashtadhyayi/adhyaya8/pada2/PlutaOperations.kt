package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*

internal fun DerivationState.has(term: DerivationTerm, samjna: Samjna) = samjnas.any { it.targetId == term.id && it.samjna == samjna }

/** Whether [term] carries a pluta, on its ṭi (the term itself) or on one vowel (`id@-k`, k counted from the word end, 8.2.86, 8.2.91, 8.2.92). */
internal fun DerivationState.hasAnyPluta(term: DerivationTerm) = samjnas.any {
    it.samjna == Samjna.Phono.PLUTA && (it.targetId == term.id || it.targetId.startsWith(term.id + "@"))
}

/* Counted from the end, since sandhi at the start of the word (पूर्वरूप, एकादेश) would shift an index from the start. */
internal fun vowelPluta(term: DerivationTerm, index: Int) = SamjnaAssignment("${term.id}@-${term.varnas.size - index}", Samjna.Phono.PLUTA)

/** The word as given, before tripādī changes such as jaśtva (श्रौषट् → श्रौषड्) alter its sounds. */
internal fun DerivationTerm.word() = upadesha.toVarnas()

/**
 * The vowel sandhis a pluta word would otherwise undergo first. 6.1.125 प्लुतप्रगृह्या अचि नित्यम् names the pluta, so
 * by its own statement the tripādī pluta counts as made before them (अङ्ग कूज३ इदानीम्, not कूजेदानीम्).
 */
internal val vowelSandhiBeforePluta = setOf("6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.101", "6.1.109")

internal fun DerivationState.env(e: DerivationalEnvironment) = e in context.environments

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
internal fun sentenceFinalPluta(state: DerivationState, situations: Set<DerivationalEnvironment>): DerivationTerm? {
    if (situations.none { it in state.context.environments }) return null
    val last = state.terms.lastOrNull { it.surface.isNotEmpty() } ?: return null
    return last.takeIf { term -> term.varnas.any { it is Svara } && unmarked(state, term) }
}

internal fun unmarked(state: DerivationState, term: DerivationTerm) = term.varnas.any { it is Svara } &&
    !state.hasAnyPluta(term) && state.substitutions.none { it.targetId == term.id && it.sutra == "8.2.107" }

internal fun markPluta(state: DerivationState, term: DerivationTerm, why: String, sutra: String) =
    DerivationChange(state.withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.Phono.PLUTA))), "$sutra: the ṭi of ${term.surface} is pluta $why.")

internal fun isTinanta(term: DerivationTerm) = term.formedPadaRupa?.lakara != null || term.sourceTingAffix != null

internal val haiHe = setOf("है".toVarnas(), "हे".toVarnas())

private val nu = "नु".toVarnas()

internal fun nuAlternatives(state: DerivationState) = state.terms.filter { it.varnas.size > nu.size && it.varnas.takeLast(nu.size) == nu || it.word() == nu }

/** The है or हे of a call from afar that has not yet been made pluta. */
internal fun haiHeTerm(state: DerivationState): DerivationTerm? =
    if (!state.env(DerivationalEnvironment.DURAD_DHUTA)) null
    else state.terms.firstOrNull { it.word() in haiHe && !state.hasAnyPluta(it) }

/** A finite verb that the sentence continues past (ākāṅkṣa). */
internal fun expectantTin(state: DerivationState, after: (Int) -> Boolean = { true }): DerivationTerm? {
    val words = state.terms.filter { it.surface.isNotEmpty() }
    return words.indices.firstOrNull { i -> i < words.lastIndex && isTinanta(words[i]) && after(i) && unmarked(state, words[i]) }?.let(words::get)
}
