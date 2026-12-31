package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AmaraSensesTest {
    /** Letters without what sandhi and case may change: vowels at a word's edge, nasals and the final consonant. */
    private fun bones(text: String) = text.filter { it in 'क'..'ह' }.replace(Regex("[ङञणनमं]"), "")

    @Test fun `every word stands in the line it is cited from`() {
        // त्सरुः खड्गादिमुष्टौ and the like keep their consonants through sandhi; क्षुध् and तृष् end in another stop there.
        val missing = AmaraSenses.lines.flatMap { line -> line.words.filterNot { word ->
            val sought = bones(word).let { if (word.endsWith("्")) it.dropLast(if (it.isNotEmpty() && word.dropLast(1).last() in "सध") 1 else 0) else it }
            sought in bones(line.text) }.map { "${line.line}: $it" } }
        assertEquals("", missing.joinToString("\n"))
    }

    @Test fun `no line and no word is given twice for one sense`() {
        assertEquals(emptyList(), AmaraSenses.lines.groupBy { it.sense to it.line }.filterValues { it.size > 1 }.keys.toList())
        // तोत्र is both the goad of the elephant's keeper and that of the ploughman.
        assertEquals(listOf("तोत्र"), AmaraSenses.lines.flatMap { line -> line.words.map { line.sense to it } }.groupingBy { it }.eachCount().filterValues { it > 1 }.keys.map { it.second })
    }

    @Test fun `a compound that ends in a word for a place is a place`() {
        for (stem in listOf("ग्राम", "पाठशाला", "विद्यालय", "देवालय", "राजगृह")) assertTrue(AmaraSenses.isPlace(stem), stem)
        for (stem in listOf("सङ्ग्राम", "नूपुर", "जीवन", "पुस्तक")) assertFalse(AmaraSenses.isPlace(stem), stem)
        assertEquals("2.8.1116", AmaraSenses.find("परशु", AmaraSense.TOOL)?.line)
    }
}
