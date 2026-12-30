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
 * 6.1.24 द्रवमूर्तिस्पर्शयोः श्यः: श्यै takes samprasāraṇa before the niṣṭhā when a liquid set solid or the feel of cold is meant: शीनं घृतम्, शीतम्.
 */
object DravamurtisparshayohShyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.24",
    text = "द्रवमूर्तिस्पर्शयोः श्यः",
    hindiExplanation = "जमे हुए द्रव या ठंडे स्पर्श के अर्थ में श्यै धातु को निष्ठा परे रहते सम्प्रसारण होता है, जैसे शीनं घृतम्, शीतं जलम्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610024,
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
        root.sourceDhatuId == "01.1118" && !VibhashaAbhyavapurvasyaSutra.governs(state) && root.varnas.getOrNull(1) == dev.panini.shiksha.Vyanjana.YA &&
            (DerivationalEnvironment.DRAVAMURTI in state.context.environments || DerivationalEnvironment.SPARSHA in state.context.environments)
    }

    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(site(context)).id, 1, listOf(Svara.I), sutra),
        "6.1.24 gives samprasāraṇa to श्यै before the niṣṭhā.")
}
