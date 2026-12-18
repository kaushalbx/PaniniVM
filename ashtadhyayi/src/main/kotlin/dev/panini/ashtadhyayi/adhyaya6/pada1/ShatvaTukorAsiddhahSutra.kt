package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.1.86 षत्वतुकोरसिद्धः — for ṣatva and तुक्, the ekādeśa is treated as not having taken place. */
object ShatvaTukorAsiddhahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.86",
    text = "षत्वतुकोरसिद्धः",
    hindiExplanation = "षत्व और तुक् के विषय में एकादेश असिद्ध होता है।",
    type = SutraType.PARIBHASHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610086,
    role = SutraRole.Paribhasha(),
    action = SutraAction.PARIBHASHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.86 paribhāṣā.")
}
