package dev.panini.execution

import dev.panini.vyakaranam.ast.Pipeline
import dev.panini.vyakaranam.ast.PipelineStage
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class PurvaparaPipelineTest {

    private val vm = PaniniVM()

    @Test
    fun testPurvaparaPipelineExecution() {
        val script = """
            # Domain declaration
            गणित + सुँ इति अधि + कृ + घञ् + सुँ असँ + लट् + तिप् ।

            # Kriyā 1 (योगः / Addition): 5 + 2 = 7 (सप्त)
            गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् पञ्चन् + शस् च युज् + णिच् + लोट् + सिप् ॥

            # Kriyā 2 (अन्तरम् / Subtraction): 10 - 2 = 8 (अष्ट)
            गणित + ङस् वि + युज् + णिच् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            दशन् + शस् द्वि + औट् च वि + युज् + णिच् + लोट् + सिप् ॥

            # Compound Pipeline (6.1.84 एकः पूर्वपरयोः):
            # Stage 1 (पूर्व): गुण् (5 + 2 = 7)
            # Stage 2 (पर): रन्ध्र (7 - 2 = 5)
            पञ्चन् + शस् द्वि + औट् च गणित + ङस् गण + ल्युट् + टा ततः गणित + ङस् वि + युज् + णिच् + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()

        val results = vm.evalScript(script)
        val success = results.filterIsInstance<ExecutionResult.Success>()
        assertTrue(success.isNotEmpty(), "Expected successful execution of Purvapara pipeline, but got: $results")
        assertEquals("अष्ट", success.last().value, "Expected pipeline result 8 (अष्ट) after Stage 1 (5 * 2 = 10) and Stage 2 (10 - 2 = 8)")
    }

    @Test
    fun `pipeline directive compiles to structured stages`() {
        val source = "पञ्चन् + शस् द्वि + औट् च गणित + ङस् गुण् + ल्युट् + ङस् गणित + ङस् रन्ध्र + ल्युट् + ङस् पूर्व + ङस् पर + ङस् एका + सुँ कृ + लोट् + सिप् ।"
        val plan = assertIs<Pipeline>(PaniniParser().parse(source).body)

        assertEquals(listOf("पञ्चन्", "द्वि"), plan.arguments)
        assertEquals(
            listOf(
                PipelineStage("गणित + ङस् गुण् + ल्युट्", "गणित", "गुण् + ल्युट्"),
                PipelineStage("गणित + ङस् रन्ध्र + ल्युट्", "गणित", "रन्ध्र + ल्युट्"),
            ),
            plan.stages,
        )
    }
}
