package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.3.75 ष्ठिवुक्लम्याचमां शिति: ष्ठीवति, क्लामति. */
object ShitiDirghaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.75",
    text = "ष्ठिवुक्लम्याचमां शिति",
    hindiExplanation = "ष्ठिव्, क्लम् और चम् को शित् परे दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730075,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    // क्लम् with शप् (3.1.70): क्लामति.
    // The vārttika आङि चम इति वक्तव्यम् lengthens चम् only after आङ् (आचामति; चमति).
    private val roots = listOf("ष्ठिव्", "ष्ठिवु", "क्लम्").map { it.toVarnas() }
    private val cam = listOf("चम्".toVarnas())
    private fun roots(context: DerivationState) = if (dev.panini.ashtadhyayi.adhyaya7.pada4.nearestUpasarga(context) == "आङ्") roots + cam else roots
    override fun matches(context: DerivationState) =
        context.rootBefore(roots(context), setOf("शप्", "श्यन्"))?.let { context.notYetApplied(it, sutra) } == true
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.rootBefore(roots(context), setOf("शप्", "श्यन्")))
        return DerivationChange(lengthen(context, root, sutra), "7.3.75 lengthens the vowel of the root before a śit vikaraṇa.")
    }
}
