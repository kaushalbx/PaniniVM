package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Varnamala
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.127 इकोऽसवर्णे शाकल्यस्य ह्रस्वश्च — for Śākalya a pada-final ik before a dissimilar vowel
 * stays, shortened: चक्रि अत्र beside चक्र्यत्र, कुमारि अत्र beside कुमार्यत्र. It is an opinion, so the
 * ordinary yaṇ (6.1.77) stays the default and the hiatus is the alternative.
 */
object IkoSavarneShakalyasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.127",
    text = "इकोऽसवर्णे शाकल्यस्य ह्रस्वश्च",
    hindiExplanation = "शाकल्य के मत में पदान्त इक् को असवर्ण अच् परे प्रकृतिभाव और ह्रस्व होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610127,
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
        return left.takeIf { Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IK, last) && !Varnamala.areSavarna(last, first) }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(
        DerivationChange(state.shortenAndKeep(requireNotNull(target(state)), sutra),
            "6.1.127 keeps the pada-final ik before a dissimilar vowel, shortened (Śākalya)."),
        DerivationChange(state, "6.1.127 declined.", applied = false))
}
