package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 7.4.40 द्यतिस्यतिमास्थाम् इत् ति किति: दो, षो, मा and स्था take इ for their final (1.1.52) before a त-initial kit
 * affix: दित, सित, मित, स्थित, स्थित्वा. मा covers every मा root (मा, माङ्, मेङ्).
 */
object DyatiSyatiMasthamItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.40",
    text = "द्यतिस्यतिमास्थाम् इत् ति किति",
    hindiExplanation = "दो, षो, मा और स्था के अन्त्य को तकारादि कित् प्रत्यय परे इकार आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740040,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val roots = setOf("दो", "षो", "मा", "माङ्", "मेङ्", "ष्ठा")

    override fun matches(context: DerivationState) = rootBeforeTiKit(context, roots) != null &&
        context.terms.none { it.id == "krt" && it.createdBySutra == "3.3.97" } // साति is taught there without the इ (Kāśikā)

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(rootBeforeTiKit(context, roots))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.I), sutra),
            "7.4.40 replaces the final आ with इ before the त-initial kit affix.")
    }
}
