package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.9 दयतेर्दिगि लिटि: before लिट् देङ् is replaced by दिगि, and then is not doubled: अवदिग्ये, अवदिग्याते, अवदिग्यिरे (Kāśikā).
 */
object DayaterDigiLitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.9",
    text = "दयतेर्दिगि लिटि",
    hindiExplanation = "लिट् परे रहते देङ् को दिगि आदेश होता है और द्वित्व नहीं होता: अवदिग्ये।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740009,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("01.1117")?.takeIf { sutra !in context.appliedSutras && context.meansLit }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceRootWithForm(requireNotNull(root(context)), "दिगि", ItStatus.ANIT, sutra), "7.4.9 replaces दे with दिगि.")
}
