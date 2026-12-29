package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.93 इन्द्रियमिन्द्रलिङ्गमिन्द्रदृष्टमिन्द्रसृष्टमिन्द्रजुष्टमिन्द्रदत्तमिति वा: इन्द्रिय. */
object IndriyamSutra : TaddhitaAffixSutra(
    "5.2.93", "इन्द्रियमिन्द्रलिङ्गमिन्द्रदृष्टमिन्द्रसृष्टमिन्द्रजुष्टमिन्द्रदत्तमिति वा",
    "इन्द्र से उसका चिह्न, उसका देखा, बनाया, सेवित या दिया हुआ, इन अर्थों में इन्द्रिय निपातित है।",
    setOf(DerivationalMeaning.INDRIYA), listOf("घच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("इन्द्र")
}
