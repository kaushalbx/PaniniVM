package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** The first न of [right] reached from the end of [left] through 8.4.2 intervenors only. */
private fun nasalAcross(leftTail: List<Varna>, right: DerivationTerm): Int? {
    val at = right.varnas.indexOfFirst { it == Vyanjana.NA }.takeIf { it >= 0 } ?: return null
    return at.takeIf { (leftTail + right.varnas.take(at)).all(UpasargadAsamasePiSutra::intervenes) }
}

/** 8.4.26 छन्दस्यृदवग्रहात् — in the Veda, after a pūrvapada ending in ऋ (where the avagraha falls), न becomes ण: नृमणाः, पितृयाणम्. */
object ChandasyRdavagrahatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.26",
    text = "छन्दस्यृदवग्रहात्",
    hindiExplanation = "वेद में ऋकारान्त अवग्रह (पूर्वपद) से परे न् को ण् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840026,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): Pair<String, Int>? {
        if (!state.isChandas || !state.context.has(DerivationalEnvironment.SAMASA_PURVAPADA)) return null
        return (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
            val left = state.terms[i]
            val right = state.terms[i + 1]
            if (left.varnas.lastOrNull() !in setOf(Svara.R, Svara.RR)) return@firstNotNullOfOrNull null
            nasalAcross(emptyList(), right)?.let { right.id to it }
        }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.NNA), sutra),
            "8.4.26: in the Veda, न after an ऋ-final pūrvapada becomes ण.")
    }
}
