package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.37 अश्वाघस्यात्: in the Veda अश्व and अघ end in आ before क्यच्: अश्वायति, अघायुः. */
object AshvaghasyatSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.37", text = "अश्वाघस्यात्",
    hindiExplanation = "वेद में अश्व और अघ के अन्त्य को क्यच् परे आ होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740037,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.33", "7.4.35", "7.4.25", "8.2.7"),
), DerivationSutra {
    private val forms = mapOf("अश्व" to "अश्वा",
        "अघ" to "अघा")

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && kyacStem(context, forms.keys) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(kyacStem(context, forms.keys)).let { context.replaceTermVarnaRange(it.id, 0, it.varnas.size, forms.getValue(it.upadesha).toVarnas(), emptyMap(), sutra) }, "7.4.37 puts आ for the last अ before क्यच्.")
}
