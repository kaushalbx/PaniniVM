package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.isAshirling
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** The सिच् or the āśīrliṅ सुट् (3.4.107), the two स् that 8.2.26 can drop. */
private fun DerivationState.jhalSIndex(): Int = liveSicIndex().takeIf { it >= 0 } ?: terms.indexOfFirst { it.id == "lin-sut" && it.varnas.isNotEmpty() }

private fun DerivationState.liveSicIndex(): Int =
    terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }

/** The झल् pratyāhāra: every consonant but the semivowels and nasals (ह is झल्). */
private val jhal: Set<Varna> = Vyanjana.entries.filter {
    it !in setOf(Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA,
        Vyanjana.NGA, Vyanjana.NYA, Vyanjana.NNA, Vyanjana.NA, Vyanjana.MA)
}.toSet()

/**
 * 8.2.26 झलो झलि: सिच् drops between a झल् and a झल्: अच्छैत्+स्+ताम् → अच्छैत्ताम्, अभैत्त. After a vowel or र्
 * it stays: अनैष्टाम्, अकार्ष्टाम्.
 */
object JhaloJhaliSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.26", text = "झलो झलि",
    hindiExplanation = "झल् से परे सकार का झल् परे होने पर लोप होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false,
    kramaValue = 820026, role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val index = context.jhalSIndex()
        if (index <= 0 || index == context.terms.lastIndex) return false
        if (context.angaWorkPending()) return false
        if (context.terms[index].varnas != listOf(Vyanjana.SA) && context.terms[index].varnas != listOf(Vyanjana.SSA)) return false
        val before = context.terms.subList(0, index).lastOrNull { it.varnas.isNotEmpty() }?.varnas?.lastOrNull()
        val after = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull()
        return before in jhal && after in jhal
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sic = context.terms[context.jhalSIndex()]
        return DerivationChange(context.removeTerm(sic.id, sutra),
            "8.2.26 drops ${sic.upadesha} between two झल् sounds.")
    }
}

/**
 * 8.2.28 इट ईटि: सिच् drops between इट् and ईट्: अपठ्+इ+स्+ईत् → अपठ्+इ+ईत्. The vārttika सिज्लोप एकादेशे सिद्धो
 * वाच्यः lets 6.1.101 then see the two इ vowels together: अपठीत्.
 */
object ItaItiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.28", text = "इट ईटि",
    hindiExplanation = "इट् से परे सकार का ईट् परे होने पर लोप होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false,
    kramaValue = 820028, role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val index = context.liveSicIndex()
        if (index <= 0 || index == context.terms.lastIndex) return false
        if (context.angaWorkPending()) return false
        val before = context.terms[index - 1]
        val after = context.terms[index + 1]
        return before.id == "it-agama" && after.varnas.firstOrNull() == dev.panini.shiksha.Svara.II &&
            "7.3.96" in context.appliedSutras
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sic = context.terms[context.liveSicIndex()]
        return DerivationChange(context.removeTerm(sic.id, sutra),
            "8.2.28 drops सिच् between इट् and ईट्.")
    }
}

/**
 * 8.2.1 पूर्वत्रासिद्धम्: the सिच् lopas are tripādī, so the aṅga operations of 7.2–7.3 still see सिच् and take
 * effect first: vṛddhi (7.2.1–7), guṇa (7.3.84, 7.3.86) and ईट् (7.3.96).
 */
private fun DerivationState.angaWorkPending(): Boolean = listOf(
    dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra,
    dev.panini.ashtadhyayi.adhyaya7.pada2.SiciVrddhihParasmaipadesuSutra,
    dev.panini.ashtadhyayi.adhyaya7.pada2.AtoLrantasyaSutra,
    dev.panini.ashtadhyayi.adhyaya7.pada2.VadavrajaHalantasyacahSutra,
    dev.panini.ashtadhyayi.adhyaya7.pada2.AtoHaladerLaghohSutra,
    dev.panini.ashtadhyayi.adhyaya7.pada3.SarvadhatukardhadhatukayohSutra,
    dev.panini.ashtadhyayi.adhyaya7.pada3.PugantalaghupadhasyaCaSutra,
    dev.panini.ashtadhyayi.adhyaya7.pada3.AstiSicoPrkteSutra,
    dev.panini.ashtadhyayi.adhyaya1.pada2.LingSicavAtmanepadesuSutra,
    dev.panini.ashtadhyayi.adhyaya1.pada2.UshcaSutra,
    dev.panini.ashtadhyayi.adhyaya7.pada2.YamaramanamatamSakCaSutra,
).any { it.matches(this) }

/** 8.2.27 ह्रस्वादङ्गात्: सिच् drops before a झल् after an aṅga ending in a short vowel: अकृत, अकृथाः, but अकृषाताम्. */
object HrasvadAngatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.27", text = "ह्रस्वादङ्गात्",
    hindiExplanation = "ह्रस्वान्त अङ्ग से परे सकार का झल् परे होने पर लोप होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false,
    kramaValue = 820027, role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val hrasva: Set<Varna> = setOf(dev.panini.shiksha.Svara.A, dev.panini.shiksha.Svara.I,
        dev.panini.shiksha.Svara.U, dev.panini.shiksha.Svara.R, dev.panini.shiksha.Svara.L)

    override fun matches(context: DerivationState): Boolean {
        val index = context.liveSicIndex()
        if (index <= 0 || index == context.terms.lastIndex) return false
        if (context.angaWorkPending()) return false
        // Only the aṅga itself: an इट् joined to it by sandhi (अपविष्ट) is not its short final.
        if (context.appliedSutras.any { it in setOf("7.2.35", "7.2.42", "7.2.73") }) return false
        val anga = context.terms[index - 1]
        if (anga.kind != dev.panini.derivation.TermKind.DHATU) return false
        val after = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull()
        return anga.varnas.lastOrNull() in hrasva && after in jhal
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sic = context.terms[context.liveSicIndex()]
        return DerivationChange(context.removeTerm(sic.id, sutra),
            "8.2.27 drops सिच् before a झल् after an aṅga ending in a short vowel.")
    }
}

/**
 * 8.2.29 स्कोः संयोगाद्योरन्ते च: स् or क् at the start of a word-final cluster is dropped. It precedes 8.2.23
 * संयोगान्तस्य लोपः as its apavāda: भूयास्+त् → भूयात्, भूयास्+स् → भूयाः.
 */
object SkohSamyogadyorAnteCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.29", text = "स्कोः संयोगाद्योरन्ते च",
    hindiExplanation = "पदान्त संयोग के आदि सकार और ककार का लोप होता है।",
    type = SutraType.APAVADA, chapter = 8, pada = 2, optional = false,
    kramaValue = 820029, role = SutraRole.Apavada, action = SutraAction.LOPA, scope = SutraScope.PRATYAYA,
    blocks = setOf("8.2.23"),
    stage = dev.panini.sutra.SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState): Pair<String, Int>? {
        if (context.angaWorkPending()) return null
        jhaliSite(context)?.let { return it }
        if (!context.effectiveContext.isAshirling) return null
        // Flatten the word's final cluster, remembering each varṇa's term.
        val flat = context.terms.flatMap { t -> t.varnas.indices.map { t.id to it } }
        val sounds = context.terms.flatMap { it.varnas }
        var start = sounds.size
        while (start > 0 && sounds[start - 1] is Vyanjana) start--
        if (sounds.size - start < 2) return null
        return flat[start].takeIf { sounds[start] == Vyanjana.SA || sounds[start] == Vyanjana.KA }
    }

    /**
     * झलि: the स्/क् that begins a root-final cluster before a झल्-initial affix (Kāśikā: लग्नः, मग्नः, तष्टः).
     * Kept to a root's own final cluster.
     */
    private fun jhaliSite(context: DerivationState): Pair<String, Int>? {
        val index = context.terms.indexOfFirst { it.kind == dev.panini.derivation.TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return null
        val next = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull() ?: return null
        if (next !in jhal) return null
        var start = root.varnas.size
        while (start > 0 && root.varnas[start - 1] is Vyanjana) start--
        if (root.varnas.size - start < 2) return null
        return (root.id to start).takeIf { root.varnas[start] == Vyanjana.SA || root.varnas[start] == Vyanjana.KA }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarnaRange(id, index, 1, emptyList(), emptyMap(), sutra),
            "8.2.29 drops the स्/क् that begins the cluster.")
    }
}
