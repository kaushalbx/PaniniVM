package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.NamadhatuSutra
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationalMeaning
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas

/**
 * 3.1.13 लोहितादिडाज्भ्यः क्यष्: लोहितायति, लोहितायते; पटपटायति. By 1.3.90 the verb takes either pada.
 *
 * लोहितडाज्भ्यः क्यष्वचनं भृशादिष्वितराणि (vārttika): of the words read in the gaṇa only लोहित has क्यष्, and the rest go with 3.1.12; those not read there,
 * वर्मन्, निद्रा, करुणा, कृपा, have it.
 */
object LohitadidajbhyahKyashSutra : NamadhatuSutra(
    "3.1.13", "लोहितादिडाज्भ्यः क्यष्",
    "भवति के अर्थ में लोहितादि और डाच्-अन्त शब्दों से क्यष् प्रत्यय होता है।",
    DerivationalMeaning.BHAVA, "क्यष्",
) {
    private val words = setOf("लोहित", "वर्मन्", "निद्रा", "करुणा", "कृपा")

    override fun takes(stem: String, context: DerivationState) = stem in words || endsInDac(stem)

    override fun pada(stem: String) = dev.panini.core.PadaType.UBHAYAPADA

    /** A sound said twice with डाच् (5.4.57): पटपटा. */
    private fun endsInDac(stem: String) = stem.toVarnas().let { it.size % 2 == 0 && it.last() == Svara.AA && it.take(it.size / 2 - 1) == it.subList(it.size / 2, it.size - 1) && it[it.size / 2 - 1] == Svara.A }
}
