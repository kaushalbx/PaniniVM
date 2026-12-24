package dev.panini.compiler

import dev.panini.execution.Documents
import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.io.path.createTempDirectory
import kotlin.io.path.readText
import kotlin.test.Test
import kotlin.test.assertEquals

/** A kośa written into a document and read back (§8.2, item 29 of the enhancement plan), in both backends. */
class KoshaDocumentTest {
    private val source = """
        दशन् + शस् कोश + ङस् राम + ङि स्था + णिच् + लोट् + सिप् ततः पञ्चन् + शस् फल + ङस् सीता + ङि स्था + णिच् + लोट् + सिप् ।
        फल + अम् दत्त-लेख + ङि लिखँ + लोट् + सिप् ।
        दत्त-लेख + अम् पठँ + लोट् + सिप् ।
        फल + सुँ कोश + क्यङ् + लोट् + त ।
        फल + अम् नव-सूची + ङि स्था + णिच् + लोट् + सिप् ।
        नव-सूची + सुँ सङ्ख्या + साति भू + लोट् + तिप् ।
        नव-सूची + ङसिँ राम + ङि मूल्य + अम् ग्रहँ + लोट् + सिप् ।
    """.trimIndent() + "\n"

    private fun <T> inFolder(run: () -> T): Pair<T, String> {
        val folder = createTempDirectory("kosha")
        return Documents.within(folder.toFile()) { run() } to folder.resolve("दत्त.txt").readText().trim().replace("\r\n", "\n")
    }

    @Test fun `a kosha goes to a document and comes back`() {
        val (interpreted, text) = inFolder { PaniniVM().evalScript(source).last() }
        assertEquals("दश", (interpreted as? ExecutionResult.Success)?.value, interpreted.toString())
        assertEquals("राम: दशन्\nसीता: पञ्चन्", text)
        @Suppress("UNCHECKED_CAST")
        val (compiled, compiledText) = inFolder {
            (BytecodeCompiler.compileAndLoad(source, "KoshaDocument").getMethod("execute").invoke(null) as Map<String, SanskritValue>).getValue("LastResult")
        }
        assertEquals("दश", compiled.toDisplayText())
        assertEquals(text, compiledText)
    }
}
