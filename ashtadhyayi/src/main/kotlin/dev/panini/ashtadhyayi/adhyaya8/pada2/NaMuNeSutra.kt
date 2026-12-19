package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.3 न मु ने: the मु of 8.2.80 (अदस्) is not asiddha when ना is to replace it: अमुना.
 */
object NaMuNeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.3",
    text = "न मु ने",
    hindiExplanation = "अदस् के द् के स्थान पर आए मु (8.2.80) को ना आदेश करते समय असिद्ध नहीं माना जाता, जैसे अमुना।",
    type = SutraType.PARIBHASHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820003,
    role = SutraRole.Anuvrtti,
    action = SutraAction.PARIBHASHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.2.3 heading.")
}
