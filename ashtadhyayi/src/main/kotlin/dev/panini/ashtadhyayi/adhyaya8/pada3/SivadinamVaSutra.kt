package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.71 सिवादीनां वाड्व्यवायेऽपि: after परि, नि, वि the स् of सिव्, सह्, सुट्, स्तु, स्वञ्ज् (named after सित in 8.3.70)
 * becomes ष् across अट् only optionally (पर्यषहत, पर्यसहत).
 */
object SivadinamVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.71",
    text = "सिवादीनां वाड्व्यवायेऽपि",
    hindiExplanation = "परि, नि, वि से परे सिव् आदि के सकार को अट् के व्यवधान में विकल्प से षकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830071,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override val hasAlternatives = true

    private fun target(state: DerivationState): Pair<String, Int>? =
        state.rootInitialSaIndex(sivadi, onlyAfter = pariNiVi, throughAt = true)
            .let { it ?: sut(state) }
            ?.takeIf { (id, index) -> index == 1 && "8.3.71" !in state.terms.single { it.id == id }.establishedBySutras }

    /** The सुट् of 6.1.136 after अट्: पर्यष्करोत्, पर्यस्करोत्. */
    private fun sut(state: DerivationState): Pair<String, Int>? =
        if ("6.1.136" !in state.appliedSutras) null
        else state.terms.zipWithNext().firstOrNull { (prefix, verb) -> prefix.upadesha == "परि" &&
            verb.varnas.take(3) == listOf(dev.panini.shiksha.Svara.A, Vyanjana.SA, Vyanjana.KA) }?.let { it.second.id to 1 }

    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (id, index) = requireNotNull(target(state))
        return listOf(
            DerivationChange(state.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
                "8.3.71: across अट् the स् becomes ष् (one option)."),
            DerivationChange(state.retainTermVarna(id, index, Vyanjana.SA, sutra),
                "8.3.71: across अट् the स् stays (the other option)."),
        )
    }
}
