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
        if (root.varnas.firstOrNull() !is Svara) return null
        if (root.varnas.size == 1) return root.takeIf { sanAfterVowel(context, index) }
        // ऊर्णु before सन् or यङ्: ऊर्णुनूषति, ऊर्णोनूयते.
        if (root.sourceDhatuId == "02.0034" && root.varnas.size == 4) return root.takeIf {
            context.terms.getOrNull(index + 1).let { it != null && !it.itProcessingPending && (it.id == "it-agama" || it.upadesha == "सन्" || it.upadesha == "यङ्") } &&
                context.terms.any { it.upadesha == "सन्" || it.upadesha == "यङ्" } && context.terms.none { it.itProcessingPending } }
        // A stem of two syllables is taken only before चङ्, where its second syllable is there without the णि: औललण्डत्.
        // and before णि with सन्: ओलिलण्डयिषति.
        val stemOfTwo = root.varnas.drop(1).any { it is Svara }
        if (stemOfTwo && context.terms.none { it.upadesha == "चङ्" } &&
            !(context.terms.any { it.upadesha == "सन्" } && context.terms.getOrNull(index + 1)?.matchesAffix(SanadiAffix.NIC) == true) &&
            // ऋक्षि has two syllables of its own: ऋचिक्षयिषति.
            !(root.sourceDhatuId == "05.0038" && context.terms.any { it.upadesha == "सन्" })) return null
        val san = context.terms.drop(index + 1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return null
        // Before चङ् the णि that 6.4.51 has dropped still counts (1.1.59): आटिटत्, आर्चिचत्.
        if (san.upadesha == "चङ्") return root.takeIf { !san.itProcessingPending && "6.4.51" in context.appliedSutras && context.terms.none { term -> term.itProcessingPending } }
        // With यङ् the second syllable is the consonant and य: अटाट्यते, अशाश्यते, अरार्यते.
        if (san.upadesha == "यङ्") return root.takeIf { san.varnas.firstOrNull() == Vyanjana.YA && context.terms.none { it.itProcessingPending } && root.varnas.last() is Vyanjana }
        // The second syllable of a stem in णि is made with that णि: अर्चिचयिषति, अर्तिथयिषते.
        val niStem = san.matchesAffix(SanadiAffix.NIC) && context.terms.any { it.upadesha == "सन्" }
        if (!san.matchesAffix(SanadiAffix.SAN) && !niStem) return null
        // The second syllable is made with the इट्; the vowel of the next sound must be इ.
        val next = context.terms.drop(index + 1).flatMap { it.varnas }.firstOrNull()
        // अक्षूँ may stay without इट् (7.2.44), once that is settled: अचिक्षति.
        if (next != Svara.I && !(root.sourceDhatuId == "01.0742" && root.itStatus == dev.panini.shiksha.ItStatus.ANIT) || context.terms.any { it.itProcessingPending }) return null
        // Guṇa comes first (अर्, ओख्).
        if (SarvadhatukardhadhatukayohSutra.matches(context) || PugantalaghupadhasyaCaSutra.matches(context)) return null
        return root
    }

    /** उ and ई before सन् without इट्: the second syllable is the स of सन् itself, once 6.4.16 has lengthened the root (ऊषिषते, ईषिषते). */
    private fun sanAfterVowel(context: DerivationState, index: Int): Boolean {
        val root = context.terms[index]
        return context.terms.getOrNull(index + 1)?.let { it.matchesAffix(SanadiAffix.SAN) && it.varnas.firstOrNull() == Vyanjana.SA } == true &&
            context.terms.none { it.itProcessingPending } && root.varnas.single() in setOf(Svara.UU, Svara.II)
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        if (root.sourceDhatuId == "02.0034") return ofUrnu(context, root)
        if (root.varnas.size == 1) {
            val at = context.terms.indexOf(root) + 1
            val san = DerivationTerm(id = "abhyasa", surface = context.terms[at].surface, kind = TermKind.DHATU, upadesha = root.upadesha, createdBySutra = sutra)
            return DerivationChange(context.copy(terms = context.terms.take(at) + san + context.terms.drop(at), stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
                "6.1.2 doubles the second syllable, the ${san.surface} of सन्.")
        }
        val rest = root.varnas.drop(1)
        val yang = context.terms.any { it.upadesha == "यङ्" && it.varnas.isNotEmpty() }
        val ownVowel = rest.indexOfFirst { it is Svara }
        val consonants = if (ownVowel < 0) rest else rest.take(ownVowel)
        // 6.1.3 does not hold back a र् with य after it (vārttika): अरार्यते.
        val doubled = if (yang && rest == listOf(Vyanjana.RA)) rest else NaNdrahSamyogadayahSutra.doubled(consonants,
            root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha })
        // The न्/द्/र् that 6.1.3 leaves undoubled stays with the root's vowel: उन्·दि·दिषति, अर्·चि·चिषति.
        val head = root.varnas.take(1 + consonants.size - doubled.size)
        // The अ that 6.4.48 dropped before णि counts in the doubling (1.1.59): आर्तथत of अर्थ.
        val aglopi = dev.panini.ashtadhyayi.adhyaya1.pada1.DvirvacaneAciSutra.counts(context, "6.4.48")
        val abhyasa = DerivationTerm(id = "abhyasa", surface = (if (ownVowel >= 0) doubled + rest.drop(ownVowel) else doubled + if (aglopi || yang) Svara.A else Svara.I).toDevanagari(), kind = TermKind.DHATU,
            upadesha = root.upadesha, createdBySutra = sutra)
        // The ञ् of अञ्ज् is the upadeśa's न्; 8.3.24 and 8.4.58 make it ञ् again before ज्.
        val headTerm = DerivationTerm(id = "ajadi", surface = head.map { if (it == Vyanjana.NYA || it == Vyanjana.NGA) Vyanjana.NA else it }.toDevanagari(), kind = TermKind.AUGMENT, createdBySutra = sutra, upadesha = root.upadesha)
        val trimmed = context.deleteTermVarnas(root.id, 0, head.size, sutra)
        val index = trimmed.terms.indexOfFirst { it.id == root.id }
        val note = if (doubled.size < consonants.size) " (6.1.3 leaves out ${consonants.take(consonants.size - doubled.size).toDevanagari()})" else ""
        return DerivationChange(
            trimmed.copy(terms = trimmed.terms.take(index) + headTerm + abhyasa + trimmed.terms.drop(index),
                stage = maxOf(trimmed.stage, DerivationStage.ANGAKARYA)),
            "6.1.2 doubles the second syllable ${(consonants + Svara.I).toDevanagari()} of the vowel-initial root$note.")
    }

    /** ऊर् (और् with the आट्) + नु + नु: the र् is not doubled (6.1.3), and the ण् it had made of न् is न् again: और्णूनवत् too. */
    private fun ofUrnu(context: DerivationState, root: DerivationTerm): DerivationChange {
        val trimmed = context.replaceTermVarnaRange(root.id, 0, root.varnas.size, listOf(Vyanjana.NA) + root.varnas.drop(3), emptyMap(), sutra)
        val index = trimmed.terms.indexOfFirst { it.id == root.id }
        val head = DerivationTerm(id = "ajadi", surface = root.varnas.take(2).toDevanagari(), kind = TermKind.AUGMENT, createdBySutra = sutra, upadesha = root.upadesha)
        val abhyasa = DerivationTerm(id = "abhyasa", surface = "नु", kind = TermKind.DHATU, upadesha = root.upadesha, createdBySutra = sutra)
        return DerivationChange(trimmed.copy(terms = trimmed.terms.take(index) + head + abhyasa + trimmed.terms.drop(index),
            stage = maxOf(trimmed.stage, DerivationStage.ANGAKARYA)), "6.1.2 doubles the second syllable of ऊर्णु, leaving out its र् (6.1.3).")
    }
}
