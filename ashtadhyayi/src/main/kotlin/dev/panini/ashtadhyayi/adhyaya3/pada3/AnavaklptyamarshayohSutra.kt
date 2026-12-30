package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.145 अनवक्लृप्त्यमर्षयोरकिंवृत्तेऽपि: नावकल्पयामि तत्रभवान् वृषलं याजयेत्, याजयिष्यति; न मर्षयामि. */
object AnavaklptyamarshayohSutra : LakaraSutra(
    "3.3.145", "अनवक्लृप्त्यमर्षयोरकिंवृत्तेऽपि",
    "असम्भावना और अक्षमा में लिङ् और लृट् होते हैं।",
    setOf(Lakara.LING, Lakara.LRT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.ANAVAKLPTI)
}
