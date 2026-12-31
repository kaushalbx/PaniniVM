package dev.panini.ashtadhyayi.vartika.adhyaya7.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada4.SaniMiMaGhuSutra
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.4.54: प्रतिरित्सति, he means to harm; आरिरात्सति otherwise. */
object RadhoHimsayamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.4.54:radho-himsayam", text = "सनि राधो हिंसायामच इस् वक्तव्यः",
    hindiExplanation = "हिंसा अर्थ वाले राध् के अच् को सन् परे इस् होता है और अभ्यास का लोप होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740054,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("7.4.54", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.4.54.htm")

    private fun root(state: DerivationState) = if (sutra in state.appliedSutras || DerivationalEnvironment.HIMSA !in state.effectiveContext.environments) null else SaniMiMaGhuSutra.rootBeforeSan(state, setOf("04.0077", "05.0018"))

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = SaniMiMaGhuSutra.isFor(context, requireNotNull(root(context)), sutra)
}
