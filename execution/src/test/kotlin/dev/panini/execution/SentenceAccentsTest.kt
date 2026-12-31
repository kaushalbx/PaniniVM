package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals

/** Program sentences with the accents of their words, after the Kāśikā's examples on 8.1 and 8.2. A word without marks and ? is one whose accent the program does not tell. */
class SentenceAccentsTest {
    private val rows = """
        देवदत्त + सुँ पच् + लट् + तिप् | | दे॒व॒द॒त्तः प॒च॒ति॒
        पच् + लट् + तिप् देवदत्त + सुँ | | पच॑ति दे॒व॒द॒त्तः
        देवदत्त + सुँ प्र + पच् + लट् + तिप् | | दे॒व॒द॒त्तः प्रप॑चति
        यदि देवदत्त + सुँ पच् + लट् + तिप् तर्हि यज्ञदत्त + सुँ खादृँ + लट् + तिप् | | यदि॑ दे॒व॒द॒त्तः पच॑ति तर्हि॑ य॒ज्ञ॒द॒त्तः खा॒द॒ति॒
        राम + सुँ डुकृञ् + तृच् + सुँ अस् + लट् + तिप् | | रा॒मः क॒र्ता अ॒स्ति॒
        राम + सुँ घृत + अम् पा + लट् + तिप् | | रा॒मः घृ॒तम् पि॒ब॒ति॒
        राम + सुँ राजन्-पुरुष + अम् दृशिँर् + लट् + तिप् | TATPURUSA | रा॒मः रा॒ज॒पु॒रु॒षम् प॒श्य॒ति॒
        राम + सुँ राजन्-पुरुष + अम् दृशिँर् + लट् + तिप् | | रा॒मः राजपुरुषम् प॒श्य॒ति॒
        हे देवदत्त + सुँ पच् + लोट् + सिप् | | हे दे॒व॒द॒त्त॒ प॒च॒
        पच् + लोट् + सिप् देवदत्त + सुँ | | पच॑ दे॒व॒द॒त्तः
        देवदत्त + सुँ पच् + क्त्वा खादृँ + लट् + तिप् | | दे॒व॒द॒त्तः प॒क्त्वा खा॒द॒ति॒
        देवदत्त + सुँ ओदन + अम् प्र + डुकृञ् + तुमुँन् इषुँ + लट् + तिप् | | दे॒व॒द॒त्तः ओ॒द॒नम् प्रक॑र्तुम् इ॒च्छ॒ति॒
        देवदत्त + सुँ पच् + लट् + तिप् | PRASHNANTA | दे॒व॒द॒त्त॑३ः प॒च॒ति॒३
        राम + सुँ ग्राम + अम् गमॢँ + लृट् + तिप् | | रा॒मः ग्राम॑म् ग॒मि॒ष्य॒ति॒
    """.trimIndent().lines().map { row -> row.split("|").map(String::trim) }

    @Test fun `sentences with their accents`() = assertEquals("", rows.mapNotNull { (source, meant, wanted) ->
        val got = runCatching { SentenceAccents.of("$source ।", SentenceAccents.meant(meant.split(" ").filter(String::isNotEmpty))).single() }
        val text = got.map { it.marked.removeSuffix(" ।") }.getOrElse { it.stackTraceToString().take(500) }
        "$source: $text, not $wanted ${got.getOrNull()?.words?.map { it.reason }}".takeUnless { text == wanted }
    }.joinToString("\n"))
}
