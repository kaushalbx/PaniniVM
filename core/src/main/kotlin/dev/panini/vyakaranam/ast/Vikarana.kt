package dev.panini.vyakaranam.ast

import dev.panini.core.DhatuGana
import dev.panini.core.SanadiAffix

/** Source affix identity, not its post-it-lopa surface. Not every affix selects a gaṇa. */
enum class Vikarana(val upadesha: String, val gana: DhatuGana? = null) {
    SHAP("शप्", DhatuGana.BHVADI),
    SHYAN("श्यन्", DhatuGana.DIVADI),
    SHNU("श्नु", DhatuGana.SVADI),
    SHNAM("श्नम्", DhatuGana.RUDHADI),
    SHNA("श्ना", DhatuGana.KRYADI),
    U("उ", DhatuGana.TANADI),
    YAK("यक्"),
    SHA("शः", DhatuGana.TUDADI),
    SYA("स्य"),
    TAS("तास्"),
    CLI("च्लि"),
    SIC("सिच्"),
    ANG("अङ्"),
    CHANG("चङ्"),
    KSA("क्स"),
    ;

    companion object {
        fun fromUpadesha(text: String): Vikarana = entries.singleOrNull { it.upadesha == text }
            ?: error("Unsupported vikaraṇa upadeśa: '$text'.")
    }
}

/**
 * Gaṇa evidence about the original lexical root, not about a derived stem.
 * In a sārvadhātuka lakāra शप् attaches to a sanādi stem (3.1.32, 3.1.68) and
 * does not reclassify the original root.
 * This lookup constraint is not a complete affix-compatibility validator.
 */
fun TingantaPada.lexicalGanaConstraint(): DhatuGana? =
    if (vikarana == Vikarana.SHAP && dhatu.sanadiAffixes.isNotEmpty() &&
        lakara in setOf(dev.panini.core.Lakara.LAT, dev.panini.core.Lakara.LOT, dev.panini.core.Lakara.LANG, dev.panini.core.Lakara.LING)) null
    else vikarana?.gana

/**
 * Whether the written vikaraṇa cannot follow the written sanādi stem. By 3.1.32 सनाद्यन्ता धातवः such a stem is a new
 * root in no gaṇa, so before a sārvadhātuka ending it takes शप् (3.1.68), or यक् in the passive (3.1.67); the gaṇa
 * vikaraṇas belong to the bare root. In an active लुङ् a ṇyanta takes चङ् (3.1.48), the others सिच् (3.1.44).
 * A written one says nothing about the rest of the form.
 */
fun TingantaPada.hasContradictorySanadiVikarana(): Boolean {
    val written = vikarana ?: return false
    if (dhatu.sanadiAffixes.isEmpty()) return false
    return when (lakara) {
        dev.panini.core.Lakara.LAT, dev.panini.core.Lakara.LOT, dev.panini.core.Lakara.LANG, dev.panini.core.Lakara.LING ->
            written != Vikarana.SHAP && written != Vikarana.YAK
        dev.panini.core.Lakara.LUNG -> {
            val nyanta = dhatu.sanadiAffixes.last() == SanadiAffix.NIC
            // The ātmanepada may be passive, where 3.1.48 (कर्तरि) does not reach.
            val active = ting.affix?.pada == dev.panini.core.PadaType.PARASMAIPADA
            written != Vikarana.CLI && !(nyanta && written == Vikarana.CHANG) &&
                !(written == Vikarana.SIC && !(nyanta && active))
        }
        dev.panini.core.Lakara.LRT, dev.panini.core.Lakara.LRNG -> written != Vikarana.SYA
        dev.panini.core.Lakara.LUT -> written != Vikarana.TAS
        else -> false
    }
}
