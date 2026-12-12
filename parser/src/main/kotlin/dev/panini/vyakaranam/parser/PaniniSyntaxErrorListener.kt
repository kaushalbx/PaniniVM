package dev.panini.vyakaranam.parser

import org.antlr.v4.kotlinruntime.BaseErrorListener
import org.antlr.v4.kotlinruntime.RecognitionException
import org.antlr.v4.kotlinruntime.Recognizer
import org.antlr.v4.kotlinruntime.Token

class PaniniSyntaxErrorListener : BaseErrorListener() {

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
            message = sanskritMessage(msg, offendingSymbol as? Token),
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

    private companion object {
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
