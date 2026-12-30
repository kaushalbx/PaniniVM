package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.133 पूर्वैः कृतमिनयौ च: पूर्विण, पूर्व्य, पूर्वीण. */
object PurvaihKrtaminayauSutra : TaddhitaAffixSutra(
    "4.4.133", "पूर्वैः कृतमिनयौ च",
    "पूर्व से सूत्र के अर्थ में इन और य और ख होता है।",
    setOf(DerivationalMeaning.PURVAIH_KRTA), listOf("इन", "य", "ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्व") && state.says(DerivationalEnvironment.CHANDAS)
}
