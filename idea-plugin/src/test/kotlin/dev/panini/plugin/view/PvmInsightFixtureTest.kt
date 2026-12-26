package dev.panini.plugin.view

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import dev.panini.plugin.PvmFile
import dev.panini.plugin.PvmFileType

class PvmInsightFixtureTest : BasePlatformTestCase() {
    private fun place(source: String, at: String): Pair<PvmInsight.Place, Int> {
        val file = myFixture.configureByText(PvmFileType.INSTANCE, source) as PvmFile
        val offset = source.indexOf(at)
        return requireNotNull(PvmInsight.place(file, offset)) to offset
    }

    fun testTheWordAtTheCaretIsDerivedWithItsSutras() {
        val derivation = requireNotNull(PvmInsight.derivation(place("राम + सुँ फल + अम् ग्रह् + लट् + तिप् ।", "राम").first))
        assertEquals("रामः", derivation.surface)
        assertTrue("${derivation.steps}", derivation.steps.any { it.sutra == "8.3.15" && it.text.isNotEmpty() })
    }

    fun testTheSentenceIsShownAsAnActionWithItsRoles() {
        val (place, offset) = place("राम + सुँ फल + अम् ग्रह् + लट् + तिप् ।", "फल")
        val action = PvmInsight.actions(place, offset).single()
        assertEquals(setOf("कर्तृ", "कर्मन्"), action.roles.map { it.role }.toSet())
        assertTrue(action.roles.all { it.evidence.isNotEmpty() && it.start != null })
        val picture = PvmKarakaPicture {}
        picture.show(listOf(action))
        picture.setSize(600, 300)
        picture.paint(java.awt.image.BufferedImage(600, 300, java.awt.image.BufferedImage.TYPE_INT_ARGB).graphics)
    }

    fun testNounAndVerbForms() {
        val noun = PvmInsight.forms(place("राम + सुँ ग्रह् + लट् + तिप् ।", "राम").first.word, null).single()
        assertEquals(listOf("रामः", "रामौ", "रामाः"), noun.rows.first().second)
        assertEquals(7, noun.rows.size)
        val verb = PvmInsight.forms(place("राम + सुँ भू + लट् + तिप् ।", "भू").first.word, null).single()
        assertEquals(listOf("भवति", "भवतः", "भवन्ति"), verb.rows.first().second)
        val give = PvmInsight.forms(place("राम + सुँ फल + अम् दा + लट् + तिप् ।", "दा +").first.word, null)
        assertTrue("$give", give.any { it.rows.first().second.first() == "ददाति" })
        val future = PvmInsight.forms(place("राम + सुँ भू + लट् + तिप् ।", "भू").first.word, "लृट्").single()
        assertEquals("भविष्यति", future.rows.first().second.first())
    }

    fun testSutrasAreFoundByNumberAndWord() {
        assertEquals("इको यणचि", PvmInsight.sutras("6.1.77").single()[1].trimEnd('।', ' '))
        assertTrue(PvmInsight.sutras("6.1").all { it[0].startsWith("6.1.") })
        assertTrue(PvmInsight.sutras("यणचि").any { it[0] == "6.1.77" })
    }
}
