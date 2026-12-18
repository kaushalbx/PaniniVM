package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.1.85 अन्तादिवच्च — the single substitute counts as the end of the first and the start of the second. */
object AntadivaccaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.85",
    text = "अन्तादिवच्च",
    hindiExplanation = "एकादेश पूर्व के अन्त और पर के आदि के समान माना जाता है।",
    type = SutraType.ATIDESHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610085,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.85 atideśa.")
}
