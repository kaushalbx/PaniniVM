package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.NamadhatuSutra
import dev.panini.dhatupatha.DhatuPatha

/** The roots that णिच् and णिङ् make of a noun (3.1.20, 3.1.21, 3.1.25), for the verbs and the kṛt words made from them. */
object NamadhatuStems {
    private val engine by lazy { DerivationEngine(Ashtadhyayi.executableSutras) }
    private val rules by lazy { listOf("3.1.20", "3.1.21", "3.1.25").map { Ashtadhyayi.requireExecutable(it) as DerivationSutra } }

    private fun asked(noun: String, environments: Set<DerivationalEnvironment> = emptySet()) = DerivationState(listOf(DerivationTerm("stem", noun, TermKind.PRATIPADIKA)),
        context = DerivationalContext(requestedMeaning = DerivationalMeaning.NAMA_KARANA, environments = environments))

    /** Whether one of those sūtras, or the vārttika on अर्थ, वेद and सत्य, names [noun]. */
    fun takesNic(noun: String): Boolean = noun in setOf("अर्थ", "वेद", "सत्य") || rules.any { it.matches(asked(noun)) }

    /** The sūtra of 3.1.12–3.1.19 that names [noun] for [affix]: शब्दायते by 3.1.17, नमस्यति by 3.1.19. Any other noun has क्यङ् by 3.1.11 and क्यच् by 3.1.8. */
    fun naming(noun: String, affix: String): NamadhatuSutra? = if (affix != "क्यङ्" && affix != "क्यच्") null else
        Ashtadhyayi.registry.sutras.filterIsInstance<NamadhatuSutra>().firstOrNull { it.affix == affix && it.takes(noun, asked(noun)) }

    /** Whether [noun] with [sanadi] is a noun made a root, and not a root of the Dhātupāṭha spelled the same. */
    internal fun isNoun(noun: String, sanadi: List<String>): Boolean = when (sanadi.singleOrNull()) {
        "क्यच्", "काम्यच्", "क्यङ्", "क्यष्" -> true
        "णिच्", "णिङ्" -> noun.first().isLetter() && takesNic(noun) && DhatuPatha.all.none { it.upadesha == noun }
        else -> false
    }

    /** मुण्ड + णिच् → मुण्ड् + इ: the noun without its ṭi (6.4.155), and the णिच् apart from it, for 6.4.51 and its like to see. */
    internal fun withNic(noun: String, environments: Set<DerivationalEnvironment>): DerivationResult =
        engine.derive(asked(noun, environments), DerivationConfig(validateFinalItProcessing = false))

    /** The root and the णि after it, as the terms of the verb or the kṛt word. The ङ् of णिङ् has done its work, the ātmanepada. The vowel before the lost अ is not raised (1.1.57): कलयति. */
    internal fun terms(stem: DerivationState): List<DerivationTerm> {
        val base = stem.terms.dropLast(1).joinToString("") { it.surface }
        return listOf(DerivationTerm("dhatu_1", base, TermKind.DHATU, upadesha = base, itStatus = dev.panini.shiksha.ItStatus.SET, gana = dev.panini.core.DhatuGana.BHVADI, blocksNicGuna = true),
            stem.terms.last().copy(id = "nic", upadesha = "णिच्"))
    }
}
