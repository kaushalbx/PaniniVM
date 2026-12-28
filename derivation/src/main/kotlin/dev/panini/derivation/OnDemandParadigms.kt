package dev.panini.derivation

import dev.panini.core.SupAffix
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import java.text.Normalizer
import java.util.concurrent.ConcurrentHashMap

/**
 * Case forms of many stems, each paradigm derived only when a word that could belong to it is asked for. A lexicon that
 * derives every paradigm at once ([DerivedVisargaLexicon]) runs out of memory on the thousands of kṛt stems
 * ([KrdantaBhavaPratipadikas]); here only the stems are held, and a word brings in the few paradigms it may come from.
 *
 * A word is never split to guess its stem. The stems that begin as it does are candidates; each one's forms are then derived
 * forward, and the word is found only if one of them is that very word.
 */
class OnDemandParadigms(entries: Collection<PratipadikaEntry>, private val maxCached: Int = 512,
    /** More stems a word may come from, worked out for that word ([PrefixedKrdantas]). */
    private val more: (String) -> Collection<PratipadikaEntry> = { emptyList() }) {
    data class Form(val entry: PratipadikaEntry, val request: SubantaDerivationRequest, val derivation: DerivationResult)

    private val byHead: Map<String, List<PratipadikaEntry>> = entries.distinct().filter { it.linga.isNotEmpty() }.groupBy { head(it.text) }
    private val heads = byHead.keys.groupBy { it.length }.toSortedMap(reverseOrder())
    private val paradigms = ConcurrentHashMap<PratipadikaEntry, List<Pair<String, Form>>>()
    private val engines = ThreadLocal.withInitial { SubantaEngine() }

    /** How many paradigms have been derived and are held now. */
    val cached: Int get() = paradigms.size

    /** Every case form of a stem here that is written [surface]. */
    fun forms(surface: String): List<Form> {
        val word = normalized(surface)
        val held = heads.flatMap { (length, _) -> if (length > word.length) emptyList() else byHead[word.take(length)].orEmpty() }
        return (held + more(word).filter { it.linga.isNotEmpty() }).distinctBy { it.text to it.linga }.filter { word.length - head(it.text).length <= LONGEST_TAIL }.flatMap { entry -> paradigm(entry).filter { it.first == word }.map { it.second } }
    }

    private fun paradigm(entry: PratipadikaEntry): List<Pair<String, Form>> {
        paradigms[entry]?.let { return it }
        val forms = entry.linga.flatMap { linga ->
            SupAffix.entries.parallelStream().map { affix ->
                val engine = engines.get()
                val request = SubantaDerivationRequest(entry.text, affix.vibhakti, affix.vacana, linga, stemFormation = entry.stemFormation,
                    pratipadikaUpadesha = entry.upadesha,
                    // A participle in शतृ takes नुम् by its उक् (7.1.70): भवन्तः.
                    sourceSuffixUpadeshas = entry.madeWith.ifEmpty { setOfNotNull(entry.lingaPratyaya?.takeIf { it == dev.panini.core.KrtAffix.SHATR.upadesha }) },
                    sourceDhatuId = entry.madeFrom)
                // A cell the engine cannot derive is left out; the others stand.
                runCatching { engine.deriveAll(request) }.getOrDefault(emptyList()).map { normalized(it.final.surface) to Form(entry, request, it) }
            }.toList().flatten()
        }
        if (paradigms.size >= maxCached) paradigms.clear()
        paradigms[entry] = forms
        return forms
    }

    companion object {
        /** The longest stretch a case ending adds after what stays of the stem (-भ्याम्, -ानाम्). */
        internal const val LONGEST_TAIL = 7

        private fun normalized(text: String): String = Normalizer.normalize(text, Normalizer.Form.NFC)

        /** The stem without its last vowel sign or virāma, which case endings change: गति → गत, as in गत्या and गतेः. */
        internal fun head(stem: String): String = normalized(stem).let {
            if (it == "चतुर्") return@let "चत" // चत्वारः, चतुरः
            if (it.endsWith("त्") && it.length > 2) return@let it.dropLast(2) // भवन्तः, सन्तः
            if (it.endsWith("िस्") || it.endsWith("ुस्")) return@let it.dropLast(3) // हविषा, हवींषि
            if (it.endsWith("स्") && it.length > 3) return@let it.dropLast(2) // यशः, यशांसि
            // कर्मणा, राज्ञे, मन्त्री: the न् and the vowel before it change too.
            if (it.endsWith("न्") && it.length > 3) it.dropLast(2).let { rest -> if (rest.last() in 'ा'..'ौ') rest.dropLast(1) else rest } else if (it.last() in 'ा'..'्' || it.last() == 'ृ') it.dropLast(1) else it }
    }
}
