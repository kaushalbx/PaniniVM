package dev.panini.execution

import dev.panini.derivation.UnadiWords
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.Pratipadika
import dev.panini.vyakaranam.ast.UnadyantaPratipadika

/** Which text a root with its affix was read by, and the word the other text makes of the same two: तनुँ + क्त is तत, and तात (उणादि 3.90) is written तनुँ + उणादि(क्त). */
object WordSource {
    /** Null for a word that has no root and affix of its own. */
    fun of(stem: Pratipadika): String? = when (stem) {
        is UnadyantaPratipadika -> StatedAffixReading.words(stem)?.firstOrNull()?.let { "${it.stem} by the Uṇādipāṭha, ${it.sutra.removePrefix(UnadiWords.SOURCE)}" }
        is KridantaPratipadika -> "by the Aṣṭādhyāyī" + UnadiWords.of(stem.dhatu.mulaDhatu, stem.krtPratyaya, stem.upasargas).takeIf { stem.dhatu.sanadiPratyayas.isEmpty() }.orEmpty().let { others ->
            if (others.isEmpty()) "" else "; for ${others.map { "${it.stem} (${it.sutra})" }.distinct().joinToString(", ")} write ${(stem.upasargas + stem.dhatu.mulaDhatu).joinToString(" + ")} + उणादि(${stem.krtPratyaya})"
        }
        else -> null
    }

    /** What the word at [offset] of a program is read by, for an editor to show; null where none stands there. */
    fun at(source: String, offset: Int): String? = nounAt(source, offset)?.let { of(it.pratipadika) }

    /** What an editor shows of the noun at [offset]: its source, and the accent of its stem with the sūtra that gives it. */
    fun hoverAt(source: String, offset: Int): String? = nounAt(source, offset)?.let { noun ->
        (listOfNotNull(of(noun.pratipadika)) + NounAccent.of(noun.pratipadika).takeIf { it.isNotEmpty() }?.let { "स्वरः: " + it.joinToString("; ") }.let(::listOfNotNull)).joinToString("\n").ifEmpty { null }
    }

    private fun nounAt(source: String, offset: Int) = runCatching { dev.panini.vyakaranam.parser.PaniniParser().parseDocument(source) }.getOrNull()?.let { document ->
        UntaughtAffixes.nouns(PvmScript.fromDocument(document)).firstOrNull { word -> word.sourceSpan?.let { offset in it.start until it.endExclusive } == true }
    }
}
