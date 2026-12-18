package dev.panini.ashtadhyayi.adhyaya6.pada4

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
 * 6.4.60 निष्ठायामण्यदर्थे: क्षि (क्षये) lengthens before a niṣṭhā not in a ण्यत् sense (भाव, कर्म): क्षीणः, क्षीणवान्; but क्षितम् in bhāva.
 */
object NishthayamAnyadartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.60",
    text = "निष्ठायामण्यदर्थे",
    hindiExplanation = "ण्यत् के अर्थ (भाव, कर्म) को छोड़कर, निष्ठा परे रहते क्षि धातु को दीर्घ होता है, जैसे क्षीणवान्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640060,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun site(state: DerivationState): DerivationTerm? {
        if (sutra in state.appliedSutras) return null
        val index = state.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = state.terms.getOrNull(index) ?: return null
        val affix = state.terms.drop(index + 1).firstOrNull { it.kind != TermKind.AGAMA } ?: return null
        // क्तवतु is always kartari, never in a ण्यत् sense (भाव, कर्म); a क्त is left until its sense is stated.
        return root.takeIf { it.sourceDhatuId == "01.0269" && it.varnas.last() == Svara.I && affix.matchesAnyAffix(KrtAffix.KTAVATU) }
    }

    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        requireNotNull(site(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.II), sutra) },
        "6.4.60 lengthens the vowel of क्षि before the niṣṭhā.")
}
