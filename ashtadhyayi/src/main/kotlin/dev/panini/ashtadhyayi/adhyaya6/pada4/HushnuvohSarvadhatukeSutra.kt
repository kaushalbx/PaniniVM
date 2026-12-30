package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.87 हुश्नुवोः सार्वधातुके: जुह्वति, जुह्वतु; सुन्वन्ति, असुन्वन्; but आप्नुवन्ति. */
object HushnuvohSarvadhatukeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.87", text = "हुश्नुवोः सार्वधातुके",
    hindiExplanation = "अनेकाच् और असंयोगपूर्व हु, श्नु को अजादि सार्वधातुक परे यण् होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640087,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The यण् is that of 6.1.77, once 6.4.77 leaves the vowel to it: हु when doubled, श्नु after a vowel. */
    fun takesYan(context: DerivationState, term: DerivationTerm): Boolean = if (term.kind == TermKind.DHATU) term.varnas == listOf(Vyanjana.HA, Svara.U) && context.terms.any { it.id == "abhyasa" }
        else context.terms.take(context.terms.indexOf(term)).lastOrNull { it.varnas.isNotEmpty() }?.varnas?.lastOrNull() is Svara

    /** 6.4.77 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.87 acts through 6.4.77.")
}
