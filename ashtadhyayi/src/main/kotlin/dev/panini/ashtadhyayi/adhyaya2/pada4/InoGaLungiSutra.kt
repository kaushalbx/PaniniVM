package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.45 इणो गा लुङि: इण् is replaced by गा before लुङ्: अगात्, अगायि. The vārttika इण्वदिक इति वक्तव्यम् adds इक्
 * (अध्यगात्).
 */
object InoGaLungiSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.45",
    text = "इणो गा लुङि",
    hindiExplanation = "लुङ् परे रहते इण् को गा आदेश होता है: अगात्।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240045,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0040", "02.0042")
        ?.takeIf { sutra !in context.appliedSutras && context.meansLung }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWithForm(root, "गा", ItStatus.ANIT, sutra), "2.4.45 replaces the root ${root.surface}.")
    }
}
