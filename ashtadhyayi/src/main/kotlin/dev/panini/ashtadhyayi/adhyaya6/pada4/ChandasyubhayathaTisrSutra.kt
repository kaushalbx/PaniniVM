package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.5 छन्दस्युभयथा: तिसृणां मध्यन्दिने, तिसॄणाम्; चतसृणाम्, चतसॄणाम्. */
object ChandasyubhayathaTisrSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.5", text = "छन्दस्युभयथा",
    hindiExplanation = "वेद में नाम् परे तिसृ, चतसृ का दीर्घ विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640005,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun stem(context: DerivationState) = context.terms.getOrNull(context.terms.size - 2)?.takeIf { it.varnas.lastOrNull() == Svara.R && context.terms.last().varnas.firstOrNull() == Vyanjana.NA } ?: context.terms.firstOrNull { it.varnas.lastOrNull() == Svara.R }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && "6.4.4" in context.appliedSutras && sutra !in context.appliedSutras && stem(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(stem(context)).id, requireNotNull(stem(context)).varnas.lastIndex, listOf(Svara.RR), sutra), "6.4.5 lengthens the vowel before नाम्, as the Veda also has it.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.5 declined.", applied = false))
}
