package dev.panini.sankhya

import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

data class CanonicalNumeralStemSuggestion(
    val offset: Int,
    val surface: String,
    val canonical: String,
)

/**
 * Finds inflected numeral surfaces used as segmented prātipadikas before `+`: a number is written by its upadeśa, पञ्चन् + शस्. नव is not one of them, since
 * it is a stem of its own, "new".
 */
object CanonicalNumeralStem {
    private val replacements = linkedMapOf(
        "पञ्च" to "पञ्चन्",
        "षट्" to "षष्",
        "सप्त" to "सप्तन्",
        "अष्ट" to "अष्टन्",
        "दश" to "दशन्",
    )
    private val candidate = Regex("(?<![\\p{L}\\p{M}])(${replacements.keys.joinToString("|")})(?=\\s*\\+)")

    /** The upadeśa of a numeral written as it sounds: पञ्चन् for पञ्च. */
    fun upadesha(surface: String): String? = replacements[surface]

    fun suggestions(source: String): List<CanonicalNumeralStemSuggestion> = buildList {
        var lineStart = 0
        source.lineSequence().forEach { line ->
            val code = line.substringBefore('#')
            candidate.findAll(code).forEach { match ->
                val surface = match.value
                add(
                    CanonicalNumeralStemSuggestion(
                        offset = lineStart + match.range.first,
                        surface = surface,
                        canonical = replacements.getValue(surface),
                    ),
                )
            }
            lineStart += line.length + 1
        }
    }
}

/**
 * The numerals 1.1.24 (ष्णान्ता षट्) names, told by their ending: a numeral that ends in ष् or न्. A stem that arrives without the
 * designation सङ्ख्या is a numeral if it is a given one, or a unit compounded with दशन्.
 */
object ShatNumeralIdentity {
    private val finals = setOf(Vyanjana.SSA, Vyanjana.NA)
    private val given = PrimitiveSankhya.entries.map { it.pratipadikaVarnas }.filter(::endsAsShat).toSet() + setOf("षट्".toVarnas())
    private val units = PrimitiveSankhya.entries.filter { it.value in 1L..9L }.map { it.pratipadikaVarnas }
    private val dashan = PrimitiveSankhya.DASHAN.pratipadikaVarnas

    fun endsAsShat(varnas: List<Varna>): Boolean = varnas.lastOrNull() in finals

    fun contains(varnas: List<Varna>): Boolean = varnas in given || isUnitWithDashan(varnas)

    private fun isUnitWithDashan(varnas: List<Varna>): Boolean {
        if (varnas.size <= dashan.size || varnas.takeLast(dashan.size - 1) != dashan.drop(1)) return false
        val unit = varnas.dropLast(dashan.size)
        return when (varnas[unit.size]) {
            // The rules of 6.3 change only the end of the unit: एका, द्वा, त्रयो, अष्टा.
            Vyanjana.DA -> units.any { given -> given.take(2) == unit.take(2) }
            // The ड of दशन् stands only after षष्, whose end is then उ (vārttika on 6.3.109).
            Vyanjana.DDA -> unit == listOf(Vyanjana.SSA, Svara.O)
            else -> false
        }
    }
}
