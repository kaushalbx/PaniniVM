package dev.panini.execution

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** What coverage counts as a program's sentences must be what an observer hears of when they run. */
class ProgramSentencesTest {
    private fun line(source: String, offset: Int) = source.take(offset).count { it == '\n' } + 1

    @Test fun `declarations are left out and each branch is counted`() {
        val source = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
                मान + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
            यदि अङ्क + सुँ सप्तन् + भ्यस् अधिक + सुँ असँ + लट् + तिप्
                तर्हि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप्
                अन्यथा एक + अम् मुद्र् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        assertEquals(listOf(3, 4, 5, 6, 7), ProgramSentences.of(source).map { line(source, it.start) })
    }

    @Test fun `every sentence the examples run is one that is counted`() {
        val root = generateSequence(File("").absoluteFile) { it.parentFile }.first { File(it, "examples").isDirectory }
        val programs = File(root, "examples/control_flow").listFiles { file -> file.extension == "pvm" }!!.sortedBy { it.name }
        var heard = 0
        val missed = programs.flatMap { file ->
            val source = file.readText()
            // A program that asks for input would wait for it.
            if ("ग्रह" in source && "ग्रह् + क्त्वा" !in source) return@flatMap emptyList()
            val counted = ProgramSentences.of(source)
            val vm = PaniniVM()
            val starts = linkedSetOf<Int>()
            var turns = 0
            val observer = object : ExecutionObserver {
                override fun beforeSentence(stop: SentenceStop) {
                    if (++turns > 3000) throw ProgramStopped()
                    if (stop.sourceFile == null || stop.sourceFile == file.name) starts += stop.span.start
                }
            }
            runCatching { vm.evalFile(file, sessionKey = "s", scope = vm.defaultScope.copy(observer = observer), persistSession = false) }
            heard += starts.size
            starts.filter { start -> counted.none { start in it.start until it.endExclusive } }.map { "${file.name}:${line(source, it)}" }
        }
        assertTrue(heard > 50, "$heard")
        assertEquals(emptyList(), missed)
    }
}
