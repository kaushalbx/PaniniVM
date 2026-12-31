package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttikas on 6.1.79: गव्यूति as a measure of the road, and in the Veda; गोयूति otherwise. */
object AdhvaparimaneCaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.1.79:adhvaparimane", text = "गोर्यूतौ छन्दसि अध्वपरिमाणे च",
    hindiExplanation = "मार्ग के परिमाण में और छन्द में यूति परे गो के ओकार को अव् होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610079,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override val source = SutraSource.Vartika("6.1.79", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.1.79.htm")

    private fun target(state: DerivationState): DerivationTerm? = if (!state.context.has(DerivationalEnvironment.ADHVA_PARIMANA) && !state.context.has(DerivationalEnvironment.CHANDAS)) null
        else state.terms.zipWithNext().firstOrNull { (left, right) -> left.varnas == "गो".toVarnas() && right.varnas.take(4) == "यूति".toVarnas() }?.first

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val cow = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(cow.id, cow.varnas.lastIndex, listOf(Svara.A, Vyanjana.VA), sutra), "$text: ओ of गो becomes अव् before यूति.")
    }
}
