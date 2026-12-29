package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.85 श्राद्धमनेन भुक्तमिनिठनौ: श्राद्धिन्, श्राद्धिक. */
object ShraddhamAnenaBhuktamSutra : TaddhitaAffixSutra(
    "5.2.85", "श्राद्धमनेन भुक्तमिनिठनौ",
    "श्राद्ध से, इसने खाया इस अर्थ में, इनि और ठन् होते हैं।",
    setOf(DerivationalMeaning.ANENA), listOf("इनिँ", "ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("श्राद्ध")
}
