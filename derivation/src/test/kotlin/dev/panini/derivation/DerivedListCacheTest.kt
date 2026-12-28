package dev.panini.derivation

import java.io.File
import kotlin.io.path.createTempDirectory
import kotlin.test.*

class DerivedListCacheTest {
    private val folder: File = createTempDirectory("derived-list").toFile()
    private var derived = 0

    @AfterTest fun clean() { folder.deleteRecursively() }

    private fun list(fingerprint: String) = DerivedListCache.lines(folder, "words", fingerprint, { it }, { it }) { derived++; listOf("कृत", "भवत्") }

    @Test fun `a list is derived once and read after that`() {
        assertEquals(listOf("कृत", "भवत्"), list("a")); assertEquals(listOf("कृत", "भवत्"), list("a")); assertEquals(1, derived)
    }

    @Test fun `a changed engine derives it again`() { list("a"); list("b"); assertEquals(2, derived) }

    @Test fun `a file cut short is not used`() {
        list("a"); File(folder, "words.tsv").let { it.writeText(it.readText().substringBeforeLast("\n").substringBeforeLast("\n")) }
        assertEquals(2, list("a").size); assertEquals(2, derived)
    }

    @Test fun `the fingerprint follows the classes`() {
        val classes = File(folder, "build/classes").apply { mkdirs() }; val file = File(classes, "A.class").apply { writeText("1") }
        val before = DerivedListCache.fingerprint(listOf(classes)); file.writeText("2")
        assertNotEquals(before, DerivedListCache.fingerprint(listOf(classes)))
    }

    @Test fun `a participle keeps all its facts`() {
        val lists = PrefixedKrdantas()
        for (entry in lists.participles()) assertEquals(entry, PrefixedKrdantas.decodeEntry(PrefixedKrdantas.encodeEntry(entry)))
    }
}
