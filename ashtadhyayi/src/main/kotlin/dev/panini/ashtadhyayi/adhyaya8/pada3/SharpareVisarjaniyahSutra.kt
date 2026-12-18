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

object SharpareVisarjaniyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.35",
    text = "शर्परे विसर्जनीयः",
    hindiExplanation = "जिस खर् के तुरन्त बाद शर् हो, उसके पहले विसर्ग का विसर्गादेश होता है।",
    type = SutraType.APAVADA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830035,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    blocks = setOf("8.3.34", "8.3.36", "8.3.37"),
), DerivationSutra {
    override val advancesTripadiFrontier: Boolean = false
    private fun target(context: DerivationState): VisargaBoundary? = visargaBoundaries(context).firstOrNull { boundary ->
        !context.isBlockedAtBoundary("8.3.34", boundary.left.id, boundary.right.id) &&
            boundary.following.size == 2 &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.KHAR, boundary.following[0]) &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.SHAR, boundary.following[1])
    }
    override fun matches(context: DerivationState): Boolean = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, right) = requireNotNull(target(context))
        var protected = context
        for (rule in blocks) protected = protected.blockAtBoundary(rule, left.id, right.id, sutra)
        return DerivationChange(protected,
            "8.3.35 retains visarga before khar immediately followed by śar, preventing its alterations at this boundary.")
    }
}
