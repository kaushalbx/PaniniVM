package dev.panini.derivation

import java.io.DataInputStream
import java.io.File
import java.security.MessageDigest
import java.util.zip.ZipFile

/**
 * A digest of what some engines can run: their classes, every class those name, and so on, with the data beside them. A class can only run another that its
 * constant pool names, so a change outside that circle (the accent rules, the compounds, PVM) cannot change what the engines derive and does not change the digest.
 *
 * The registry names every sūtra. Three kinds of it are left out, unless an engine that uses them is in the circle: a taddhita sūtra that keeps the test of
 * [TaddhitaAffixSutra], which wants a sense that only a request for a taddhita states; a kṛt sūtra that keeps the test of [KrtAffixSutra], which wants the
 * words that only [KrtSenseEngine] puts beside the root; and a sūtra that forms compounds only.
 */
internal object EngineFingerprint {
    private const val TADDHITA = "dev/panini/ashtadhyayi/TaddhitaAffixSutra"
    private val registry = Regex("dev/panini/ashtadhyayi/(adhyaya\\d/pada\\d/Adhyaya\\dPada\\d|vartika/Vartikas)")
    private const val KRT = "dev/panini/ashtadhyayi/KrtAffixSutra"
    private val names = Regex("dev/panini/[\\w/$]+")

    private class Compiled(val bytes: ByteArray) {
        val texts = mutableListOf<String>()
        val parents = mutableListOf<String>()
        val named: List<String> by lazy { texts.flatMap { names.findAll(it).map { name -> name.value }.toList() }.distinct() }

        init {
            DataInputStream(bytes.inputStream()).use { input ->
                input.skipBytes(8)
                val size = input.readUnsignedShort(); val text = arrayOfNulls<String>(size); val classes = IntArray(size)
                var at = 1
                while (at < size) {
                    when (val tag = input.readUnsignedByte()) {
                        1 -> text[at] = input.readUTF().also(texts::add)
                        7 -> classes[at] = input.readUnsignedShort()
                        8, 16, 19, 20 -> input.skipBytes(2)
                        15 -> input.skipBytes(3)
                        3, 4, 9, 10, 11, 12, 17, 18 -> input.skipBytes(4)
                        5, 6 -> { input.skipBytes(8); at++ }
                        else -> error("Unknown constant $tag")
                    }
                    at++
                }
                input.skipBytes(4)
                parents += text[classes[input.readUnsignedShort()]].orEmpty()
                repeat(input.readUnsignedShort()) { parents += text[classes[input.readUnsignedShort()]].orEmpty() }
            }
        }
    }

    /** Of [engines], named as `dev/panini/derivation/KrdantaEngine`, on [classPath]; [own] are classes digested without following what they name. */
    fun of(classPath: List<File>, engines: List<String>, own: List<String> = emptyList()): String {
        val places = classPath.filter(File::exists).map { place -> place to files(place) }
        val compiled = HashMap<String, Compiled?>()
        fun find(name: String) = compiled.getOrPut(name) { places.firstNotNullOfOrNull { it.second["$name.class"] }?.let { Compiled(it()) } }
        var taddhitas = false; var krts = false; var compounds = false
        fun leftOut(name: String): Boolean {
            val found = find(name) ?: return false
            return !taddhitas && TADDHITA in found.parents && "matches" !in found.texts ||
                !krts && KRT in found.parents && "matches" !in found.texts ||
                !compounds && "dev/panini/sutra/SamasaSutra" in found.parents && "dev/panini/derivation/DerivationSutra" !in found.parents
        }
        fun circle(): Set<String> {
            val seen = sortedSetOf<String>(); val next = ArrayDeque(engines)
            while (next.isNotEmpty()) {
                val name = next.removeFirst()
                val found = find(name) ?: continue
                if (!seen.add(name)) continue
                next += if (registry.matches(name)) found.named.filterNot(::leftOut) + TADDHITA + KRT else found.named
            }
            return seen
        }
        var reached = circle()
        taddhitas = "dev/panini/derivation/TaddhitaEngine" in reached; compounds = "dev/panini/derivation/SamasaEngine" in reached
        krts = "dev/panini/derivation/KrtSenseEngine" in reached
        if (taddhitas || krts || compounds) reached = circle()

        val digest = MessageDigest.getInstance("SHA-256")
        for (name in reached + own) {
            digest.update(name.toByteArray())
            val found = find(name) ?: continue
            // The registry is a list of names, in the order the sūtras are asked.
            if (registry.matches(name)) digest.update(found.named.filterNot(::leftOut).joinToString().toByteArray()) else digest.update(found.bytes)
        }
        for ((_, files) in places) if (files.keys.any { it.removeSuffix(".class") in reached })
            for ((path, bytes) in files.toSortedMap()) if (!path.endsWith(".class") && !path.startsWith("META-INF")) { digest.update(path.toByteArray()); digest.update(bytes()) }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private fun files(place: File): Map<String, () -> ByteArray> =
        if (place.isDirectory) place.walkTopDown().filter { it.isFile }.associate { it.relativeTo(place).invariantSeparatorsPath to it::readBytes }
        else if (place.extension != "jar") emptyMap()
        else ZipFile(place).use { zip -> zip.entries().asSequence().filterNot { it.isDirectory }.map { it.name to zip.getInputStream(it).readBytes() }.toList() }
            .associate { (name, bytes) -> name to { bytes } }
}
