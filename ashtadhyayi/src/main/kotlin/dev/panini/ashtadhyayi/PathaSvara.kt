package dev.panini.ashtadhyayi

/** How a syllable is said in a sentence recited: the three accents, one tone (एकश्रुति), and the lower अनुदात्त and higher उदात्त of 1.2.35 and 1.2.40. */
enum class PathaSvara { UDATTA, ANUDATTA, SVARITA, EKASHRUTI, SANNATARA, UDATTATARA }

/** Where and as what a sentence is said. The speaker states it. */
enum class PathaSense { DURAT_SAMBUDDHI, YAJNAKARMAN, JAPA, NYUNKHA, SAMAN, CHANDAS, SUBRAHMANYA }

/** A sentence in संहिता: its [words] and the tone of each of their syllables. */
data class PathaVakya(val words: List<String>, val tones: List<List<PathaSvara>>, val senses: Set<PathaSense> = emptySet()) {
    init { require(words.size == tones.size) { "Each word has its tones." } }
    fun says(sense: PathaSense) = sense in senses
    internal fun map(change: (word: Int, at: Int, tone: PathaSvara, all: List<PathaSvara>) -> PathaSvara): PathaVakya {
        val all = tones.flatten(); var at = 0
        return copy(tones = tones.mapIndexed { word, own -> own.map { tone -> change(word, at, tone, all).also { at++ } } })
    }
    internal fun ekashruti() = map { _, _, _, _ -> PathaSvara.EKASHRUTI }
}

/** The tones of a sentence as it is recited, by 1.2.33–1.2.40. */
object VakyaPatha {
    data class Reading(val vakya: PathaVakya, val sutras: List<String>)

    /** Every way it may be said; what an optional rule gives comes first. */
    fun all(vakya: PathaVakya): List<Reading> {
        val rule = whole.firstOrNull { it.matches(vakya) }
        val given = rule?.let { Reading(it.apply(vakya), listOf(it.number)) }
        val plain = Reading(vakya, emptyList())
        val ways = when { given == null -> listOf(plain); rule.optional -> listOf(given, plain); else -> listOf(given) }
        return ways.map { way -> parts.fold(way) { done, part -> if (part.matches(done.vakya)) part.apply(done.vakya).let { if (it == done.vakya) done else Reading(it, done.sutras + part.number) } else done } }.distinctBy { it.vakya }
    }

    private val whole by lazy { listOf(dev.panini.ashtadhyayi.adhyaya1.pada2.NaSubrahmanyayamSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.EkashrutiDuratSambuddhauSutra,
        dev.panini.ashtadhyayi.adhyaya1.pada2.UccaistaramVaVashatkarahSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.YajnakarmanyajapaSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.VibhashaChandasiSutra) }
    private val parts by lazy { listOf(dev.panini.ashtadhyayi.adhyaya1.pada2.DevabrahmanorAnudattahSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.UdattasvaritaparasyaSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.SvaritatSamhitayamSutra) }
}
