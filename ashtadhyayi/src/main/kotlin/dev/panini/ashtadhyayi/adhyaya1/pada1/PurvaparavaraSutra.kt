package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.34 पूर्वपरावरदक्षिणोत्तरापराधराणि व्यवस्थायामसंज्ञायाम्: पूर्व and its six fellows, of a place in a row and not as names, may before जस् be none: पूर्वे, पूर्वाः. */
object PurvaparavaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.34", text = "पूर्वपरावरदक्षिणोत्तरापराधराणि व्यवस्थायामसंज्ञायाम्",
    hindiExplanation = "व्यवस्था में पूर्व आदि सात जस् परे विकल्प से सर्वनाम होते हैं।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110034,
    role = SutraRole.Samjna, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.stemBeforeJas()?.takeIf { (it.upadesha in setOf("पूर्व", "पर", "अवर", "दक्षिण", "उत्तर", "अपर", "अधर")) && context.hasSamjna(it, Samjna.SARVANAMA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "1.1.34 leaves the stem a noun before जस्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.1.34 declined.", applied = false))
}
