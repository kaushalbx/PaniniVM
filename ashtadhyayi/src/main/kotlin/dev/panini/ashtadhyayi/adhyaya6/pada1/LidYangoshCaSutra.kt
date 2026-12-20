package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.29 लिड्यङोश्च: before लिट् and यङ् प्याय् (6.1.28) is replaced by पी: आपिप्ये, आपेपीयते. The पी comes first and is then
 * doubled (Kāśikā).
 */
object LidYangoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.29",
    text = "लिड्यङोश्च",
    hindiExplanation = "लिट् और यङ् परे रहते प्याय् को पी आदेश होता है: आपिप्ये, आपेपीयते।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610029,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("01.0561")
        ?.takeIf { sutra !in context.appliedSutras && (context.meansLit || context.meansYang) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceRootWithForm(requireNotNull(root(context)), "पी", ItStatus.SET, sutra), "6.1.29 replaces प्याय् with पी.")
}
