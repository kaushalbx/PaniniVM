package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.4 नित्यवीप्सयोः: for an action done over and over, and for each and every thing: पचतिपचति, भुक्त्वाभुक्त्वा, ग्रामोग्रामो रमणीयः (Kāśikā). */
object NityavipsayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.4",
    text = "नित्यवीप्सयोः",
    hindiExplanation = "नित्यता और वीप्सा में पूरे शब्द को द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810004,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.sense == DvirvacanaSense.NITYA || it.sense == DvirvacanaSense.VIPSA } == true

    override fun apply(context: DerivationState) = DerivationChange(context.doubled(sutra), "8.1.4: ${context.terms.single().surface} is said twice.")
}
