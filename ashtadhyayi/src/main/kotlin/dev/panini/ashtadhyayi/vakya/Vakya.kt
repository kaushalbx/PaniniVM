package dev.panini.ashtadhyayi.vakya

import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.adhyaya6.pada4.yasutAfter
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.hasCurrentAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna

/**
 * Where the operation lands inside the sthānī. The sūtras do not say this themselves; the paribhāṣās do:
 * 1.1.52 अलोऽन्त्यस्य (the last sound), 1.1.65 अलोऽन्त्यात् पूर्व उपधा (the sound before it).
 */
enum class Sthana { ANTYA, UPADHA }

/**
 * Which term the aṅga ends in. 1.4.13 यस्मात्प्रत्ययविधिस्तदादि प्रत्ययेऽङ्गम्: the aṅga is everything from the base
 * the affix was taught after, up to that affix, so its last sound may belong to a णिच् or a vikaraṇa (चोरयति,
 * सुनोति), not only to the root. [DHATU] reads the root; [PURVA] reads whatever term stands before an affix.
 */
enum class AngaScope { DHATU, PURVA }

/**
 * The aṅga named in the genitive (1.1.49 षष्ठी स्थानेयोगा), under 6.4.1 अङ्गस्य. A null set leaves that part
 * open; roots are named by their Dhātupāṭha upadeśa.
 */
data class Sthani(
    val sthana: Sthana,
    val dhatuUpadeshas: Set<String>? = null,
    val antya: Set<Varna>? = null,
    val upadha: Set<Varna>? = null,
    /** अनिदिताम् (6.4.24): the root was not taught with an इत् इ (इदितो नुम् धातोः 7.1.58 gives those their nasal). */
    val anidit: Boolean = false,
    val anga: AngaScope = AngaScope.DHATU,
    /** Affixes that are a sthānī beside the root (श्नु in 6.4.77 श्नुधातुभ्रुवाम्). */
    val alsoAffixes: Set<String> = emptySet(),
    /** अनेकाचः (6.4.82): the aṅga, abhyāsa included, has more than one vowel. */
    val anekac: Boolean = false,
    /** असंयोगपूर्वस्य (6.4.82): no consonant cluster stands before the final sound. */
    val asamyogapurva: Boolean = false,
)

/**
 * The locative nimitta, which conditions what precedes it (1.1.66 तस्मिन्निति निर्दिष्टे पूर्वस्य). For an affix-
 * initial condition such as झलि the affix is read with its इट् (यस्मिन्विधिस्तदादावल्ग्रहणे, vārttika on 1.1.72).
 */
data class ParaNimitta(
    val adi: Pratyahara? = null,
    val kngit: Boolean = false,
    /** Affixes named in the sūtra, any of which suffices (सञ्झलोः: सन्). */
    val orAffixes: Set<String> = emptySet(),
    /** Affixes the sūtra excludes (अनङि). */
    val notAffixes: Set<String> = emptySet(),
    /** 1.1.5 क्ङिति च: the operation is barred before a kit or ṅit affix (guṇa, vṛddhi). */
    val notKngit: Boolean = false,
    /** ञ्णिति (7.2.115): an affix with the it ञ् or ण्, or one 6.4.62 treats as चिण्. */
    val nnit: Boolean = false,
    /** क्वि also suffices (6.4.15 क्विझलोः, read on into 6.4.19–21): the zero affix क्विप् right after the aṅga. */
    val kvi: Boolean = false,
    /** A nasal-initial kit or ṅit affix also suffices (अनुनासिके, 6.4.19 and 6.4.20). */
    val anunasika: Boolean = false,
)

enum class Karya { LOPA, DIRGHA, GUNA, VRDDHI, ADESHA }

/**
 * A vidhi sūtra read as its full sentence: its own words with what anuvṛtti and the adhikāra supply, as the
 * Kāśikā states it. [anuvrtti] records that reading.
 */
data class Vakya(
    val sthani: Sthani,
    /** Null when the sūtra names no following condition: its nimittas lie inside the aṅga. */
    val para: ParaNimitta?,
    val karya: Karya,
    val anuvrtti: String,
    val adhikara: String = "6.4.1",
) {
    /**
     * How far the nimittas reach: 0 inside the aṅga, 1 into the following affix. अल्पापेक्षमन्तरङ्गम्: of two rules at
     * one site, the one whose nimittas lie nearer is antaraṅga.
     */
    val reach: Int get() = if (para == null) 0 else 1
}

/** A sūtra that states its sentence. Its [vakya] must admit every state its matches() accepts. */
interface VakyaSutra {
    val vakya: Vakya
}

/**
 * Reads a [Vakya] against a derivation state. The paribhāṣās that place and shape an operation (1.1.50, 1.1.52,
 * 1.1.65, 1.1.66) are applied here once, for every sūtra that states its sentence.
 */
object VakyaReader {
    private fun DerivationState.verbalRoot(): DerivationTerm? =
        terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
            // A stem stated to be a root with a kṛt affix that leaves nothing (ग्रामणी, स्वभू) is that root.
            ?: terms.lastOrNull { it.kind == TermKind.PRATIPADIKA && (it.upadesha == "भ्रू" /* 6.4.77 names it with the roots */ || it.sourceDhatuId != null &&
                it.sourceSuffixUpadeshas.any { s -> s in dev.panini.ashtadhyayi.adhyaya6.pada4.zeroKrtAffixes }) }

    private fun DerivationTerm.dhatuUpadesha(): String =
        sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: upadesha

    fun sthaniTerm(vakya: Vakya, state: DerivationState): DerivationTerm? {
        if (vakya.sthani.anga == AngaScope.PURVA) return angaBeforeAffix(vakya.sthani, state)
        val sthani = vakya.sthani
        val root = sthani.alsoAffixes.firstNotNullOfOrNull { upadesha ->
            state.terms.firstOrNull { it.kind == TermKind.PRATYAYA && it.varnas.isNotEmpty() && it.matchesUpadesha(upadesha) }
        } ?: state.verbalRoot() ?: return null
        if (root.kind == TermKind.PRATYAYA) return root.takeIf { soundsFit(sthani, it.varnas) }
        if (sthani.dhatuUpadeshas != null &&
            root.dhatuUpadesha() !in sthani.dhatuUpadeshas && root.upadesha !in sthani.dhatuUpadeshas) return null
        if (sthani.antya != null && root.varnas.lastOrNull() !in sthani.antya) return null
        if (sthani.upadha != null && root.varnas.getOrNull(root.varnas.lastIndex - 1) !in sthani.upadha) return null
        if (sthani.anidit && root.dhatuUpadesha().endsWith("िँ")) return null
        if (sthani.anekac || sthani.asamyogapurva) {
            val anga = state.terms.take(state.terms.indexOf(root) + 1).filter { it.kind == TermKind.DHATU || it === root }.flatMap { it.varnas }
            if (sthani.anekac && anga.count { it is Svara } < 2) return null
            if (sthani.asamyogapurva && anga.size >= 3 && anga[anga.lastIndex - 1] !is Svara && anga[anga.lastIndex - 2] !is Svara) return null
        }
        return root
    }

    private fun soundsFit(sthani: Sthani, varnas: List<Varna>): Boolean =
        (sthani.antya == null || varnas.lastOrNull() in sthani.antya) &&
            (sthani.upadha == null || varnas.getOrNull(varnas.lastIndex - 1) in sthani.upadha)

    /** 1.4.13: the first root, णिच् or vikaraṇa whose last sound fits and after which an affix stands.
     * Its para is read only as "an affix follows": a further condition (क्ङिति च) serves the relations between
     * sentences, and leaving it unread here keeps the sentence from ever being narrower than its sūtra. */
    private fun angaBeforeAffix(sthani: Sthani, state: DerivationState): DerivationTerm? {
        val terms = state.terms
        return terms.withIndex().firstOrNull { (index, term) ->
            (term.kind == TermKind.DHATU && term.id != "abhyasa" || term.kind == TermKind.PRATYAYA) &&
                term.varnas.isNotEmpty() &&
                (sthani.antya == null || term.varnas.last() in sthani.antya) &&
                (sthani.upadha == null || term.varnas.getOrNull(term.varnas.lastIndex - 1) in sthani.upadha) &&
                terms.drop(index + 1).any { it.kind == TermKind.PRATYAYA }
        }?.value
    }

    private val nasals = setOf<Varna>(dev.panini.shiksha.Vyanjana.NA, dev.panini.shiksha.Vyanjana.NNA, dev.panini.shiksha.Vyanjana.NYA,
        dev.panini.shiksha.Vyanjana.NGA, dev.panini.shiksha.Vyanjana.MA)

    /** Whether the sentence holds: the sthānī is present and the nimitta follows it. */
    fun admits(vakya: Vakya, state: DerivationState): Boolean {
        if (vakya.sthani.anga == AngaScope.PURVA) return sthaniTerm(vakya, state) != null
        val root = sthaniTerm(vakya, state) ?: return false
        val para = vakya.para ?: return true
        // ञ्णिति is read on any term after the sthānī, so a चिण्वत् सीयुट् or a ṇit vikaraṇa counts (kept wide, as for PURVA).
        if (para.nnit && state.terms.drop(state.terms.indexOf(root) + 1).none { term ->
                term.hasEffectiveMarker(dev.panini.core.ItMarker.NYIT) || term.hasEffectiveMarker(dev.panini.core.ItMarker.NIT) ||
                    term.upadesha == "चिण्" || dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.CINVAT in term.establishedBySutras
            }) return false
        if (para.nnit && para.adi == null && para.orAffixes.isEmpty()) return true
        if (para.kvi && state.terms.getOrNull(state.terms.indexOf(root) + 1)?.hasCurrentAffix(dev.panini.core.KrtAffix.KVIP) == true) return true
        // The kit यासुट् of āśīrliṅ is the start of the ending: बध्यात्.
        if (para.kngit && state.effectiveContext.isAshirling && state.yasutAfter(root) != null) return true
        // The इट् and सीयुट् of āśīrliṅ stand before the ending as its start: मोदिषीष्ट.
        if (!para.kngit && state.effectiveContext.isAshirling && state.terms.any { it.id == "siyut" && it.varnas.isNotEmpty() }) return true
        val following = state.followingAffix(root) ?: return false
        if (following.affix.upadesha in para.notAffixes) return false
        if (para.anunasika && following.firstVarna in nasals && state.isKngit(following.affix)) return true
        val named = para.orAffixes.isNotEmpty() && para.orAffixes.any(following.affix::matchesUpadesha)
        if (para.adi != null && !Ashtadhyayi.pratyaharaEngine.contains(para.adi, following.firstVarna)) return false
        if (para.notKngit && !named && state.isKngit(following.affix)) return false
        return named || !para.kngit || state.isKngit(following.affix)
    }

    /** 1.1.52 and 1.1.65: the index of the sound the operation replaces. */
    fun sthanaIndex(vakya: Vakya, term: DerivationTerm): Int = when (vakya.sthani.sthana) {
        Sthana.ANTYA -> term.varnas.lastIndex
        Sthana.UPADHA -> term.varnas.lastIndex - 1
    }

    /** 1.1.50 स्थानेऽन्तरतमः: the long vowel nearest the short one. */
    val dirgha: Map<Varna, Varna> = mapOf(
        Svara.A to Svara.AA, Svara.I to Svara.II, Svara.U to Svara.UU, Svara.R to Svara.RR,
    )

    /** The sounds that stand at the sthāna after the operation. */
    fun result(vakya: Vakya, term: DerivationTerm): List<Varna> {
        val sound = term.varnas[sthanaIndex(vakya, term)]
        return when (vakya.karya) {
            Karya.LOPA -> emptyList()
            Karya.DIRGHA -> listOf(dirgha.getValue(sound))
            // 1.1.2 अदेङ् गुणः with 1.1.51 उरण् रपरः: ऋ becomes अर्.
            Karya.GUNA -> requireNotNull(dev.panini.shiksha.Varnamala.getGuna(sound as Svara))
            // 1.1.1 वृद्धिरादैच् with 1.1.51: ऋ becomes आर्.
            Karya.VRDDHI -> requireNotNull(dev.panini.shiksha.Varnamala.getVrddhi(sound as Svara))
            Karya.ADESHA -> error("An ādeśa is stated by its own sūtra.")
        }
    }
}
