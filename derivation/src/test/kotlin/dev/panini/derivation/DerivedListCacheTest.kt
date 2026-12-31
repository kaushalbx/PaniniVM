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

    /** The class files of the real engine, with [changed] altered; its sūtras are compiled as they are. */
    private fun fingerprint(changed: String? = null): String {
        val own = System.getProperty("java.class.path").split(File.pathSeparator).map(::File).filter { "/build/" in it.invariantSeparatorsPath && "test" !in it.invariantSeparatorsPath.split('/') }
        val front = changed?.let { name ->
            val bytes = requireNotNull(javaClass.classLoader.getResourceAsStream("$name.class")).readBytes()
            val copy = File(folder, "front").apply { deleteRecursively(); mkdirs() }
            // One more byte at the end stands for any change inside the class.
            File(copy, "$name.class").apply { parentFile.mkdirs(); writeBytes(bytes + 0) }
            copy
        }
        return EngineFingerprint.of(listOfNotNull(front) + own, listOf("dev/panini/derivation/KrdantaEngine"))
    }

    @Test fun `the fingerprint follows what the engine can use`() {
        val before = fingerprint(); val sutras = "dev/panini/ashtadhyayi"
        assertEquals(before, fingerprint())
        for (used in listOf("$sutras/adhyaya7/pada2/YoAciSutra", "$sutras/TaddhitaAffixSutra", "$sutras/KrtAffixSutra", "$sutras/adhyaya3/pada2/KarmanyAnSutra", "dev/panini/shiksha/Svara", "dev/panini/dhatupatha/DhatuPatha",
            "$sutras/adhyaya4/pada3/SayamciramprahnePrageSutra")) assertNotEquals(before, fingerprint(used), used)
        for (apart in listOf("$sutras/adhyaya4/pada3/KoshadDhanSutra", "$sutras/vartika/adhyaya3/pada1/KelimaraUpasankhyanamVartika", "$sutras/vartika/adhyaya5/pada4/VerGrahVartika", "dev/panini/derivation/KrtSenseEngine", "dev/panini/derivation/SamasaEngine", "dev/panini/derivation/SentenceAccent", "$sutras/adhyaya1/pada2/GostriyorUpasarjanasyaSutra"))
            assertEquals(before, fingerprint(apart), apart)
    }

    // After a change to the engine the lists are derived again here, which takes minutes beside the rest of the suite.
    @org.junit.jupiter.api.Timeout(15, unit = java.util.concurrent.TimeUnit.MINUTES)
    @Test fun `a participle keeps all its facts`() {
        val lists = PrefixedKrdantas()
        for (entry in lists.participles()) assertEquals(entry, PrefixedKrdantas.decodeEntry(PrefixedKrdantas.encodeEntry(entry)))
    }
}
