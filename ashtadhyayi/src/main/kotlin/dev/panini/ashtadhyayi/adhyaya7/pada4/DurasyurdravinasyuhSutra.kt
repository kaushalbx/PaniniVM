package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.36 दुरस्युर्द्रविणस्युर्वृषण्यति रिषण्यति: in the Veda दुष्ट is दुरस्, द्रविण द्रविणस्, वृष वृषण् and रिष्ट रिषण् before क्यच्: दुरस्युः, द्रविणस्युः, वृषण्यति, रिषण्यति. */
object DurasyurdravinasyuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.36", text = "दुरस्युर्द्रविणस्युर्वृषण्यति रिषण्यति",
    hindiExplanation = "वेद में दुरस्यु, द्रविणस्यु, वृषण्यति और रिषण्यति निपातित हैं।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740036,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.33", "7.4.35", "7.4.25", "8.2.7"),
), DerivationSutra {
    private val forms = mapOf("दुष्ट" to "दुरस्",
        "द्रविण" to "द्रविणस्",
        "वृष" to "वृषण्",
        "रिष्ट" to "रिषण्")

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && kyacStem(context, forms.keys) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(kyacStem(context, forms.keys)).let { context.replaceTermVarnaRange(it.id, 0, it.varnas.size, forms.getValue(it.upadesha).toVarnas(), emptyMap(), sutra) }, "7.4.36 gives the Vedic stem before क्यच्.")
}
