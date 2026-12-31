package dev.panini.unadipatha

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPathaRegistration
import dev.panini.shiksha.Artha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.toVarnas

/** The roots of the Dhātupāṭha by their number. */
private val dhatus: Map<String, Dhatu> by lazy { DhatuPathaRegistration.allDhatus.associateBy { it.id } }

/**
 * One word that an Uṇādi sūtra makes: its root, what the sūtra does to the root and the affix, and the stem that results.
 *
 * @property id the number of the root in the Dhātupāṭha, or null for a root known only from the sūtras (सौत्र).
 * @property stem the root as the sūtra leaves it before the affix (रम् → रत् in रत्न), or null where the sūtra changes nothing.
 *   What the Aṣṭādhyāyī does (guṇa, vṛddhi, sandhi) is not said here: the derivation does it.
 * @property surface the affix as it sounds with an augment of its own (मुट्: मनि), where it differs from that of the sūtra.
 * @property affix another affix than the first of the sūtra, where the sūtra teaches several.
 * @property before the upasarga or upapada, as it stands before the root.
 */
class UnadiWord(
    val id: String?,
    val rootText: String,
    val form: String,
    val meaning: String,
    val lingas: Set<Linga> = emptySet(),
    val stem: String? = null,
    val surface: String? = null,
    val affix: UnadiRootPratyaya? = null,
    val before: String? = null,
    /** The vowel, from 0, that the sūtra itself makes udātta (सखि 4.136), where the affix does not decide. */
    val udatta: Int? = null,
    /** Rules of the Aṣṭādhyāyī that do not apply to this word, by निपातन or by the बहुलम् of 3.3.1. */
    val barred: Set<String> = emptySet(),
    /** Neither the sūtra nor its commentary says that the [barred] rules do not apply: it is inferred from the word they give. */
    val inferred: Boolean = false,
) {
    val root: Dhatu by lazy {
        if (id == null) Dhatu("सौत्र.$rootText", 0, rootText, rootText, "सौत्रः", "सौत्र धातु", "root of the sūtras", dev.panini.core.DhatuGana.BHVADI)
        else dhatus.getValue(id).also { require(it.sourceSurface == rootText) { "$id is ${it.sourceSurface}, not $rootText" } }
    }
}

/** An Uṇādi sūtra given by the words it makes, one or more from each root. */
abstract class UnadiShabdaSutra(
    number: String,
    text: String,
    /** The affix, or the affixes, as the text of the Uṇādipāṭha names them. */
    pratyaya: String,
    /** The affix as it sounds; empty for क्विप् and for a sūtra whose words each name their own. */
    surface: String,
    itMarkers: Set<ItMarker> = emptySet(),
    /** What the sūtra does besides giving the affix, in Hindi. */
    note: String? = null,
    /** The sūtra lists its words ready-made. */
    nipatita: Boolean = false,
    final override val words: List<UnadiWord> = emptyList(),
) : UnadiSutra(
    number = number, text = text,
    roots = words.filter { it.id != null }.map { it.root }.distinctBy { it.id }.toSet(),
    rootReferences = words.filter { it.id == null }.map { it.rootText }.toSet(),
    pratyaya = pratyaya, pratyayaSurface = surface, itMarkers = itMarkers,
    rootSamjnaMap = words.reversed().associate { it.root.upadesha to Samjna.Rudhi(it.form) },
    rootMeaningMap = words.reversed().associate { it.root.upadesha to Artha.Explanation(it.meaning) },
    lexicalAttestations = words.map { UnadiLexicalAttestation(it.form.toVarnas(), it.lingas, Artha.Explanation(it.meaning), number) },
    isNipatita = nipatita,
    baseSamjnas = setOf(Samjna.Affix.KRT, Samjna.Unit.PRATIPADIKA),
    meaning = Artha.Explanation(words.joinToString("; ") { "${it.form}: ${it.meaning}" }.ifEmpty { text }),
    hindiExplanation = buildString {
        val roots = words.map { it.rootText }.distinct()
        if (roots.isNotEmpty()) append(roots.joinToString(", ")).append(if (roots.size == 1) " धातु से " else " धातुओं से ") else append("इस सूत्र में ")
        append(pratyaya).append(" प्रत्यय होता है।")
        if (words.isEmpty()) append(" इसका अपना कोई उदाहरण नहीं है।")
        if (nipatita) append(" ये शब्द निपातन से बनते हैं।")
        note?.let { append(' ').append(it) }
        if (words.isNotEmpty()) append(" इससे सिद्ध शब्द: ").append(words.joinToString(", ") { "${it.form} (${it.meaning})" }).append('।')
    },
) {
    override fun matchesRoot(dhatu: Dhatu) = words.any { it.makes(dhatu) }

    override fun matchFor(dhatu: Dhatu): UnadiMatch = match(words.first { it.makes(dhatu) })
}
