package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada3.PugantalaghupadhasyaCaSutra
import dev.panini.ashtadhyayi.adhyaya7.pada3.SarvadhatukardhadhatukayohSutra
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.2 अजादेर्द्वितीयस्य: for a root that begins with a vowel, the second syllable is doubled before सन्, not the
 * first: अटिटिषति, अशिशिषति, अरिरिषति (Kāśikā), ओचिखिषति. The second syllable is the root's consonants with the इ of the
 * सन्'s इट्, after guṇa (अर् from ऋ: the इट् is the kāryī, not the nimitta of doubling, so 1.1.59 does not hold it back,
 * Kāśikā). The abhyāsa stands between the root's vowel and its consonants; 7.4.60 and 7.4.62 then shape it.
 */
object AjaderDvitiyasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.2",
    text = "अजादेर्द्वितीयस्य",
    hindiExplanation = "अजादि धातु के दूसरे एकाच् का द्वित्व होता है, जैसे अटिटिषति, अरिरिषति।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610002,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (context.terms.any { it.id == "abhyasa" || it.id == "ajadi" }) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        val root = context.terms.getOrNull(index) ?: return null
        if (root.varnas.firstOrNull() !is Svara || root.varnas.drop(1).isEmpty()) return null
        // A stem of two syllables is taken only before चङ्, where its second syllable is there without the णि: औललण्डत्.
        if (root.varnas.drop(1).any { it is Svara } && context.terms.none { it.upadesha == "चङ्" }) return null
        val san = context.terms.drop(index + 1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return null
        // Before चङ् the णि that 6.4.51 has dropped still counts (1.1.59): आटिटत्, आर्चिचत्.
        if (san.upadesha == "चङ्") return root.takeIf { !san.itProcessingPending && "6.4.51" in context.appliedSutras && context.terms.none { term -> term.itProcessingPending } }
        if (!san.matchesAffix(SanadiAffix.SAN)) return null
        // The second syllable is made with the इट्; the vowel of the next sound must be इ.
        val next = context.terms.drop(index + 1).flatMap { it.varnas }.firstOrNull()
        if (next != Svara.I || context.terms.any { it.itProcessingPending }) return null
        // Guṇa comes first (अर्, ओख्).
        if (SarvadhatukardhadhatukayohSutra.matches(context) || PugantalaghupadhasyaCaSutra.matches(context)) return null
        return root
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val rest = root.varnas.drop(1)
        val ownVowel = rest.indexOfFirst { it is Svara }
        val consonants = if (ownVowel < 0) rest else rest.take(ownVowel)
        val doubled = NaNdrahSamyogadayahSutra.doubled(consonants,
            root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha })
        // The न्/द्/र् that 6.1.3 leaves undoubled stays with the root's vowel: उन्·दि·दिषति, अर्·चि·चिषति.
        val head = root.varnas.take(1 + consonants.size - doubled.size)
        // The अ that 6.4.48 dropped before णि counts in the doubling (1.1.59): आर्तथत of अर्थ.
        val aglopi = "6.4.48" in context.appliedSutras
        val abhyasa = DerivationTerm(id = "abhyasa", surface = (if (ownVowel >= 0) doubled + rest.drop(ownVowel) else doubled + if (aglopi) Svara.A else Svara.I).toDevanagari(), kind = TermKind.DHATU,
            upadesha = root.upadesha, createdBySutra = sutra)
        // The ञ् of अञ्ज् is the upadeśa's न्; 8.3.24 and 8.4.58 make it ञ् again before ज्.
        val headTerm = DerivationTerm(id = "ajadi", surface = head.map { if (it == Vyanjana.NYA || it == Vyanjana.NGA) Vyanjana.NA else it }.toDevanagari(), kind = TermKind.AUGMENT, createdBySutra = sutra)
        val trimmed = context.deleteTermVarnas(root.id, 0, head.size, sutra)
        val index = trimmed.terms.indexOfFirst { it.id == root.id }
        val note = if (doubled.size < consonants.size) " (6.1.3 leaves out ${consonants.take(consonants.size - doubled.size).toDevanagari()})" else ""
        return DerivationChange(
            trimmed.copy(terms = trimmed.terms.take(index) + headTerm + abhyasa + trimmed.terms.drop(index),
                stage = maxOf(trimmed.stage, DerivationStage.ANGAKARYA)),
            "6.1.2 doubles the second syllable ${(consonants + Svara.I).toDevanagari()} of the vowel-initial root$note.")
    }
}
