package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals

/** Words written with the affixes that the sūtras of the third, fourth and fifth books give (§4.4). */
class StatedAffixWordsTest {
    @Test fun `each word is said as its sutra makes it`() {
        val sadhaka = PvmUktiSadhaka()
        val wrong = """
            गर्ग + यञ् + सुँ|गार्ग्यः
            गर्ग + यञ् + फक् + सुँ|गार्ग्यायणः
            विनत + टाप् + ढक् + सुँ|वैनतेयः
            राष्ट्र + घ + सुँ|राष्ट्रियः
            अश्व + ठक् + भिस्|आश्विकैः
            अश्व + ठक् + ङीप् + सुँ|आश्विकी
            तारका + इतच् + सुँ|तारकितः
            गुरु + तल् + ङे|गुरुतायै
            गुरु + त्व + सुँ|गुरुत्वम्
            लघु + इमनिँच् + सुँ|लघिमा
            कुम्भ-डुकृञ् + अण् + जस्|कुम्भकाराः
            गो-डुदाञ् + क + सुँ|गोदः
            प्रिय-वदँ + खच् + सुँ|प्रियंवदः
            नृतीँ + ष्वुन् + सुँ|नर्तकः
            उप + स्था + उकञ् + सुँ|उपस्थायुकः
            राम + यञ् + सुँ|राम+यञ्+सुँ
            अश्व + ठक् + टाप् + सुँ|अश्व+ठक्+टाप्+सुँ
        """.trimIndent().lines().mapNotNull { row ->
            val (source, said) = row.split("|")
            val whole = sadhaka.sadhayaScript("$source गमॢँ + लट् + तिप् ।")
            // The word stands before a voiced sound here, so its end is compared as before a pause.
            val word = whole.substringBeforeLast(" गच्छति").trim().let { if (it.endsWith("ो")) it.dropLast(1) + "ः" else if (it.endsWith("ं")) it.dropLast(1) + "म्" else it.replace(Regex("र्$"), "ः") }
            "$row => $word".takeIf { word != said }
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    @Test fun `such a word is a name of its own`() {
        val vm = PaniniVM()
        fun run(line: String) = vm.eval(line, sessionKey = "s")
        run("पञ्चन् + शस् गर्ग + ङि स्था + णिच् + लोट् + सिप् ।")
        run("सप्तन् + शस् गर्ग + यञ् + ङि स्था + णिच् + लोट् + सिप् ।")
        assertEquals("सप्तन्", (run("गर्ग + यञ् + अम् मुद्र् + णिच् + लोट् + सिप् ।") as ExecutionResult.Success).value)
        assertEquals("पञ्चन्", (run("गर्ग + अम् मुद्र् + णिच् + लोट् + सिप् ।") as ExecutionResult.Success).value)
    }

    @Test fun `an affix no sutra gives is a warning`() {
        fun codes(source: String) = PrakriyaScriptValidator.validate(source).map { it.code to it.offendingText }
        assertEquals(listOf<Pair<String?, String?>>("AFFIX_NOT_TAUGHT" to "राम + यञ् + सुँ"), codes("राम + यञ् + सुँ वन + अम् गमॢँ + लट् + तिप् ।"))
        assertEquals(emptyList(), codes("गर्ग + यञ् + सुँ वन + अम् गमॢँ + लट् + तिप् ।"))
    }
}
