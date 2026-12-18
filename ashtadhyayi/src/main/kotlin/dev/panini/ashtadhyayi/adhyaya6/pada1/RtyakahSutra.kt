package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.128 ऋत्यकः — a pada-final ak before ऋ optionally stays, shortened (वा, Śākalya, from 6.1.127):
 * ब्रह्म ऋषिः beside ब्रह्मर्षिः. The guṇa of 6.1.87 stays the default.
 */
object RtyakahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.128",
    text = "ऋत्यकः",
    hindiExplanation = "ह्रस्व ऋकार परे होने पर पदान्त अक् को विकल्प से प्रकृतिभाव और ह्रस्व होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610128,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
    blocks = vowelSandhis,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false
    private fun target(state: DerivationState): DerivationTerm? {
        val (left, last, first) = state.vowelBoundary() ?: return null
        return left.takeIf { Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AK, last) && first == Svara.R }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(
        DerivationChange(state.shortenAndKeep(requireNotNull(target(state)), sutra),
            "6.1.128 keeps the pada-final ak before ऋ, shortened."),
        DerivationChange(state, "6.1.128 declined.", applied = false))
}
