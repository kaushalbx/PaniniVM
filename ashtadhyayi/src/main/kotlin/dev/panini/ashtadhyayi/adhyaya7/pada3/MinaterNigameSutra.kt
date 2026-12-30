package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.81 मीनातेर्निगमे: प्रमिणन्ति व्रतानि; elsewhere प्रमीणाति. */
object MinaterNigameSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.81", text = "मीनातेर्निगमे",
    hindiExplanation = "वेद में शित् प्रत्यय परे मी को ह्रस्व होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730081,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.sourceDhatuId == "09.0004" && root.varnas == "मी".toVarnas() && affix.upadesha == "श्ना" }?.first
        ?.takeIf { context.says(DerivationalEnvironment.CHANDAS) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(root(context)).id, 1, listOf(Svara.I), sutra), "7.3.81 shortens मी.")
}
