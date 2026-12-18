package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAnyAffix
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.23 स्त्यः प्रपूर्वस्य: after प्र, स्त्यै takes samprasāraṇa before the niṣṭhā: प्रस्तीत, प्रस्तीम (8.2.54); then 6.1.108 and 6.4.2.
 */
object StyahPrapurvasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.23",
    text = "स्त्यः प्रपूर्वस्य",
    hindiExplanation = "प्र से परे स्त्यै धातु को निष्ठा परे रहते सम्प्रसारण होता है, जैसे प्रस्तीतः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610023,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    /** The root and the niṣṭhā after it (an इट् may stand between). */
    private fun nistha(state: DerivationState): DerivationTerm? {
        if (sutra in state.appliedSutras) return null
        val index = state.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = state.terms.getOrNull(index) ?: return null
        val affix = state.terms.drop(index + 1).firstOrNull { it.kind != TermKind.AGAMA } ?: return null
        return root.takeIf { affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) }
    }

    private fun site(state: DerivationState) = nistha(state)?.takeIf { root ->
        root.sourceDhatuId == "01.1059" && root.varnas.getOrNull(2) == dev.panini.shiksha.Vyanjana.YA &&
            state.terms.any { t -> t.upadesha == "प्र" && state.samjnas.any { it.targetId == t.id && it.samjna == Samjna.UPASARGA } }
    }

    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(site(context)).id, 2, listOf(Svara.I), sutra),
        "6.1.23 gives samprasāraṇa to स्त्यै after प्र before the niṣṭhā.")
}
