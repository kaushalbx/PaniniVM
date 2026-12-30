package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.89 न दुहस्नुनमां यक्चिणौ: दुग्धे गौः स्वयमेव, प्रस्नुते, नमते दण्डः स्वयमेव; अनंस्त; कारयते कटः स्वयमेव (vārttika). The चिण् of दुह् is 3.1.63's own: अदोहि. */
object NaDuhasnunamamSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.89", text = "न दुहस्नुनमां यक्चिणौ",
    hindiExplanation = "दुह्, स्नु, नम् और णिजन्त से कर्मकर्ता में यक् और चिण् नहीं होते।",
    type = SutraType.NISHEDHA, chapter = 3, pada = 1, optional = false, kramaValue = 310089,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.67", "3.1.68", "3.1.43", "2.4.72"),
), DerivationSutra {
    /** दुह्, स्नु, नम् of the Dhātupāṭha. */
    private val roots = setOf("02.0004", "02.0033", "01.1136")

    fun names(root: DerivationTerm) = root.sourceDhatuId in roots
    fun names(id: String) = id in roots

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && "3.1.87" in context.appliedSutras && context.effectiveContext.rupa.prayoga == Prayoga.KARTARI &&
        (context.terms.any { it.kind == TermKind.DHATU && names(it) } || "णिच्" in context.effectiveContext.requestedSanadi)

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "3.1.89: no यक् and no चिण्, though the agent is treated as the object.")
}
