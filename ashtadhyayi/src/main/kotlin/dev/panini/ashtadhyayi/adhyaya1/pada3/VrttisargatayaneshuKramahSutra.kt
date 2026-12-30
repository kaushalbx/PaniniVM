package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.VRTTI_SARGA_TAYANA

/** 1.3.38 वृत्तिसर्गतायनेषु क्रमः: ऋक्ष्वस्य क्रमते बुद्धिः. With an upasarga 1.3.39 keeps it to उप and परा. */
object VrttisargatayaneshuKramahSutra : PadaSutra("1.3.38", "वृत्तिसर्गतायनेषु क्रमः",
    "वृत्ति, सर्ग और तायन में क्रम् से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.0545") && c.upasargas.isEmpty() && c.says(VRTTI_SARGA_TAYANA) }
}
