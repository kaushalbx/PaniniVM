package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.72 त्यदादीनि सर्वैर्नित्यम्: त्यद् and the like always stay, whatever they are with, and of several the one named last in the gaṇa (vārttika): स च देवदत्तश्च तौ, स च यश्च यौ. The gender is the neuter if there is one, else the masculine. */
object TyadadiniSarvairNityamSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.72", "त्यदादीनि सर्वैर्नित्यम्",
    "त्यद् आदि सब के साथ नित्य शेष रहते हैं।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    /** In the order of the gaṇa (1.1.27). */
    private val tyadadi = listOf("त्यद्", "तद्", "यद्", "एतद्", "इदम्", "अदस्", "एक", "द्वि", "युष्मद्", "अस्मद्", "भवत्", "किम्")

    override fun matches(context: SahaVacana) = context.padas.any { it.stem in tyadadi } && context.padas.distinctBy { it.stem to it.linga }.size > 1

    override fun apply(context: SahaVacana) = Shesha(tyadadi.last { word -> context.padas.any { it.stem == word } }, listOf(Linga.NAPUMSAKA, Linga.PUMS, Linga.STRI).first { it in context.lingas })
}
