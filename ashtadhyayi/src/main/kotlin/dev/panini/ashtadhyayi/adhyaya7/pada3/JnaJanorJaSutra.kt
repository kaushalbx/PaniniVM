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

/** 7.3.79: ज्ञाजनोर्जा. जानाति, जायते. */
object JnaJanorJaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.79",
    text = "ज्ञाजनोर्जा",
    hindiExplanation = "ज्ञा और जन् को शित् परे जा आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730079,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = listOf("ज्ञा", "जन्").map { it.toVarnas() }
    private val ja = "जा".toVarnas()
    override fun matches(context: DerivationState) =
        context.rootBefore(roots, setOf("श्ना", "श्यन्"))?.let { context.notYetApplied(it, sutra) } == true
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.rootBefore(roots, setOf("श्ना", "श्यन्")))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, ja, emptyMap(), sutra),
            "7.3.79 replaces the root by जा before a śit vikaraṇa.")
    }
}
