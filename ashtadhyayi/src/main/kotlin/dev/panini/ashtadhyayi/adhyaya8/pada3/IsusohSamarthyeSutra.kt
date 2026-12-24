package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/**
 * 8.3.44 इसुसोः सामर्थ्ये — the visarga of a word in the affix इस् or उस् optionally becomes ष् before ku/pu when the two words are
 * construed together: सर्पिष्करोति beside सर्पिः करोति, यजुष्करोति beside यजुः करोति. That the word is made with इसि or उसि, and
 * the connection, are stated by the speaker (तिष्ठतु सर्पिः, पिब त्वमुदकम् has none). In a compound 8.3.45 comes instead.
 */
object IsusohSamarthyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.44", text = "इसुसोः सामर्थ्ये",
    hindiExplanation = "सामर्थ्य होने पर इस्-उस् प्रत्ययान्त के विसर्ग को कवर्ग-पवर्ग परे विकल्प से षकार होता है।",
    type = SutraType.ANYATARASYAM, chapter = 8, pada = 3, optional = true, kramaValue = 830044,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI, priority = SutraPriority.APAVADA, blocks = setOf("8.3.34", "8.3.37"),
), DerivationSutra {
    private fun target(state: DerivationState) =
        if (DerivationalEnvironment.SAMARTHYA !in state.context.environments || state.isPurvapadaBoundary()) null
        else state.ownSVisargaBeforeKupu()?.takeIf { word -> state.samjnas.any { it.targetId == word.id && it.samjna in setOf(Samjna.ISI, Samjna.USI) } }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val left = requireNotNull(target(state))
        return listOf(DerivationChange(state.replaceTermVarna(left.id, left.varnas.lastIndex, listOf(Vyanjana.SSA), sutra),
            "8.3.44 optionally replaces the visarga of ${left.surface} with ष् before ku/pu."),
            DerivationChange(state, "8.3.44 declined.", applied = false))
    }
}
