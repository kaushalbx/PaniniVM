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

/** 7.3.76 क्रमः परस्मैपदेषु: क्रामति, क्रामन्; but क्रमते, आक्रमते आदित्यः, क्रममाण. */
object KramahParasmaipadeshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.76",
    text = "क्रमः परस्मैपदेषु",
    hindiExplanation = "परस्मैपद में शित् परे क्रम् को दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730076,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = listOf("क्रम्").map { it.toVarnas() }
    override fun matches(context: DerivationState) =
        context.effectiveContext.rupa.pada != dev.panini.core.PadaType.ATMANEPADA && context.allEffectiveTerms.none { it.upadesha == "शानच्" } &&
        context.rootBefore(roots, setOf("शप्", "श्यन्"))?.let { context.notYetApplied(it, sutra) } == true
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.rootBefore(roots, setOf("शप्", "श्यन्")))
        return DerivationChange(lengthen(context, root, sutra), "7.3.76 lengthens the vowel of क्रम् in the parasmaipada before a śit vikaraṇa.")
    }
}
