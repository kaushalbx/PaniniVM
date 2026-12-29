package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.114 ज्योत्स्नातमिस्राशृङ्गिणोर्जस्विन्नूर्जस्वलगोमिन्मलिनमलीमसाः: ज्योत्स्ना, तमिस्रा, शृङ्गिण, ऊर्जस्विन्, ऊर्जस्वल, गोमिन्, मलिन, मलीमस. */
object JyotsnatamisraSutra : TaddhitaAffixSutra(
    "5.2.114", "ज्योत्स्नातमिस्राशृङ्गिणोर्जस्विन्नूर्जस्वलगोमिन्मलिनमलीमसाः",
    "संज्ञा में ज्योत्स्ना, तमिस्रा, शृङ्गिण, ऊर्जस्विन्, ऊर्जस्वल, गोमिन्, मलिन और मलीमस निपातित हैं।",
    setOf(DerivationalMeaning.MATVARTHA_SAMJNA), listOf("न"),
) {
    override val hasAlternatives: Boolean get() = true

    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ज्योतिस्", "तमस्", "शृङ्ग", "ऊर्ज्", "ऊर्जस्", "गो", "मल")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = when (stem.surface) {
        "ज्योतिस्" -> listOf("ना"); "तमस्" -> listOf("रा"); "शृङ्ग" -> listOf("इनच्")
        "ऊर्ज्", "ऊर्जस्" -> listOf("विनिँ", "वलच्"); "गो" -> listOf("मिनिँ"); else -> listOf("इनच्", "ईमसच्")
    }

    /** ज्योतिष उपधालोपः, तमस उपधाया इकारः, and असुँक् after ऊर्ज्. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "ज्योतिस्" -> state.stemBecomes(stem, "ज्योत्स्"); "तमस्" -> state.stemBecomes(stem, "तमिस्"); "ऊर्ज्" -> state.stemBecomes(stem, "ऊर्जस्"); else -> state
    }
}
