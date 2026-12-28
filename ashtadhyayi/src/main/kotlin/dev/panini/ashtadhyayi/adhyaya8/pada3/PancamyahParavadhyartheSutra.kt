package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.Vibhakti
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.51 पञ्चम्याः परावध्यर्थे: in the Veda the visarga of an ablative becomes स् before परि meaning "above": दिवस्परि प्रथमं जज्ञे,
 * हिमवतस्परि; not where परि means "all round" (पृथिव्याः पर्योजः). The sense is stated by the speaker.
 */
object PancamyahParavadhyartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.51",
    text = "पञ्चम्याः परावध्यर्थे",
    hindiExplanation = "वेद में ऊपर अर्थ वाले परि के परे पञ्चमी के विसर्ग को सकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830051,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = kupuVisargaRules + setOf("8.3.49"),
), DerivationSutra {
    private val pari = "परि".toVarnas()

    private fun target(state: DerivationState) = if (!state.context.has(DerivationalEnvironment.ADHYARTHA)) null
        else state.vedicVisarga { (left, right, _) -> left.standsIn(Vibhakti.PANCHAMI) && right.varnas == pari }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = context.vedicSatva(requireNotNull(target(context)), sutra)
}
