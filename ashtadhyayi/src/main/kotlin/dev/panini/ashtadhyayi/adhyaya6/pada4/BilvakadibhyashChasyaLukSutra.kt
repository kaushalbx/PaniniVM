package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.153 बिल्वकादिभ्यश्छस्य लुक्: बिल्वकीया, तस्यां भवा बैल्वकाः; वैणुकाः, वैत्रकाः. */
object BilvakadibhyashChasyaLukSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.153", text = "बिल्वकादिभ्यश्छस्य लुक्",
    hindiExplanation = "बिल्वकादि से पर छ का तद्धित परे लुक् होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640153,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148"),
), DerivationSutra {
    private val stems = setOf("बिल्वकीय", "वेणुकीय", "वेत्रकीय", "वेतसकीय", "इक्षुकीय", "तृणकीय", "काष्ठकीय", "कपोतकीय", "क्रुञ्चकीय", "तक्षकीय")

    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { stems.any { stem -> stem.toVarnas().let { sounds -> it.stem.upadesha.toVarnas().let { said -> said == sounds || said == sounds + Svara.AA } } } && it.stem.varnas.takeLast(3).let { v -> v.size == 3 && v[0] == Svara.II && v[1] == Vyanjana.YA } }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(target(context)).let { context.deleteTermVarnas(it.stem.id, it.stem.varnas.size - 3, 3, sutra) }, "6.4.153 drops छ after बिल्वक and the others.")
}
