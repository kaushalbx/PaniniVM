package dev.panini.vyakaranam.parser

import dev.panini.ganapatha.KandvadiRoots
import dev.panini.parser.VyakaranamLexer.Tokens
import dev.panini.unadipatha.PlainUnadiAffixes
import org.antlr.v4.kotlinruntime.CommonTokenStream
import org.antlr.v4.kotlinruntime.Token
import org.antlr.v4.kotlinruntime.WritableToken

/** Affixes that only the root before them makes clear get a type of their own before the sentence is parsed. */
internal object AffixMarking {
    fun mark(stream: CommonTokenStream) {
        stream.fill()
        val words = (0 until stream.size()).map(stream::get).filter { it.channel == Token.DEFAULT_CHANNEL }
        for (at in 2 until words.size) {
            if (words[at - 1].type != Tokens.PLUS) continue
            val root = words[at - 2].text.orEmpty(); val affix = words[at].text.orEmpty()
            val joined = at > 2 && words[at - 3].type == Tokens.SAMASA_SEPARATOR
            when {
                // असु + यक् + लट् + तिप्: this यक् belongs to the root (3.1.27); a second one after it is that of the passive (3.1.67).
                words[at].type == Tokens.YAK -> if (KandvadiRoots.isRoot(root)) (words[at] as WritableToken).type = Tokens.KANDVADI_YAK
                // वा + उण् + सुँ: no word but an Uṇādi affix can stand here. A name the grammar knows otherwise is read so only where a sūtra gives it to this root.
                words[at].type == Tokens.IDENTIFIER -> if (PlainUnadiAffixes.standsAfter(root, affix, joined)) (words[at] as WritableToken).type = Tokens.UNADI_PRATYAYA
                PlainUnadiAffixes.isMeant(root, affix, joined) -> (words[at] as WritableToken).type = Tokens.UNADI_PRATYAYA
            }
        }
    }
}
