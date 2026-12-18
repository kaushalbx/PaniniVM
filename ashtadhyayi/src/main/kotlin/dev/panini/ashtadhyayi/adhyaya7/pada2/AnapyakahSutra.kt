package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

object AnapyakahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.112",
    text = "अनाप्यकः",
    hindiExplanation = "ककाररहित इदम् के इद् भाग को तृतीयादि विभक्ति परे होने पर अन् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720112,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1"),
    blocks = setOf("7.3.102", "7.3.103"),
), DerivationSutra {
    override fun matches(context: DerivationState) = idamObliquePair(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(idamObliquePair(context))
        return DerivationChange(context.replaceTermVarnaRange(stem.id, 0, 2,
            listOf(Svara.A, Vyanjana.NA), mapOf(0 to 0), sutra)
            .copy(stage = DerivationStage.ANGAKARYA),
            "7.2.112 replaces the retained id portion with an before an oblique case suffix.")
    }
}
