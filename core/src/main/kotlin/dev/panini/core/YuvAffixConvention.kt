package dev.panini.core

/** Lexical convention in Kāśikā/Nyāsa on 7.1.1: these affixes have a
 * conventionally nasalized yaṇ. This is not inferred from a rendered yu/vu.
 * Other affixes can supply explicit nasalization in their raw upadeśa.
 */
enum class YuvAffixConvention(val upadeshas: Set<String>) {
    YU(setOf("ल्यु", "ल्युट्", "युच्", "ख्युन्", "ट्युट्", "ट्युल्", "ञ्युट्", "ण्युट्")),
    VU(setOf("ण्वुल्", "ण्वुच्", "वुन्", "वुच्", "वुञ्", "ड्वुन्", "ष्वुन्", "वुक्"));

    companion object {
        fun fromUpadesha(upadesha: String): YuvAffixConvention? =
            entries.singleOrNull { upadesha in it.upadeshas }
    }
}
