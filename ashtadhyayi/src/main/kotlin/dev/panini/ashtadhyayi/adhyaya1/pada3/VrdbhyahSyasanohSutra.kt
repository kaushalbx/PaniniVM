package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.Lakara
import dev.panini.core.PadaType

/** 1.3.92 वृद्भ्यः स्यसनोः: वर्त्स्यति, वर्तिष्यते; विवृत्सति, विवर्तिषते. */
object VrdbhyahSyasanohSutra : PadaSutra("1.3.92", "वृद्भ्यः स्यसनोः",
    "वृतादि से स्य और सन् परे विकल्प से परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA), optional = true) {
    /** वृतु, वृधु, शृधु, स्यन्दू, कृपू. */
    private val vrtadi = (862..866).map { "01.0$it" }.toSet()

    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.dhatu.id in vrtadi && (c.sanadi == listOf("सन्") || c.sanadi.isEmpty() && (c.lakara == Lakara.LRT || c.lakara == Lakara.LRNG)) }
}
