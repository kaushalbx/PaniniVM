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

/** 8.3.77 वेः स्कभ्नातेर्नित्यम् — after वि, the स् of स्कभ् (स्कभिँ) always becomes ष्: विष्कभ्नाति. */
object VehSkabhnatehSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.77",
    text = "वेः स्कभ्नातेर्नित्यम्",
    hindiExplanation = "वि से परे स्कभ् धातु के सकार को नित्य षकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830077,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val roots = setOf("स्कभिँ", "स्कन्भुँ")
    override fun matches(context: DerivationState) = context.rootInitialSa(roots, onlyAfter = setOf("वि")) != null
    override fun apply(context: DerivationState): DerivationChange {
        val id = requireNotNull(context.rootInitialSa(roots, onlyAfter = setOf("वि")))
        return DerivationChange(context.replaceTermVarna(id, 0, listOf(Vyanjana.SSA), sutra),
            "8.3.77: the स् of स्कभ् becomes ष् after वि.")
    }
}
