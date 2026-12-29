package dev.panini.vyakaranam.parser

import org.antlr.v4.kotlinruntime.BaseErrorListener
import org.antlr.v4.kotlinruntime.RecognitionException
import org.antlr.v4.kotlinruntime.Recognizer
import org.antlr.v4.kotlinruntime.Token

class PaniniSyntaxErrorListener(private val source: String = "") : BaseErrorListener() {

    private val mutableErrors = mutableListOf<PaniniSyntaxError>()

    val errors: List<PaniniSyntaxError>
        get() = mutableErrors.toList()

    override fun syntaxError(
        recognizer: Recognizer<*, *>,
        offendingSymbol: Any?,
        line: Int,
        charPositionInLine: Int,
        msg: String,
        e: RecognitionException?,
    ) {
        mutableErrors += PaniniSyntaxError(
            line = line,
            column = charPositionInLine,
            offendingText = (offendingSymbol as? Token)?.takeIf { it.type != Token.EOF }?.text,
            message = sanskritMessage(msg, offendingSymbol as? Token) + affixHint((offendingSymbol as? Token)?.stopIndex),
            span = (offendingSymbol as? Token)?.takeIf { it.startIndex >= 0 && it.stopIndex >= it.startIndex }
                ?.let { dev.panini.vyakaranam.ast.DocumentSourceSpan(it.startIndex, it.stopIndex + 1) },
        )
    }

    /** ANTLR words its errors as a grammar writer reads them; a program writer is told what is wrong in the sentence. */
    private fun sanskritMessage(message: String, token: Token?): String {
        UNKNOWN_CHARACTER.find(message)?.let {
            return "अज्ञातं चिह्नम् '${it.groupValues[1]}'। (Unrecognised character)"
        }
        val missing = MISSING.find(message)?.groupValues?.get(1)
        if (missing != null) return "अत्र '$missing' अपेक्षितम्। ('$missing' is missing here)"
        if (token == null || token.type == Token.EOF) return "वाक्यम् अपूर्णम् अस्ति। (The sentence is incomplete)"
        val expected = EXPECTED.find(message)?.groupValues?.get(1)
        val hint = if (expected == null) "" else " '$expected' अपेक्षितम्।"
        val english = if (expected == null) "" else "; '$expected' was expected"
        return "'${token.text}' अत्र न युज्यते।$hint ('${token.text}' does not fit here$english)"
    }

    /** राम + सु, पठ् + तुमुन्: the affix without the nasal vowel of its upadeśa is another word, and the error shows only after it. */
    private fun affixHint(end: Int?): String {
        val before = if (end == null || end < 0) source else source.take(end + 1)
        val written = WITHOUT_NASAL.findAll(before.substringAfterLast('।').substringAfterLast('॥')).lastOrNull()?.groupValues?.get(1)
            ?: WITH_RUTVA.findAll(before).lastOrNull()?.groupValues?.get(1) ?: return ""
        val upadesha = UPADESHA.getValue(written)
        return " '$written' इत्यस्य स्थाने '$upadesha' इति लेख्यम्। (write '$upadesha', not '$written')"
    }

    private companion object {
        /** Affixes whose उ or इ is nasal in the upadeśa (1.3.2). */
        val UPADESHA = mapOf("सु" to "सुँ", "ङसि" to "ङसिँ", "तुमुन्" to "तुमुँन्", "क्तवतु" to "क्तवतुँ", "क्वसु" to "क्वसुँ",
            // The prādi list has निस् and दुस्; निर् and दुर् are what 8.2.66 makes of them.
            "निर्" to "निस्", "दुर्" to "दुस्")
        val WITH_RUTVA = Regex("(?:^|[\\s+])(निर्|दुर्)(?=\\s*\\+)")
        val WITHOUT_NASAL = Regex("\\+\\s*(${UPADESHA.keys.filterNot { it.endsWith("र्") }.joinToString("|")})(?=\\s|$|[।॥,])")

        val UNKNOWN_CHARACTER = Regex("token recognition error at: '(.*)'", RegexOption.DOT_MATCHES_ALL)
        val MISSING = Regex("^missing '(.+?)' at")

        /** Only a single literal is worth naming; a set of alternatives would be most of the grammar. */
        val EXPECTED = Regex("expecting '([^']+)'$")
    }

    fun throwIfAny() {
        if (mutableErrors.isNotEmpty()) {
            throw PaniniParseException(errors)
        }
    }
}
