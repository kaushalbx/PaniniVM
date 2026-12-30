package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.159 लिङ् च: भुञ्जीयेतीच्छति, अधीयीयेतीच्छति. */
object LingCaSamanakartrkaSutra : LakaraSutra(
    "3.3.159", "लिङ् च",
    "समान कर्ता वाली इच्छार्थक धातु के योग में लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.beside(LakaraUpapada.ICCHARTHA_SAMANAKARTRKA)
}
