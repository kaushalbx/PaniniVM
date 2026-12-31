package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.10 वा भावकरणयोः: पान meaning drinking or its instrument, optionally: क्षीरपाणम् / क्षीरपानम्.
 *
 * Vārttika: `GirinadyadinamVartika`.
 */
object VaBhavaKaranayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.10",
    text = "वा भावकरणयोः",
    hindiExplanation = "भाव और करण अर्थ में पूर्वपद से परे पान के नकार को विकल्प से णकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840010,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = memberNatvaSite(state, DerivationalEnvironment.BHAVA_KARANA) { _, right -> right.varnas.startsWithSounds(panVarnas) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(site(context)), sutra, "meaning drinking")
}
