package dev.panini.ashtadhyayi

import dev.panini.core.Linga
import dev.panini.core.Vacana

/** Whether a patronymic names a grandson and so on (गोत्र, the old teachers' वृद्ध) or a युवन्. */
enum class Vamsha { GOTRA, YUVAN }

/**
 * A word said together with others. [base] is what the words have in common: गार्ग्य and गार्गी are both of गर्ग, ब्राह्मण and ब्राह्मणी of ब्राह्मण. [pums] is the masculine of
 * a feminine, where 1.2.66 asks for it. [count]: how many it names.
 */
data class SahaPada(val stem: String, val linga: Linga, val base: String = stem, val vamsha: Vamsha? = null, val pums: String = stem, val count: Int = 1,
    /** The affix that made the stem, such as टाप्; never read from its आ. */
    val affix: String? = null)

/** What is meant by the words together: a herd of village animals, their young, and that they are of the one-hoofed kind. */
enum class SahaSense { GRAMYA_PASHU_SANGHA, TARUNA, EKASHAPHA }

data class SahaVacana(val padas: List<SahaPada>, val senses: Set<SahaSense> = emptySet()) {
    init { require(padas.size > 1) { "एकशेष is of words said together." } }
    val count = padas.sumOf { it.count }
    val sameBase = padas.map { it.base }.distinct().size == 1
    val lingas = padas.map { it.linga }.toSet()
}

/** The word that stays: its stem and gender. [ekavat]: it may be in the singular too (1.2.69). */
data class Shesha(val stem: String, val linga: Linga, val ekavat: Boolean = false, val affix: String? = null)

/** Which word stays when several are said together, by 1.2.64–1.2.73. */
object EkasheshaNirnaya {
    /** [optional]: they may also make a dvandva (मातापितरौ). */
    data class Choice(val shesha: Shesha, val vacanas: List<Vacana>, val sutra: String, val optional: Boolean)

    /** Null where the words make a dvandva (2.2.29). */
    fun of(said: SahaVacana): Choice? = rules.firstOrNull { it.matches(said) }?.let { rule ->
        val shesha = rule.apply(said)
        Choice(shesha, listOf(VacanaNirnaya.of(said.count)) + listOf(Vacana.EKAVACANA).filter { shesha.ekavat }, rule.number, rule.optional)
    }

    private val rules by lazy { with(dev.panini.ashtadhyayi.adhyaya1.pada2.EkasheshaSutras) { order } }
}
