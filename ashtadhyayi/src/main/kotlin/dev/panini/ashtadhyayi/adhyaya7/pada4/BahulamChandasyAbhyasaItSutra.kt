package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.78 बहुलं छन्दसि: in the Veda the abhyāsa before श्लु has इ freely: विवष्टि, विवक्ति, सिषक्ति; but ददाति. */
object BahulamChandasyAbhyasaItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.78", text = "बहुलं छन्दसि",
    hindiExplanation = "वेद में श्लु होने पर अभ्यास को बहुल करके इकार होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 4, optional = true, kramaValue = 740078,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun abhyasa(context: DerivationState) = context.terms.firstOrNull { it.id == "abhyasa" }?.takeIf {
        sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && "6.1.10" in context.appliedSutras &&
            context.terms.last { term -> term.kind == TermKind.DHATU }.sourceDhatuId in shown && it.varnas.size == 2 && it.varnas.last() == Svara.A }

    /** बहुलम्, as the Veda shows it: पूर्णां विवष्टि, जनिमा विवक्ति, वत्सं न माता सिषक्ति, जिघर्ति सोमम्. */
    private val shown = setOf("02.0075", "02.0058", "01.1152", "03.0015")

    override fun matches(context: DerivationState) = abhyasa(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = requireNotNull(abhyasa(context))
        return DerivationChange(context.replaceTermVarna(abhyasa.id, 1, listOf(Svara.I), sutra), "7.4.78 puts इ in the abhyāsa.")
    }
}
