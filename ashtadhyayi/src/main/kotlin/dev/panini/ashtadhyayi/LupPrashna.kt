package dev.panini.ashtadhyayi

import dev.panini.core.Linga
import dev.panini.core.Vacana

/** A word whose affix went by लुप्: the gender and number of the word it was given to. [qualifier]: a word that describes it, not itself a name of a kind ([jati]). */
data class LupPrashna(val linga: Linga, val vacana: Vacana, val qualifier: Boolean = false, val jati: Boolean = false)

/** The gender and number of the word that is left (1.2.51, 1.2.52), or null where it has its own. */
object Yuktavat {
    data class Choice(val linga: Linga, val vacana: Vacana, val sutra: String)
    fun of(asked: LupPrashna): Choice? = listOf(dev.panini.ashtadhyayi.adhyaya1.pada2.LupiYuktavatSutra, dev.panini.ashtadhyayi.adhyaya1.pada2.VisheshananamCajatehSutra).firstOrNull { it.matches(asked) }
        ?.let { rule -> rule.apply(asked).let { Choice(it.first, it.second, rule.number) } }
}
