package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.79 वा नपुंसकस्य: a neuter in शतृ after a doubled root takes नुम् by option before a सर्वनामस्थान: ददति, ददन्ति; जाग्रति, जाग्रन्ति. 7.1.72 leaves such a stem to it.
 */
object VaNapumsakasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.79",
    text = "वा नपुंसकस्य",
    hindiExplanation = "अभ्यस्त के बाद शतृ वाले नपुंसक अङ्ग को सर्वनामस्थान परे विकल्प से नुम् होता है: ददति, ददन्ति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 1,
    optional = true,
    kramaValue = 710079,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun stem(state: DerivationState) = state.terms.getOrNull(state.terms.size - 2)?.takeIf {
        sutra !in state.appliedSutras && state.terms.last().upadesha == "शि" && NabhyastacChatuhSutra.forbids(it) }

    override fun matches(context: DerivationState) = stem(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = requireNotNull(stem(state))
        return listOf(DerivationChange(state.insertTermVarnas(stem.id, stem.varnas.indexOfLast { it is Svara } + 1, listOf(Vyanjana.NA), sutra).copy(stage = DerivationStage.ANGAKARYA), "7.1.79 adds नुम् to the neuter in शतृ."),
            DerivationChange(state, "7.1.79 declined.", applied = false))
    }
}
