package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 3.1.6 मान्बधदान्शान्भ्यो दीर्घश्चाभ्यासस्य: मान्, बध्, दान् and शान् take सन्, and the इ of the abhyāsa is lengthened:
 * मीमांसते, बीभत्सते, दीदांसते, शीशांसते. The Kāśikā gives the senses — inquiring, loathing, straightening and sharpening
 * (मानेर्जिज्ञासायाम्, बधेर्वैरूप्ये, दानेरार्जवे, शानेर्निशाने); elsewhere मानयति, बाधयति. The speaker states the sense.
 */
object ManBadhaDanShanbhyoDirghashCabhyasasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.6", text = "मान्बधदान्शान्भ्यो दीर्घश्चाभ्यासस्य",
    hindiExplanation = "मान्, बध्, दान् और शान् धातुओं से सन् प्रत्यय होता है और अभ्यास के इकार को दीर्घ होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310006,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    blocks = setOf("3.1.7", "3.1.25", "3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81"),
), DerivationSutra {
    val senses = mapOf(
        "01.1127" to DerivationalEnvironment.JIJNASA,
        "01.1128" to DerivationalEnvironment.VAIRUPYA,
        "01.1149" to DerivationalEnvironment.ARJAVA,
        "01.1150" to DerivationalEnvironment.NISHANA,
    )

    override fun matches(context: DerivationState): Boolean = context.takesSvarthaSan(senses) || lengthens(context)

    /** The इ that 7.4.79 has given the abhyāsa before this सन्. */
    private fun lengthens(context: DerivationState): Boolean =
        context.terms.any { it.upadesha == "सन्" && it.createdBySutra == number } &&
            context.terms.firstOrNull { it.id == "abhyasa" }?.varnas?.lastOrNull() == Svara.I

    override fun apply(context: DerivationState): DerivationChange {
        if (!lengthens(context)) return DerivationChange(
            state = context.withSvarthaSan(number),
            explanation = "3.1.6 introduces सन् after ${context.terms.first { it.kind == TermKind.DHATU }.surface}.",
        )
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        return DerivationChange(
            state = context.replaceTermVarna(abhyasa.id, abhyasa.varnas.lastIndex, listOf(Svara.II), sutra),
            explanation = "3.1.6 lengthens the इ of the abhyāsa ${abhyasa.surface}.",
        )
    }
}
