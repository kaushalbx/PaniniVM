package dev.panini.unadipatha

import dev.panini.core.Upasarga
import dev.panini.dhatupatha.DhatuPatha

/**
 * The Uṇādi affixes that are plain from their name: वा + उण् can be only वायु (1.1). One that the Aṣṭādhyāyī also gives to roots is not, since तनुँ + क्त is तत there and
 * तात (3.90) here, so it keeps the marker: तनुँ + उणादि(क्त).
 */
object PlainUnadiAffixes {
    /** The upadeśas that the Aṣṭādhyāyī gives to roots too, as kṛt affixes or, सन्, यक् and the उ of तनोति, for verbs. */
    val shared: Set<String> = setOf(
        "अ", "अच्", "अनि", "इञ्", "इत्र", "इन्", "इनि", "इष्णुच्", "उ", "ऊक", "क", "क्त", "क्रुकन्", "क्वनिप्", "क्विन्", "क्विप्", "ट", "ड", "तृच्", "तृन्", "त्वन्", "मनिन्", "य", "यक्", "यत्", "युच्", "र", "रु", "वनिप्",
        "वुन्", "ष्ट्रन्", "सन्",
    )

    /**
     * Those of [shared] that the Aṣṭādhyāyī gives only to roots it names, or with a word before the root: इत्र (3.2.184–186), इन् (3.2.24–27), इष्णुच् (3.2.136–138), ऊक (3.2.165),
     * क्विन् (3.2.58–60), रु (3.2.159), ष्ट्रन् (3.2.181–183), अनि after नञ् (3.3.112). After another root alone they are plain too: वसँ + ष्ट्रन् is वस्त्र. The rest go after
     * nearly any root there: तृच् (3.1.133), क्विप् (3.2.76), मनिन् (3.2.75).
     */
    private val named = setOf("अनि", "इत्र", "इन्", "इष्णुच्", "ऊक", "क्विन्", "रु", "ष्ट्रन्")

    /** What the Aṣṭādhyāyī and the Uṇādipāṭha both give: शसुँ + ष्ट्रन् (3.2.182). */
    private val inBoth = setOf("शसुँ" to "ष्ट्रन्")

    /** प्रथ् + अमच् is a word of the language already, the number प्रथम. */
    private fun isOrdinal(root: String, affix: String) = affix == "अमच्" && root.startsWith("प्रथ्")

    /** Names that mean something else elsewhere in a sentence: taddhitas, which no root takes (4.1.1), prefixes and particles. */
    private val otherwiseKnown = setOf("अति", "अथ", "अप", "अमच्", "आलच्", "इतच्", "इति", "इनच्", "इलच्", "ईकन्", "ईरन्", "उरच्", "कक्", "कन्", "ख", "त", "ति", "तिकन्", "तु", "त्र", "न", "नि", "फक्", "युक्", "वि")

    private val pairs: Set<Pair<String, String>> by lazy {
        UnadiPatha.sutras.flatMapTo(hashSetOf()) { sutra -> sutra.words.flatMap { word -> listOf(word.root.upadesha, word.root.sourceSurface).map { it to sutra.match(word).pratyaya } } }
    }
    private val names by lazy { pairs.mapTo(hashSetOf()) { it.second } - shared }
    private val roots by lazy { pairs.mapTo(hashSetOf()) { it.first } + DhatuPatha.all.flatMap { listOf(it.upadesha, it.sourceSurface) } }

    /** Whether [affix] needs the marker उणादि after [root], which has a word joined before it where [hasUpapada]. */
    fun needsMarker(root: String, affix: String, hasUpapada: Boolean = false): Boolean = isOrdinal(root, affix) || affix in shared && (hasUpapada || affix !in named || (root to affix) !in pairs || (root to affix) in inBoth)

    /** Whether [affix], which has a use of its own elsewhere, can be only that of the Uṇādipāṭha after [root]. */
    fun isMeant(root: String, affix: String, hasUpapada: Boolean): Boolean =
        Upasarga.fromUpadesha(root) == null && (affix in otherwiseKnown || affix in named) && (root to affix) in pairs && !needsMarker(root, affix, hasUpapada)

    /** Whether [root] is a root and [affix] an affix of the Uṇādipāṭha alone, taught of this root or not. */
    fun standsAfter(root: String, affix: String, hasUpapada: Boolean): Boolean =
        // सम् + गण्: a prefix and a root, though a root is written सम् too.
        Upasarga.fromUpadesha(root) == null && (affix in names && root in roots || isMeant(root, affix, hasUpapada))
}
