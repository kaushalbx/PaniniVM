package dev.panini.phitsutra

/** The vowels of a word, from 0, that are udātta and those that are svarita; the rest are anudātta. */
data class PhitSvara(val udatta: Set<Int> = emptySet(), val svarita: Set<Int> = emptySet())

/** A Phiṭsūtra: a rule on the accent of a stem that is not worked out from a root and an affix. Its [number] is the pāda and the sūtra in it. */
abstract class PhitSutra(val number: String, val text: String, val hindiExplanation: String) {
    val pada: Int = number.substringBefore('.').toInt()
    val source: String get() = "$SOURCE$number"

    /** Where the rule stands when several apply to one word; the highest is taken. */
    internal val rank: Int get() = number.substringAfter('.').toInt() + 100 * when {
        number == "1.1" -> 0
        pada == 1 -> 4
        pada == 4 -> 5
        else -> pada
    }

    /** The accents this rule allows [word], by turns; empty where it does not speak of it. A heading speaks of none. */
    open fun accents(word: PhitWord): List<PhitSvara> = emptyList()

    /** The numbers of the rules it keeps from [word]. */
    open fun bars(word: PhitWord): Set<String> = emptySet()

    companion object {
        const val SOURCE = "phit:"
    }
}
