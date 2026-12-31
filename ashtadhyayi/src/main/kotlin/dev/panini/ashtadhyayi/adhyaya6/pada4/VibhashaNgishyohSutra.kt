package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.136 विभाषा ङिश्योः: before ङि and शी the अ of a stem in अन् is optionally dropped: राज्ञि, राजनि; साम्नी, सामनी. 6.4.134 drops it before the other vowel endings.
 */
object VibhashaNgishyohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.136",
    text = "विभाषा ङिश्योः",
    hindiExplanation = "ङि और शी परे अन् के अकार का विकल्प से लोप होता है: राज्ञि, राजनि।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640136,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun stem(state: DerivationState): DerivationTerm? {
        val affix = state.terms.lastOrNull() ?: return null
        if (sutra in state.appliedSutras || affix.id != "sup-ngi" && affix.upadesha != "शी" || affix.varnas.firstOrNull() !is Svara) return null
        return state.terms.getOrNull(state.terms.size - 2)?.takeIf { it.upadesha !in SvayuvamaghonamAtaddhiteSutra.stems && it.varnas.takeLast(2) == listOf(Svara.A, Vyanjana.NA) && !AllopoAnahSutra.afterClusterInVaOrMa(it) }
    }

    override fun matches(context: DerivationState) = stem(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = requireNotNull(stem(state))
        return listOf(DerivationChange(state.deleteTermVarnas(stem.id, stem.varnas.lastIndex - 1, 1, sutra).copy(stage = DerivationStage.PADA_FORMED), "6.4.136 drops the अ of अन् before ${state.terms.last().upadesha}."),
            DerivationChange(state, "6.4.136 declined.", applied = false))
    }
}
