package dev.panini.ashtadhyayi.vartika.adhyaya2.pada2

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 2.2.34: युधिष्ठिरार्जुनौ. */
object BhraturJyayasahVartika : SamasaVidhiSutra(
    "vartika:2.2.34:bhratur-jyayasah", "भ्रातुश्च ज्यायसः पूर्वनिपातो वक्तव्यः",
    "बड़े भाई का नाम पहले आता है।",
    setOf(SamasaType.DVANDVA), priority = 60,
) {
    /** Who is the elder is known of the brothers the Kāśikā names only. */
    private val brothers = listOf(listOf("युधिष्ठिर", "भीम", "अर्जुन", "नकुल", "सहदेव"), listOf("युधिष्ठिर", "भीमसेन", "अर्जुन", "नकुल", "सहदेव"))

    fun ordered(context: SamasaRuleContext): List<SamasaPada>? = if (context.samasaType != SamasaType.DVANDVA) null else
        brothers.firstOrNull { all -> context.padas.all { it.upadesha in all } }?.let { all -> context.padas.sortedBy { all.indexOf(it.upadesha) } }

    override fun applies(context: SamasaRuleContext) = ordered(context) != null
}
