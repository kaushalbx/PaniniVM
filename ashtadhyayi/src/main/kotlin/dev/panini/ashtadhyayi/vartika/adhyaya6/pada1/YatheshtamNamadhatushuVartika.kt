package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada1.NaNdrahSamyogadayahSutra
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/**
 * Vārttika on 6.1.3: in the सन् of a verb made from a noun any syllable may be said twice: पुपुत्रीयिषति, पुतित्रीयिषति, पुत्रीयियिषति, पुत्रीयिषिषति; अशिश्वीयिषति, अश्वीयियिषति.
 * A stem that begins with a vowel does not double that one (6.1.2), nor the न्, द् or र् that begins the next conjunct (6.1.3): इन्दिद्रीयिषति.
 */
object YatheshtamNamadhatushuVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.1.3:yatheshtam-namadhatushu", text = "यथेष्टं नामधातुष्विति वक्तव्यम्",
    hindiExplanation = "नामधातु के सन् में किसी भी एकाच् भाग का द्वित्व इच्छानुसार होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610003,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("6.1.2", "6.1.9"),
), DerivationSutra {
    override val source = SutraSource.Vartika("6.1.3", text, "https://ashtadhyayi.com/sutraani/6/1/3")

    private fun root(state: DerivationState): DerivationTerm? {
        if (!state.says(DerivationalEnvironment.NAMADHATU) || state.terms.any { it.id == "abhyasa" || it.itProcessingPending }) return null
        val at = state.terms.indexOfFirst { it.kind == TermKind.DHATU }
        return state.terms.getOrNull(at)?.takeIf { state.terms.getOrNull(at + 1)?.id == "it-agama" && state.terms.getOrNull(at + 2)?.upadesha == "सन्" && it.varnas.last() is Vyanjana }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(root(state))
        // The last syllable has the vowel of the इट्.
        val sounds = root.varnas + Svara.I
        val vowels = sounds.indices.filter { sounds[it] is Svara }
        val own = vowels.mapIndexedNotNull { n, vowel ->
            val from = if (n == 0) 0 else vowels[n - 1] + 1
            if (n == 0 && vowel == 0) return@mapIndexedNotNull null
            val onset = sounds.subList(from, vowel).let { if (n == 1 && vowels[0] == 0) (if (NaNdrahSamyogadayahSutra.doubled(it).size < it.size) it.drop(1) else it) else it }
            doubled(state, root, vowel - onset.size, onset + sounds[vowel])
        }
        return own + ofSan(state)
    }

    private fun doubled(state: DerivationState, root: DerivationTerm, from: Int, syllable: List<Varna>): DerivationChange {
        val abhyasa = DerivationTerm("abhyasa", syllable.toDevanagari(), TermKind.DHATU, upadesha = root.upadesha, createdBySutra = sutra)
        val head = if (from == 0) emptyList() else listOf(DerivationTerm("ajadi", root.varnas.take(from).toDevanagari(), TermKind.AUGMENT, upadesha = root.upadesha, createdBySutra = sutra))
        val trimmed = if (from == 0) state else state.deleteTermVarnas(root.id, 0, from, sutra)
        val at = trimmed.terms.indexOfFirst { it.id == root.id }
        return DerivationChange(trimmed.copy(terms = trimmed.terms.take(at) + head + abhyasa + trimmed.terms.drop(at), stage = maxOf(trimmed.stage, DerivationStage.ANGAKARYA)),
            "$text: ${syllable.toDevanagari()} is said twice.")
    }

    /** The syllable of the सन् itself: पुत्रीयिषिषति. */
    private fun ofSan(state: DerivationState): DerivationChange {
        val at = state.terms.indexOfFirst { it.upadesha == "सन्" }
        val abhyasa = DerivationTerm("abhyasa", state.terms[at].surface, TermKind.PRATYAYA, upadesha = "सन्", createdBySutra = sutra)
        return DerivationChange(state.copy(terms = state.terms.take(at) + abhyasa + state.terms.drop(at), stage = maxOf(state.stage, DerivationStage.ANGAKARYA)), "$text: the स of सन् is said twice.")
    }
}
