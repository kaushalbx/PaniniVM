package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.BHASANA

/** 1.3.47 भासनोपसम्भाषाज्ञानयत्नविमत्युपमन्त्रणेषु वदः: वदते चार्वी लोकायते, कर्मकरानुपवदते, क्षेत्रे विवदन्ते. */
object BhasanopasambhashajnanayatnavimatyupamantraneshuVadahSutra : PadaSutra("1.3.47", "भासनोपसम्भाषाज्ञानयत्नविमत्युपमन्त्रणेषु वदः",
    "भासन, उपसम्भाषा, ज्ञान, यत्न, विमति और उपमन्त्रण में वद् से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.1164") && c.says(BHASANA) }
}
