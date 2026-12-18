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
 * 8.3.63 प्राक्सितादड्व्यवायेऽपि: the ṣatva of 8.3.65–8.3.70 up to सित reaches the स् across the अट् augment (Kāśikā:
 * अभ्यषुणोत्, पर्यषुणोत्, न्यषुणोत्). So 8.3.65 (न्यषिञ्चत्), 8.3.66 (न्यषीदत्, not after प्रति) and सेव् of 8.3.70
 * (पर्यषेवत). The roots 8.3.70 names after सित take 8.3.71 instead.
 */
object PrakSitadAdvyavayeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.63",
    text = "प्राक्सितादड्व्यवायेऽपि",
    hindiExplanation = "सित शब्द से पहले कहे गए षत्व अट् के व्यवधान में भी होते हैं।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830063,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): Pair<String, Int>? = listOfNotNull(
        state.rootInitialSaIndex(UpasargatSunotiSutra.roots - sivadi, throughAt = true),
        state.rootInitialSaIndex(UpasargatSunotiSutra.roots intersect sivadi, excluding = pariNiVi, throughAt = true),
        state.rootInitialSaIndex(setOf("षदॢँ"), excluding = setOf("प्रति"), throughAt = true),
        state.rootInitialSaIndex(setOf("षेवृँ"), onlyAfter = pariNiVi, throughAt = true),
    ).firstOrNull { it.second == 1 }

    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
            "8.3.63: the root's स् becomes ष् across the अट् augment.")
    }
}
