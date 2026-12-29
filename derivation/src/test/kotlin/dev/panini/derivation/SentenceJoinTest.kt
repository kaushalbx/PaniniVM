package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Three words joined in one derivation: every boundary gets the sandhi it has when only its two words are joined. */
class SentenceJoinTest {
    private val sandhi = SandhiEngine()

    private fun pada(id: Int, word: String, vararg samjnas: Samjna) =
        SandhiEngine.Pada(DerivationTerm("p$id", word, TermKind.PRATIPADIKA, upadesha = word), samjnas = samjnas.toSet())

    private fun all(vararg words: String) = sandhi.joinAll(words.mapIndexed { i, word -> pada(i, word) }).map { r -> r.final.terms.joinToString(" ") { it.surface } }
    private fun first(vararg words: String) = all(*words).first()

    @Test fun `rutva before a voiced sound at every boundary (6_1_113, 6_1_114, 6_1_109)`() {
        assertEquals("यशो मनो गच्छति", first("यशस्", "मनस्", "गच्छति"))
        assertEquals("यशो ऽत्र गच्छति", first("यशस्", "अत्र", "गच्छति"))
        assertEquals("यशो ऽन्यो ऽत्र", first("यशस्", "अन्यस्", "अत्र"))
        assertEquals("रामो मनः शोभते", first("रामस्", "मनस्", "शोभते"))
        assertEquals("वने ऽत्र गच्छति", first("वने", "अत्र", "गच्छति"))
        assertEquals("रामो बालो नरो गच्छति", first("रामस्", "बालस्", "नरस्", "गच्छति"))
    }

    @Test fun `vowels meet at every boundary (6_1_77, 6_1_87, 6_1_88, 6_1_101)`() {
        assertEquals("सीतात्र गच्छति", first("सीता", "अत्र", "गच्छति"))
        assertEquals("सीतैव गच्छति", first("सीता", "एव", "गच्छति"))
        assertEquals("सीतेह गच्छति", first("सीता", "इह", "गच्छति"))
        assertEquals("नद्यत्र गच्छति", first("नदी", "अत्र", "गच्छति"))
        assertEquals("सीतात्रैव गच्छति", first("सीता", "अत्र", "एव", "गच्छति"))
        assertTrue("नदि अत्र गच्छति" in all("नदी", "अत्र", "गच्छति")) // 6.1.127, Śākalya's option
    }

    @Test fun `one boundary does not stop the other (8_3_19, 8_3_22)`() {
        assertEquals("यशो गृह इह", first("यशस्", "गृहे", "इह"))
        assertEquals("देवा गृह इह", first("देवास्", "गृहे", "इह"))
        assertTrue("देवा गृहय् इह" in all("देवास्", "गृहे", "इह"))
        assertTrue(all("देवास्", "गृहे", "इह").none { it.startsWith("देवाय्") }) // 8.3.22 has no option
    }

    @Test fun `a pragrhya first word stays apart (6_1_125)`() {
        fun join(vararg samjnas: Samjna) = sandhi.joinAll(listOf(pada(0, "माले", *samjnas), pada(1, "अत्र"), pada(2, "गच्छति"))).first().final.terms.map { it.surface }
        assertEquals(listOf("माले", "अत्र", "गच्छति"), join(Samjna.PRAGRHYA))
        assertEquals(listOf("माले", "ऽत्र", "गच्छति"), join())
        val vowel = sandhi.joinAll(listOf(pada(0, "हरी", Samjna.PRAGRHYA), pada(1, "एतौ"), pada(2, "गच्छतस्"))).first().final.terms.map { it.surface }
        assertEquals(listOf("हरी", "एतौ"), vowel.take(2))
    }

    @Test fun `each boundary is as in the two words alone`() {
        val before = listOf("यशस्", "रामस्", "हरिस्", "वने", "विष्णो", "नदी", "तत्", "पुनर्", "सीता", "फलम्", "देवास्")
        val middle = listOf("मनस्", "अत्र", "इह", "एव", "गृहे", "साधुस्", "अन्यस्", "तम्", "वाक्", "ओदनस्", "बालौ")
        val after = listOf("गच्छति", "अत्र", "इह", "एव", "तत्र", "शोभते", "हसति")
        val pairs = (before.flatMap { a -> middle.map { a to it } } + middle.flatMap { a -> after.map { a to it } }).distinct()
            .parallelStream().map { it to first(it.first, it.second) }.toList().toMap()
        val wrong = before.flatMap { a -> middle.flatMap { b -> after.map { Triple(a, b, it) } } }.parallelStream().map { (a, b, c) ->
            val left = pairs.getValue(a to b).split(" ")
            val right = pairs.getValue(b to c)
            // The first pair gives the start of the middle word, the second pair gives its end.
            val wanted = when {
                left.size == 1 -> { // the first letter of the middle word has merged; the rest of it starts here
                    val rest = b.drop(1).removeSuffix("स्")
                    left[0].take(left[0].lastIndexOf(rest)) + right.drop(1)
                }
                left[1].startsWith("ऽ") -> left[0] + " ऽ" + right.drop(1)
                else -> left[0] + " " + right
            }
            first(a, b, c).let { if (it == wanted) "" else "$a $b $c: $it, not $wanted" }
        }.toList().filter(String::isNotEmpty)
        assertEquals("", wrong.joinToString("\n"))
    }
}
