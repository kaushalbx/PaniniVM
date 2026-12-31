package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.pratyahara.Pratyahara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType
/** Vārttika: `KharpareShariVisargaLopaVartika`. */
object VaShariSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.36",
    text = "वा शरि",
    hindiExplanation = "शर् परे होने पर विसर्ग का विकल्प से विसर्गादेश होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = true,
    kramaValue = 830036,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    blocks = setOf("8.3.34"),
), DerivationSutra {
    override val advancesTripadiFrontier: Boolean = false
    private fun target(context: DerivationState): VisargaBoundary? = visargaBoundaries(context).firstOrNull { boundary ->
        !context.isBlockedAtBoundary("8.3.34", boundary.left.id, boundary.right.id) &&
            !context.isBlockedAtBoundary(sutra, boundary.left.id, boundary.right.id) &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.SHAR, boundary.following.first())
    }
    override fun matches(context: DerivationState): Boolean = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, right) = requireNotNull(target(context))
        return DerivationChange(context.blockAtBoundary("8.3.34", left.id, right.id, sutra),
            "8.3.36 optionally retains visarga before śar; declining it leaves the 8.3.34 s-substitution branch.")
    }
}
