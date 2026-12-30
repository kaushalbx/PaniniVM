package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.PRALAMBHANA
import dev.panini.derivation.DerivationalEnvironment.SAMMANANA
import dev.panini.derivation.DerivationalEnvironment.SHALINIKARANA

/** 1.3.70 लियः सम्माननशालीनीकरणयोश्च: जटाभिरालापयते, श्येनो वर्तिकामुल्लापयते, कस्त्वामुल्लापयते. */
object LiyahSammananashalinikaranayoshcaSutra : PadaSutra("1.3.70", "लियः सम्माननशालीनीकरणयोश्च",
    "सम्मानन, शालीनीकरण और प्रलम्भन में ण्यन्त ली से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.causative("04.0034", "09.0036") && (c.says(SAMMANANA) || c.says(SHALINIKARANA) || c.says(PRALAMBHANA)) }
}
