package dev.panini

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Purusha
import dev.panini.core.TingAffix
import dev.panini.core.Vacana
import dev.panini.derivation.DerivationResult
import dev.panini.derivation.TingantaDerivationRequest
import dev.panini.derivation.TingantaEngine
import dev.panini.derivation.WordAccent
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha

/**
 * `--verb-table <dhātu>[,<dhātu>…] [lakāra|all] [--nic|--karmani] [--json]`: the whole paradigm of a root (or of its causative
 * with `--nic`, or its passive with `--karmani`), with every optional form, its accent, and the sūtras that changed its
 * sounds. The JSON is for a page that shows it ([docs/reference/verb-tables.md]); it names each sūtra once.
 */
internal object VerbTableCliCommand {
    private const val USAGE = "Usage: --verb-table भू [LAT|LIT|…|ASHIRLING|all] [--nic|--karmani] [--json]; a root may also be given by its number, 01.0001"

    /** Which paradigm: the root's own, its causative (णिच्, both padas by 1.3.74), or its passive (ātmanepada by 1.3.13). */
    private enum class Voice { SHUDDHA, NIC, KARMANI }

    private data class Form(val text: String, val accented: String?, val sutras: List<String>)
    private data class Cell(val purusha: Purusha, val vacana: Vacana, val forms: List<Form>)
    private data class Table(val lakara: String, val pada: PadaType, val cells: List<Cell>)
    private data class RootTables(val dhatu: Dhatu, val tables: List<Table>)

    private val lakaras: List<Pair<String, Pair<Lakara, Boolean>>> = listOf("लट्" to (Lakara.LAT to false), "लिट्" to (Lakara.LIT to false), "लुट्" to (Lakara.LUT to false),
        "लृट्" to (Lakara.LRT to false), "लोट्" to (Lakara.LOT to false), "लङ्" to (Lakara.LANG to false), "विधिलिङ्" to (Lakara.LING to false),
        "आशीर्लिङ्" to (Lakara.LING to true), "लुङ्" to (Lakara.LUNG to false), "लृङ्" to (Lakara.LRNG to false))

    fun run(args: List<String>): List<String> {
        val json = "--json" in args
        val voice = if ("--nic" in args) Voice.NIC else if ("--karmani" in args) Voice.KARMANI else Voice.SHUDDHA
        require(!("--nic" in args && "--karmani" in args)) { USAGE }
        val words = args.filterNot { it.startsWith("--") }
        val roots = (words.getOrNull(0) ?: error(USAGE)).split(",").map { find(it.trim()) }
        val asked = words.getOrNull(1) ?: "LAT"
        val chosen = when {
            asked.equals("all", ignoreCase = true) -> lakaras
            asked.equals("ASHIRLING", ignoreCase = true) -> lakaras.filter { it.second.second }
            else -> lakaras.filter { (name, value) -> name == asked || !value.second && value.first == CliArgumentParsers.lakaraOrNull(asked) }
        }.ifEmpty { error(USAGE) }
        val jobs = roots.flatMap { root -> chosen.flatMap { lakara -> padas(root, voice).map { Triple(root, lakara, it) } } }
        val tables = jobs.parallelStream().map { (root, lakara, pada) -> root to table(root, lakara.first, lakara.second.first, lakara.second.second, pada, voice) }.toList()
        val all = roots.map { root -> RootTables(root, tables.filter { it.first === root }.map { it.second }.filter { table -> table.cells.any { it.forms.isNotEmpty() } }) }
        return if (json) listOf(json(all)) else text(all)
    }

    private fun find(name: String): Dhatu = DhatuPatha.find(name)
        ?: DhatuPatha.all.filter { it.upadesha == name || it.derivationalSurface == name }.let(DhatuPatha::preferRoots).firstOrNull() ?: error("Unknown dhātu: $name")

    private fun padas(root: Dhatu, voice: Voice) = if (voice == Voice.NIC) listOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA)
        else if (voice == Voice.KARMANI) listOf(PadaType.ATMANEPADA) else when (root.pada) {
        PadaType.PARASMAIPADA -> listOf(PadaType.PARASMAIPADA)
        PadaType.ATMANEPADA -> listOf(PadaType.ATMANEPADA)
        else -> listOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA)
    }

    private fun table(root: Dhatu, name: String, lakara: Lakara, ashis: Boolean, pada: PadaType, voice: Voice): Table {
        val engine = TingantaEngine()
        val accent = WordAccent(engine)
        return Table(name, pada, TingAffix.entries.filter { it.pada == pada }.map { affix ->
            val request = TingantaDerivationRequest(root.id, affix.vacana, affix.purusha, lakara, pada = pada, gana = root.gana, ashis = ashis,
                sanadiPratyayas = if (voice == Voice.NIC) listOf("णिच्") else emptyList(),
                prayoga = if (voice == Voice.KARMANI) dev.panini.core.Prayoga.KARMANI else dev.panini.core.Prayoga.KARTARI)
            // A form the engine does not reach is left out of the table rather than shown wrong.
            val results = runCatching { engine.deriveAll(request) }.getOrDefault(emptyList())
            // With speech going on 8.2.39 gives द्; the pause form (8.4.56) is the one a table shows.
            val shown = results.filterNot { it.final.surface.endsWith("द्") && results.any { other -> other.final.surface == it.final.surface.dropLast(2) + "त्" } }
            Cell(affix.purusha, affix.vacana, shown.map { Form(it.final.surface, runCatching { accent.accented(it).first().marked() }.getOrNull(), soundSutras(it)) })
        })
    }

    /** The sūtras that changed the sounds of the word, in the order they applied. */
    private fun soundSutras(result: DerivationResult): List<String> =
        result.applications.filter { it.before.terms.map { term -> term.varnas } != it.after.terms.map { term -> term.varnas } }.map { it.sutra }.distinct()

    private val vacanas = listOf(Vacana.EKAVACANA, Vacana.DVIVACANA, Vacana.BAHUVACANA)

    private fun text(all: List<RootTables>): List<String> = all.flatMap { (root, tables) ->
        listOf("${root.upadesha} (${root.id}, ${root.artha})") + tables.flatMap { table ->
            listOf("", "${table.lakara}, ${if (table.pada == PadaType.PARASMAIPADA) "परस्मैपद" else "आत्मनेपद"}") + table.cells.groupBy { it.purusha }.map { (_, row) ->
                vacanas.joinToString(" | ") { vacana -> row.first { it.vacana == vacana }.forms.joinToString(", ") { it.accented ?: it.text }.ifEmpty { "—" } } }
        } + ""
    }

    private fun quoted(text: String) = "\"" + text.replace("\\", "\\\\").replace("\"", "\\\"") + "\""

    private fun json(all: List<RootTables>): String {
        val named = all.flatMap { it.tables }.flatMap { it.cells }.flatMap { it.forms }.flatMap { it.sutras }.distinct()
        val sutras = named.joinToString(",") { number -> quoted(number) + ":" + quoted(runCatching { Ashtadhyayi.registry.require(number).text }.getOrDefault("")) }
        val roots = all.joinToString(",") { (root, tables) ->
            "{\"id\":${quoted(root.id)},\"dhatu\":${quoted(root.upadesha)},\"meaning\":${quoted(root.artha)},\"english\":${quoted(root.arthaEnglish)},\"tables\":[" +
                tables.joinToString(",") { table ->
                    "{\"lakara\":${quoted(table.lakara)},\"pada\":${quoted(if (table.pada == PadaType.PARASMAIPADA) "परस्मैपद" else "आत्मनेपद")},\"cells\":[" +
                        table.cells.joinToString(",") { cell -> "[" + cell.forms.joinToString(",") { form ->
                            "{\"f\":${quoted(form.text)},\"a\":${form.accented?.let(::quoted) ?: "null"},\"s\":[${form.sutras.joinToString(",", transform = ::quoted)}]}" } + "]" } + "]}"
                } + "]}"
        }
        return "{\"sutras\":{$sutras},\"roots\":[$roots]}"
    }
}
