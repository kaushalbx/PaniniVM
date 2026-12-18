package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.1.84 एकः पूर्वपरयोः — in the following rules one substitute replaces both the earlier and the later sound. */
object EkahPurvaParayohAdhikaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.84",
    text = "एकः पूर्वपरयोः",
    hindiExplanation = "यहाँ से आगे पूर्व और पर दोनों के स्थान पर एक आदेश होता है।",
    type = SutraType.ADHIKARA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610084,
    role = SutraRole.Anuvrtti,
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.84 heading.")
}
