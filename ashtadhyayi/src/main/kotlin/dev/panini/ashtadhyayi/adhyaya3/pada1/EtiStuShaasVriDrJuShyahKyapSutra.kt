package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 3.1.109 एतिस्तुशास्वृदृजुषः क्यप्: इत्यः, स्तुत्यः, शिष्यः, वृत्यः, आदृत्यः, जुष्यः. वृ is वृञ्, not वृङ्: वार्या ऋत्विजः.
 *
 * Vārttika: `ShamsiDuhiGuhibhyoVaVartika`.
 */
object EtiStuShaasVriDrJuShyahKyapSutra : KrtAffixSutra(
    "3.1.109", "एतिस्तुशास्वृदृजुषः क्यप्",
    "इ, स्तु, शास्, वृ, दृ और जुष् से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = !it.nic && (it.root("स्तु", "शास्", "जुष्") || it.id in setOf("02.0040", "05.0008", "06.0147"))
}
