package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.vartika.VartikaSetting
import java.io.File
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertEquals

/** What the sūtras give alone and what the vārttikas add. The setting is read once, when the grammar is loaded, so a second Java shows the other side. */
class SutrasOnlyTest {
    @Test fun `with the varttikas`() {
        assertEquals(expected.map { (asked, both, _) -> "$asked: $both" }, expected.map { (asked) -> "$asked: ${answer(asked)}" })
    }

    @Test fun `without them`() {
        val java = File(System.getProperty("java.home"), "bin/java").path
        val process = ProcessBuilder(java, "-XX:TieredStopAtLevel=1", "-D${VartikaSetting.PROPERTY}=off", "-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8", "-cp", System.getProperty("java.class.path"),
            "dev.panini.derivation.SutrasOnly").redirectErrorStream(true).start()
        val said = process.inputStream.bufferedReader().readLines()
        process.waitFor(2, TimeUnit.MINUTES)
        assertEquals(expected.map { (asked, _, alone) -> "$asked: $alone" }, said)
    }
}

internal val expected = listOf(
    Triple("vartikas", "true", "false"),
    // 5.2.120 and 5.2.122 name neither हिम nor हृदय.
    Triple("taddhita हिम+यप्", "हिम्य", ""),
    Triple("taddhita हृदय+चालु", "हृदयालु", ""),
    // 4.2.104 gives त्यप् to indeclinables; दूर has एत्य by a vārttika on it.
    Triple("taddhita दूर+एत्य", "दूरेत्य", ""),
    // The sūtras' own work is the same on both sides.
    Triple("taddhita गर्ग+यञ्", "गार्ग्य", "गार्ग्य"),
    // A vārttika on 3.3.108 adds ण्वुल् for the action itself, feminine: पाचिका.
    Triple("krt पच्+ण्वुल्", "पाचक पाचिका", "पाचक"),
)

internal fun answer(asked: String): String = when {
    asked == "vartikas" -> Ashtadhyayi.vartikas.isNotEmpty().toString()
    asked.startsWith("taddhita ") -> asked.removePrefix("taddhita ").split("+").let { (stem, affix) -> StatedAffixes.taddhita(stem, affix).map { it.stem }.distinct().sorted().joinToString(" ") }
    asked.startsWith("krt ") -> asked.removePrefix("krt ").split("+").let { (root, affix) -> StatedAffixes.krt(dev.panini.dhatupatha.DhatuPathaRegistration.allDhatus.first { it.sourceSurface == root }.id, affix).map { it.stem }.distinct().sorted().joinToString(" ") }
    else -> error(asked)
}

object SutrasOnly {
    @JvmStatic fun main(args: Array<String>) = expected.forEach { (asked) -> println("$asked: ${answer(asked)}") }
}
