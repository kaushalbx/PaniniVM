package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

object HaliLopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.113",
    text = "हलि लोपः",
    hindiExplanation = "हलादि तृतीयादि विभक्ति परे होने पर ककाररहित इदम् के इद् भाग का लोप होता है।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720113,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    blocks = setOf("7.2.112", "7.3.102", "7.3.103"),
    dependencies = setOf("6.4.1"),
), DerivationSutra {
    override fun matches(context: DerivationState) =
        idamObliquePair(context)?.second?.varnas?.firstOrNull() is Vyanjana
    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(idamObliquePair(context))
        return DerivationChange(context.deleteTermVarnas(stem.id, 0, 2, sutra)
            .copy(stage = DerivationStage.ANGAKARYA),
            "7.2.113 deletes the complete retained id portion before a consonant-initial oblique suffix.")
    }
}
