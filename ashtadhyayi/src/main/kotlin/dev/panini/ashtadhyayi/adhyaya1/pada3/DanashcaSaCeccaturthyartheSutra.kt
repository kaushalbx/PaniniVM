package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.core.Upasarga
import dev.panini.derivation.DerivationalEnvironment.CATURTHY_ARTHA

/** 1.3.55 दाणश्च सा चेच्चतुर्थ्यर्थे: दास्या संप्रयच्छते. The प्र between does not matter, as समः is a genitive here. */
object DanashcaSaCeccaturthyartheSutra : PadaSutra("1.3.55", "दाणश्च सा चेच्चतुर्थ्यर्थे",
    "चतुर्थी के अर्थ वाली तृतीया से युक्त सम्-पूर्वक दाण् से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.1079") && Upasarga.SAM in c.upasargas && c.says(CATURTHY_ARTHA) }
}
