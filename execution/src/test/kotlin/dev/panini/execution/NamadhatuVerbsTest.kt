package dev.panini.execution

import dev.panini.analysis.FrameKarakaResolution
import dev.panini.execution.binding.VyakaranamExecutionAdapter
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.Test
import kotlin.test.assertEquals

/** Verbs made of nouns written in a program (3.1.8–3.1.25), with the Kāśikā's examples: the words, and what each noun is to the verb. A participle beside its doer has no kāraka of its own, whatever root it is made from. */
class NamadhatuVerbsTest {
    private val rows = """
        देवदत्त + सुँ पुत्र + क्यच् + लट् + तिप् | देवदत्तः पुत्रीयति | KARTR
        उपाध्याय + सुँ छात्र + अम् पुत्र + क्यच् + लट् + तिप् | उपाध्यायः छात्रम् पुत्रीयति | KARTR KARMAN
        राजन् + सुँ पुत्र + काम्यच् + लट् + तिप् | राजा पुत्रकाम्यति | KARTR
        काक + सुँ श्येन + क्यङ् + लट् + त | काकः श्येनायते | KARTR
        शिशु + सुँ शब्द + क्यङ् + लट् + त | शिशुः शब्दायते | KARTR
        भृत्य + सुँ नमस् + क्यच् + लट् + तिप् देव + शस् | भृत्यः नमस्यति देवान् | KARTR KARMAN
        आकाश + सुँ लोहित + क्यष् + लट् + त | आकाशः लोहितायते | KARTR
        आकाश + सुँ लोहित + क्यष् + लट् + तिप् | आकाशः लोहितायति | KARTR
        राजन् + सुँ शत्रु + अम् अभि + सेना + णिच् + लट् + तिप् | राजा शत्रुम् अभिषेणयति | KARTR KARMAN
        नापित + सुँ माणवक + अम् मुण्ड + णिच् + लट् + तिप् | नापितः माणवकम् मुण्डयति | KARTR KARMAN
        गो + सुँ उद् + पुच्छ + णिङ् + लट् + त | गौः उत्पुच्छयते | KARTR
        भिक्षु + सुँ सम् + चीवर + णिङ् + लट् + त | भिक्षुः संचीवरयते/सञ्चीवरयते | KARTR
        देवदत्त + सुँ पुत्र + क्यच् + लृट् + तिप् | देवदत्तः पुत्रीयिष्यति | KARTR
        देवदत्त + सुँ पुत्र + क्यच् + लङ् + तिप् | देवदत्तः अपुत्रीयत् | KARTR
        देवदत्त + सुँ पुत्र + क्यच् + तुमुँन् इषुँ + लट् + तिप् | देवदत्तः पुत्रीयितुम् इच्छति | KARTR
        देवदत्त + सुँ पुत्र + क्यच् + क्त्वा वन + अम् गमॢँ + लट् + तिप् | देवदत्तः पुत्रीयित्वा वनम् गच्छति | KARTR KARMAN
        शिशु + सुँ शब्द + क्यङ् + क्त्वा शीङ् + लट् + त | शिशुः शब्दायित्वा शेते | KARTR
        देवदत्त + सुँ पुत्र + क्यच् + शतृ + सुँ हसेँ + लट् + तिप् | देवदत्तः पुत्रीयन् हसति | KARTR ANIRDHARITA
        शिशु + सुँ शब्द + क्यङ् + शानच् + सुँ गमॢँ + लट् + तिप् | शिशुः शब्दायमानः गच्छति | KARTR ANIRDHARITA
        आचार्य + टा छात्र + सुँ पुत्र + क्यच् + यक् + लट् + त | आचार्येण छात्रः पुत्रीय्यते | KARTR KARMAN
        नापित + टा माणवक + सुँ मुण्ड + णिच् + यक् + लट् + त | नापितेन माणवकः मुण्ड्यते | KARTR KARMAN
        नापित + टा माणवक + सुँ मुण्ड + णिच् + क्त + सुँ | नापितेन माणवकः मुण्डितः |
        नापित + सुँ माणवक + अम् मुण्ड + णिच् + लुङ् + तिप् | नापितः माणवकम् अमुमुण्डत् | KARTR KARMAN
        नापित + सुँ माणवक + अम् मुण्ड + णिच् + लृट् + तिप् | नापितः माणवकम् मुण्डयिष्यति | KARTR KARMAN
        नापित + सुँ माणवक + अम् मुण्ड + णिच् + लिट् + तिप् | नापितः माणवकम् मुण्डयाञ्चकार/मुण्डयांचकार/मुण्डयाम्बभूव/मुण्डयांबभूव/मुण्डयामास | KARTR KARMAN
        तापस + सुँ तपस् + क्यङ् + लट् + तिप् | तापसः तपस्यति | KARTR
        वणिज् + सुँ सम् + भाण्ड + णिङ् + लट् + त | वणिक्/वणिग् संभाण्डयते/सम्भाण्डयते | KARTR
        राम + सुँ माला + अम् कल + णिच् + लट् + तिप् | रामः मालाम् कलयति | KARTR KARMAN
        राम + सुँ माला + अम् कल + णिच् + लुङ् + तिप् | रामः मालाम् अचकलत् | KARTR KARMAN
        राम + सुँ सूप + अम् लवण + णिच् + क्त्वा खादृँ + लट् + तिप् | रामः सूपम् लवणयित्वा खादति | KARMAN KARTR
        नापित + सुँ मुण्ड + णिच् + शतृ + सुँ हसेँ + लट् + तिप् | नापितः मुण्डयन् हसति | KARTR ANIRDHARITA
        शिशु + सुँ शब्द + क्यङ् + तुमुँन् इषुँ + लट् + तिप् | शिशुः शब्दायितुम् इच्छति | KARTR
        शिशु + टा शब्द + क्यङ् + यक् + लट् + त | शिशुना शब्दाय्यते | KARTR
        राजन् + सुँ सेना + णिच् + तुमुँन् इषुँ + लट् + तिप् | राजा सेनयितुम् इच्छति | KARTR
        देवदत्त + सुँ पुत्र + क्यच् + सन् + लट् + तिप् | देवदत्तः पुपुत्रीयिषति/पुतित्रीयिषति/पुत्रीयियिषति | KARTR
        राम + सुँ देवदत्त + टा पुत्र + क्यच् + णिच् + लट् + तिप् | रामः देवदत्तेन पुत्रीययति |
        राम + सुँ शिशु + टा शब्द + क्यङ् + णिच् + लट् + तिप् | रामः शिशुना शब्दाययति |
        राम + सुँ पुत्र + क्यच् + लोट् + तिप् | रामः पुत्रीयतु | KARTR
        राम + सुँ पुत्र + क्यच् + लिङ् + तिप् | रामः पुत्रीयेत् | KARTR
        राम + सुँ पुत्र + क्यच् + लुङ् + तिप् | रामः अपुत्रीयीत् | KARTR
        राम + सुँ पुत्र + क्यच् + लिट् + तिप् | रामः पुत्रीयाञ्चकार/पुत्रीयांचकार/पुत्रीयाम्बभूव/पुत्रीयांबभूव/पुत्रीयामास | KARTR
        बालक + सुँ कृष्ण + क्विप् + लट् + तिप् | बालकः कृष्णति | KARTR
        अश्व + सुँ अश्व + क्विप् + लट् + तिप् | अश्वः अश्वति | KARTR
    """.trimIndent().lines().filter { it.isNotBlank() }.map { it.split("|").map(String::trim) }

    @Test fun `the words`() = assertEquals("", rows.mapNotNull { (source, words) ->
        val wanted = words.split(" ").map { it.split("/") }
        val said = runCatching { PvmUktiSadhaka().certify("$source ।").map { it.surface } }.getOrElse { listOf("$it") }
        "$source: $said".takeUnless { said.size == wanted.size && said.zip(wanted).all { (word, right) -> word in right } }
    }.joinToString("\n"))

    @Test fun `their karakas`() = assertEquals("", rows.filter { it[2].isNotEmpty() }.mapNotNull { (source, _, karakas) ->
        val given = runCatching { karakasOf(source) }.getOrElse { listOf("$it") }
        "$source: $given, not $karakas".takeUnless { given == karakas.split(" ") }
    }.joinToString("\n"))

    private fun karakasOf(source: String): List<String> {
        val analysis = requireNotNull(VyakaranamExecutionAdapter.analyzeGrammar(PaniniParser().parse("$source ।")))
        return analysis.frames.flatMap { it.relations }.map { (it.resolution as? FrameKarakaResolution.Resolved)?.karaka?.name ?: "?" }
    }
}
