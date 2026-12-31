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
            मथुरा + अण् + ङीप् + पाशप् + टाप् + सुँ|माथुरीपाशा
            मथुरा + अण् + ङीप् + जातीयर् + टाप् + सुँ|माथुरजातीया
            लोह + अञ् + ङीप् + पाशप् + टाप् + सुँ|लौहपाशा
            कठ + ङीष् + पाशप् + टाप् + सुँ|कठीपाशा
            कठ + ङीष् + देशीयर् + टाप् + सुँ|कठदेशीया
            पटु + ङीष् + पाशप् + टाप् + सुँ|पटुपाशा
            पञ्चम + ङीप् + पाशप् + टाप् + सुँ|पञ्चमीपाशा
            दर्शनीय + टाप् + पाशप् + टाप् + सुँ|दर्शनीयपाशा
            मद्र + कन् + टाप् + पाशप् + टाप् + सुँ|मद्रिकापाशा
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

    @Test fun `a word is asked which sutra makes it and what it means`() {
        fun said(line: String) = (PaniniVM().eval("$line मुद्र् + णिच् + लोट् + सिप् ।", sessionKey = "s") as ExecutionResult.Success).value
        assertEquals("4.1.105 गर्गादिभ्यो यञ्", said("गर्ग + यञ् + ङस् सूत्र + अम्"))
        assertEquals("गोत्र", said("गर्ग + यञ् + ङस् अर्थ + अम्"))
        assertEquals("3.2.1 कर्मण्यण्", said("कुम्भ-डुकृञ् + अण् + ङस् सूत्र + अम्"))
        // The sense said before the word chooses among the sūtras that give it ठक्.
        assertEquals("4.4.3 संस्कृतम्", said("संस्कृत + ङि अर्थ + ङि दधि + ठक् + ङस् सूत्र + अम्"))
        assertEquals("संस्कृत", said("संस्कृत + ङि अर्थ + ङि दधि + ठक् + ङस् अर्थ + अम्"))
    }

    @Test fun `a sense named by a verb is quoted`() {
        fun said(line: String) = (PaniniVM().eval("$line मुद्र् + णिच् + लोट् + सिप् ।", sessionKey = "s") as ExecutionResult.Success).value
        val plays = "दिवुँ + लट् + तिप् इति अर्थ + ङि अक्ष + ठक् + ङस्"
        assertEquals("दीव्यति", said("$plays अर्थ + अम्"))
        assertEquals("4.4.2 तेन दीव्यति खनति जयति जितम्", said("$plays सूत्र + अम्"))
        // The sense may be said as the sūtra has it: तेन दीव्यति.
        assertEquals("दीव्यति", said("तद् + टा $plays अर्थ + अम्"))
        // One root with a prefix, and one in the ātmanepada.
        assertEquals("4.4.5 तरति", said("तॄ + लट् + तिप् इति अर्थ + ङि उडुप + ठक् + ङस् सूत्र + अम्"))
        assertEquals("4.4.8 चरति", said("चरँ + लट् + तिप् इति अर्थ + ङि दधि + ठक् + ङस् सूत्र + अम्"))
        assertEquals("4.2.59 तदधीते तद्वेद", said("तद् + अम् अधि + इङ् + लट् + त इति अर्थ + ङि व्याकरण + अण् + ङस् सूत्र + अम्"))
        // The words before the sense are the sentence's own, and every word of it is said.
        assertEquals("जनः दीव्यति इति अर्थे आक्षिकम् पश्यति",
            PvmUktiSadhaka().certify("जन + सुँ दिवुँ + लट् + तिप् इति अर्थ + ङि अक्ष + ठक् + अम् दृशिँर् + लट् + तिप् ।").joinToString(" ") { it.surface })
        assertEquals(emptyList(), PrakriyaScriptValidator.validate("जन + सुँ दिवुँ + लट् + तिप् इति अर्थ + ङि अक्ष + ठक् + अम् दृशिँर् + लट् + तिप् ।").map { it.code })
    }

    @Test fun `an affix no sutra gives is a warning`() {
        fun codes(source: String) = PrakriyaScriptValidator.validate(source).map { it.code to it.offendingText }
        assertEquals(listOf<Pair<String?, String?>>("AFFIX_NOT_TAUGHT" to "राम + यञ् + सुँ"), codes("राम + यञ् + सुँ वन + अम् गमॢँ + लट् + तिप् ।"))
        assertEquals(emptyList(), codes("गोत्र + ङि अर्थ + ङि गर्ग + यञ् + सुँ वन + अम् गमॢँ + लट् + तिप् ।"))
        assertEquals(listOf<String?>("AFFIX_NOT_TAUGHT"), codes("विकार + ङि अर्थ + ङि गर्ग + यञ् + सुँ वन + अम् गमॢँ + लट् + तिप् ।").map { it.first })
        assertEquals(emptyList(), codes("गर्ग + यञ् + सुँ वन + अम् गमॢँ + लट् + तिप् ।"))
    }
}
