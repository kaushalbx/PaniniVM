package dev.panini.phitsutra

import dev.panini.core.Linga
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

internal val kavarga: Set<Varna> = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA)
internal val ik: Set<Varna> = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L, Svara.LL)
private val khay: Set<Varna> = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.CA, Vyanjana.CHA, Vyanjana.TTA, Vyanjana.TTHA, Vyanjana.TA, Vyanjana.THA, Vyanjana.PA, Vyanjana.PHA)
private val short: Set<Varna> = setOf(Svara.A, Svara.I, Svara.U, Svara.R, Svara.L)

/** A stem whose accent is asked. [lingas] are all the genders it has, so that one alone says it is always of that gender; [arthas] are what the speaker says of it. */
data class PhitWord(val text: String, val lingas: Set<Linga> = emptySet(), val arthas: Set<PhitArtha> = emptySet(), val chandas: Boolean = false) {
    val sounds: List<Varna> = text.toVarnas()

    /** The place of each vowel among the [sounds]. */
    val vowels: List<Int> = sounds.indices.filter { sounds[it] is Svara }.also { require(it.isNotEmpty()) { "$text has no vowel." } }
    val count: Int get() = vowels.size
    val last: Int get() = vowels.lastIndex
    val isStriVishaya: Boolean get() = lingas == setOf(Linga.STRI)
    val isNapVishaya: Boolean get() = lingas == setOf(Linga.NAPUMSAKA)
    val endsShort: Boolean get() = sounds.last() in short
    val beginsWithVrddhi: Boolean get() = vowel(0) in setOf(Svara.AA, Svara.AI, Svara.AU)

    fun vowel(i: Int): Varna = sounds[vowels[i]]
    fun before(i: Int): Varna? = sounds.getOrNull(vowels[i] - 1)
    fun after(i: Int): Varna? = sounds.getOrNull(vowels[i] + 1)
    fun at(i: Int) = PhitSvara(udatta = setOf(i))
    fun svaritaAt(i: Int) = PhitSvara(svarita = setOf(i))

    /** Long, or before two consonants, an anusvāra or a visarga (1.4.11, 1.4.12). */
    fun isGuru(i: Int): Boolean = vowel(i) !in short || after(i) is Ayogavaha || after(i) is Vyanjana && sounds.getOrNull(vowels[i] + 2) is Vyanjana

    /** In a word of more than two vowels, the heavy one right before the one or two light ones that end it (2.19). */
    val guruBeforeLaghu: Int? get() = vowels.indices.reversed().takeWhile { !isGuru(it) }.size.takeIf { count > 2 && it in 1..2 }?.let { last - it }?.takeIf { it >= 0 }
    val firstLaghu: Int? get() = vowels.indices.firstOrNull { !isGuru(it) }
    val uBeforeKhay: Int? get() = vowels.indices.firstOrNull { vowel(it) in setOf(Svara.U, Svara.UU) && after(it) in khay }

    /** ना before a final थ, with another vowel before it (3.14). */
    val naBeforeTha: Int? get() = (last - 1).takeIf { it >= 1 && text.endsWith("नाथ") && !isGuru(it - 1) }

    /** The word that is said twice in this one, or null. */
    val half: PhitWord? get() = text.take(text.length / 2).takeIf { it + it == text }?.let { copy(text = it, arthas = arthas - PhitArtha.DVIRUKTA) }
}
