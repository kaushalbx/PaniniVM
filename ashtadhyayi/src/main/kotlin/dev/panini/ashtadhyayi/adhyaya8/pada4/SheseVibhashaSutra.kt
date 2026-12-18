package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.dhatupatha.Dhatu
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.18 शेषे विभाषाऽकखादावषान्त उपदेशे — before other roots, optionally, unless the root begins
 * with क/ख or ends in ष् in upadeśa: प्रणिपचति / प्रनिपचति, but only प्रनिकरोति, प्रनिपिनष्टि.
 * Declined by default, so stated forms stay.
 */
object SheseVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.18",
    text = "शेषे विभाषाऽकखादावषान्त उपदेशे",
    hindiExplanation = "शेष धातुओं में, जो उपदेश में कवर्ग-ख आदि वाले या षान्त न हों, नि के न् को विकल्प से ण् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840018,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    // The root shorn of its anubandhas: डुकृञ् begins with क, पिषॢँ ends in ष्; डुपचँष्'s ष् is an it.
    private fun eligible(root: Dhatu) = root.upadesha !in NER_GADA_ROOTS &&
        !root.sourceSurface.startsWith("क") && !root.sourceSurface.startsWith("ख") && !root.sourceSurface.endsWith("ष्")

    override val appliesByDefault = false
    override fun matches(context: DerivationState) = context.niTarget(::eligible) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val id = requireNotNull(state.niTarget(::eligible))
        return listOf(DerivationChange(state.replaceTermVarna(id, 0, listOf(Vyanjana.NNA), sutra),
            "8.4.18: the न of नि optionally becomes ण."), DerivationChange(state, "8.4.18 declined.", applied = false))
    }
}
