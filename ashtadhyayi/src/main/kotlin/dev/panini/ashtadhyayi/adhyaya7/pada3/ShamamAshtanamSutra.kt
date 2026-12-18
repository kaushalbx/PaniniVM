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

/** 7.3.74: शमामष्टानां दीर्घः श्यनि. शाम्यति, क्लाम्यति, माद्यति. */
object ShamamAshtanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.74",
    text = "शमामष्टानां दीर्घः श्यनि",
    hindiExplanation = "शम् आदि आठ धातुओं को श्यन् परे दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730074,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = listOf("शम्", "तम्", "दम्", "श्रम्", "भ्रम्", "क्षम्", "क्लम्", "मद्").map { it.toVarnas() }
    override fun matches(context: DerivationState) =
        context.rootBefore(roots, setOf("श्यन्"))?.let { context.notYetApplied(it, sutra) } == true
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.rootBefore(roots, setOf("श्यन्")))
        return DerivationChange(lengthen(context, root, sutra), "7.3.74 lengthens the vowel of the root before श्यन्.")
    }
}
