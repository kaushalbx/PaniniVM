package dev.panini.execution

import dev.panini.execution.binding.VyakaranamExecutionAdapter
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.Test
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** 1.3.25–1.3.29 and 1.3.84–1.3.85: niyamas that turn on whether the verb has an object, checked on the clause. */
class ObjectConditionedPadaNiyamaTest {
    private fun error(source: String): String? =
        runCatching { VyakaranamExecutionAdapter.analyzeGrammar(PaniniParser().parse(source)) }.exceptionOrNull()
            ?.let { generateSequence(it) { cause -> cause.cause }.joinToString(" | ") { cause -> cause.message.orEmpty() } }

    private fun refused(source: String, sutra: String) {
        val message = error(source)
        assertTrue(message != null && sutra in message, "$source: $message")
    }

    private fun admitted(source: String) = assertNull(error(source), source)

    @Test fun `upa ram is parasmaipada with an object and either pada without one`() {
        // 1.3.84 उपाच्च: यज्ञदत्तम् उपरमति; 1.3.85 विभाषाऽकर्मकात्: उपरमति or उपरमते.
        admitted("राम + सुँ सीता + अम् उप + रमुँ + लट् + तिप् ।")
        refused("राम + सुँ सीता + अम् उप + रमुँ + लट् + त ।", "1.3.84")
        admitted("राम + सुँ उप + रमुँ + लट् + तिप् ।")
        admitted("राम + सुँ उप + रमुँ + लट् + त ।")
    }

    @Test fun `sam gam is atmanepada only without an object`() {
        // 1.3.29 समो गम्यृच्छिभ्याम्: सङ्गच्छते; with an object the root's own parasmaipada, ग्रामं सङ्गच्छति.
        admitted("राम + सुँ सम् + गमॢँ + लट् + त ।")
        refused("राम + सुँ सम् + गमॢँ + लट् + तिप् ।", "1.3.29")
        admitted("राम + सुँ सीता + अम् सम् + गमॢँ + लट् + तिप् ।")
        refused("राम + सुँ सीता + अम् सम् + गमॢँ + लट् + त ।", "1.3.29")
    }

    @Test fun `aa yam is atmanepada without an object and either pada with one`() {
        // 1.3.28 आङो यमहनः: आयच्छते without an object; with one, a limb of the agent (हस्तम्) is a meaning.
        refused("राम + सुँ आङ् + यमँ + लट् + तिप् ।", "1.3.28")
        admitted("राम + सुँ आङ् + यमँ + लट् + त ।")
        admitted("राम + सुँ सीता + अम् आङ् + यमँ + लट् + तिप् ।")
        admitted("राम + सुँ सीता + अम् आङ् + यमँ + लट् + त ।")
    }

    @Test fun `upa stha is atmanepada without an object`() {
        // 1.3.26 अकर्मकाच्च: उपतिष्ठते; with an object 1.3.25 (praise with a mantra) is a meaning.
        refused("राम + सुँ उप + ष्ठा + लट् + तिप् ।", "1.3.25–26")
        admitted("राम + सुँ उप + ष्ठा + लट् + त ।")
        admitted("राम + सुँ सीता + अम् उप + ष्ठा + लट् + तिप् ।")
    }
}
