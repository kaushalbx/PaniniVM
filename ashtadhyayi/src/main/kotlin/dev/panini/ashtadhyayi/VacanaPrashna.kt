package dev.panini.ashtadhyayi

import dev.panini.core.Purusha
import dev.panini.core.Vacana

/** What is meant by a noun whose number 1.2.58–1.2.63 teach. */
enum class VacanaSense { JATI, NAKSHATRA, CHANDAS, SAVISHESHANA }

/** How many things [stem] names, and what is meant by it. */
data class VacanaPrashna(val stem: String, val count: Int, val senses: Set<VacanaSense> = emptySet()) {
    init { require(count > 0) { "A noun names one thing or more." } }
    fun says(sense: VacanaSense) = sense in senses
}

/** The numbers a noun may have for a count, by 1.4.21, 1.4.22 and 1.2.58–1.2.63; the usual one first. */
object VacanaNirnaya {
    data class Choice(val vacana: Vacana, val sutra: String)

    fun of(count: Int): Vacana = of(VacanaPrashna("", count)).first().vacana

    fun of(asked: VacanaPrashna): List<Choice> {
        val special = special.filter { it.matches(asked) }
        special.firstOrNull { !it.optional }?.let { return listOf(Choice(it.apply(asked), it.number)) }
        return (general.filter { it.matches(asked) } + special).map { Choice(it.apply(asked), it.number) }.distinctBy { it.vacana }
    }

    private val general by lazy { listOf(dev.panini.ashtadhyayi.adhyaya1.pada4.BahushuBahuvacanamSutra, dev.panini.ashtadhyayi.adhyaya1.pada4.DvyekayorDvivacanaikavacaneSutra) }
    private val special by lazy { listOf(dev.panini.ashtadhyayi.adhyaya1.pada2.JatyakhyayamSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.AsmadoDvayoshCaSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.PhalguniproshthapadanamSutra,
        dev.panini.ashtadhyayi.adhyaya1.pada2.ChandasiPunarvasvorEkavacanamSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.VishakhayoshCaSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.TishyapunarvasvohSutra) }
}

/** The nouns a verb agrees with, named by their stems. [jest]: said in fun, with मन्. */
data class PurushaPrashna(val upapadas: Set<String>, val jest: Boolean = false)

/** The person of a verb, by 1.4.105–1.4.108. */
object PurushaNirnaya {
    data class Choice(val purusha: Purusha, val sutra: String)
    /** Where both युष्मद् and अस्मद् are meant the later rule holds (1.4.2): अहं च त्वं च पचावः. */
    fun of(asked: PurushaPrashna): Choice = rules.first { it.matches(asked) }.let { Choice(it.apply(asked), it.number) }
    private val rules by lazy { listOf(dev.panini.ashtadhyayi.adhyaya1.pada4.PrahaseCaManyopapadeSutra, dev.panini.ashtadhyayi.adhyaya1.pada4.AsmadyuttamahSutra,
        dev.panini.ashtadhyayi.adhyaya1.pada4.YushmadyupapadeSutra, dev.panini.ashtadhyayi.adhyaya1.pada4.ShesheprathamahSutra) }
}
