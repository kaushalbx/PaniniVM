package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.39 कव्यध्वरपृतनस्यर्चि लोपः: in a ṛk कवि, अध्वर and पृतना lose their last vowel before क्यच्: कव्यन्तः, अध्वर्यन्तः, पृतन्यन्तः. */
object KavyadhvaraprtanasyarciLopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.39", text = "कव्यध्वरपृतनस्यर्चि लोपः",
    hindiExplanation = "ऋक् में कवि, अध्वर और पृतना के अन्त्य का क्यच् परे लोप होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740039,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.33", "7.4.35", "7.4.25", "8.2.7"),
), DerivationSutra {
    private val forms = mapOf("कवि" to "कव्",
        "अध्वर" to "अध्वर्",
        "पृतना" to "पृतन्")

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.RCI) && kyacStem(context, forms.keys) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(kyacStem(context, forms.keys)).let { context.replaceTermVarnaRange(it.id, 0, it.varnas.size, forms.getValue(it.upadesha).toVarnas(), emptyMap(), sutra) }, "7.4.39 drops the last vowel before क्यच्.")
}
