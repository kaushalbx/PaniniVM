package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 7.4.42 दधातेर्हिः: डुधाञ् becomes हि before a त-initial kit affix: हित, हित्वा (anekāl, so the whole root, 1.1.55). */
object DadhaterHihSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.42",
    text = "दधातेर्हिः",
    hindiExplanation = "डुधाञ् धातु को तकारादि कित् प्रत्यय परे हि आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740042,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val roots = setOf("डुधाञ्")

    override fun matches(context: DerivationState) = rootBeforeTiKit(context, roots) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(rootBeforeTiKit(context, roots))
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, listOf(Vyanjana.HA, Svara.I), mapOf(1 to root.varnas.lastIndex), sutra),
            "7.4.42 replaces डुधाञ् with हि before the त-initial kit affix.")
    }
}
