package dev.panini

import java.io.File
import kotlin.io.path.createTempDirectory
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** `--test` passes a program whose भवेत् checks hold and names the first one that does not. */
class ProgramTestsTest {
    private val place = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n"

    @Test fun `checks that hold pass and one that does not fails`() {
        val dir = createTempDirectory("pvm-test").toFile()
        File(dir, "good.pvm").writeText(place + "अङ्क + सुँ पञ्चन् + भिस् सम + सुँ भू + लिङ् + तिप् ।\n")
        File(dir, "bad.pvm").writeText(place + "अङ्क + सुँ षष् + भिस् सम + सुँ भू + लिङ् + तिप् ।\n")
        val lines = ProgramTests.run(listOf(dir.path))
        assertTrue(lines.any { it.startsWith("✓") && "good.pvm: 1 check(s) held" in it }, "$lines")
        assertTrue(lines.any { it.startsWith(ProgramTests.FAILED_MARK) && "bad.pvm" in it && "षष्" in it }, "$lines")
        assertEquals("1 of 2 program(s) passed.", lines.last())
        val out = java.io.ByteArrayOutputStream()
        assertEquals(1, CliApplication(java.io.PrintStream(out)).run(arrayOf("--test", dir.path)))
        dir.deleteRecursively()
    }
}
