package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals

/** The accent an editor shows on a noun, with the rule that gives it. */
class NounAccentTest {
    private fun hover(word: String) = WordSource.hoverAt("$word गमॢँ + लट् + तिप् ।", 1)?.lines()?.last()

    @Test fun `a stem taken whole goes by the Phitsutras`() {
        assertEquals("स्वरः: घृ॒त (फिट् 1.21 घृतादीनां च)", hover("घृत + अम्"))
        assertEquals("स्वरः: दे॒व (फिट् 1.1 फिषोऽन्त उदात्तः)", hover("देव + सुँ"))
        assertEquals("स्वरः: पञ्च॑न् (फिट् 2.5 न्रः सङ्ख्यायाः)", hover("पञ्चन् + जस्"))
        assertEquals("स्वरः: सर्व॑ (फिट् 2.6 स्वाङ्गशिटामदन्तानाम्)", hover("सर्व + जस्"))
    }

    @Test fun `a word with an affix goes by the affix`() {
        assertEquals("स्वरः: त॒त (3.1.3 आद्युदात्तश्च)", hover("तनुँ + क्त + सुँ"))
        assertEquals("स्वरः: गम॑न (6.1.193 लिति)", hover("गमॢँ + ल्युट् + सुँ"))
        assertEquals("स्वरः: क॒र्तृ (6.1.163 चितः)", hover("डुकृञ् + तृच् + सुँ"))
        assertEquals("स्वरः: गार्ग्य॑ (6.1.197 ञ्नित्यादिर्नित्यम्)", hover("गर्ग + यञ् + सुँ"))
        assertEquals("स्वरः: कर्म॑न् (6.1.197 ञ्नित्यादिर्नित्यम्)", hover("डुकृञ् + उणादि(मनिन्) + सुँ"))
    }
}
