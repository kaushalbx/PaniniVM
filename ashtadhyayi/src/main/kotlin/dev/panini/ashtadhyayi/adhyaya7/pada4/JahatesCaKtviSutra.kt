package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 7.4.43 जहातेश्च क्त्वि: ओँहाक् becomes हि before क्त्वा: हित्वा (anekāl, so the whole root, 1.1.55). */
object JahatesCaKtviSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.43",
    text = "जहातेश्च क्त्वि",
    hindiExplanation = "ओहाक् धातु को क्त्वा प्रत्यय परे हि आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740043,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val root = rootBeforeTiKit(context, setOf("ओँहाक्")) ?: return null
        val next = context.terms[context.terms.indexOf(root) + 1]
        return root.takeIf { next.upadesha == "क्त्वा" }
    }

    override fun matches(context: DerivationState) = "7.4.44" !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, listOf(Vyanjana.HA, Svara.I), mapOf(1 to root.varnas.lastIndex), sutra),
            "7.4.43 replaces ओहाक् with हि before क्त्वा.")
    }
}
