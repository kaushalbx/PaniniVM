package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/**
 * Vārttika on 8.4.61: उत्कन्दक, the name of an illness. The sound that takes the place of स् would be a second त् before क्
 * (उत्त्कन्दक); the Kāśikā writes the word with one, and so is it given here.
 */
object RogeCetiVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.4.61:roge", text = "रोगे चेति वक्तव्यम्",
    hindiExplanation = "रोग के नाम में उद् से परे स्कन्द् के सकार को पूर्वसवर्ण आदेश होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 4, optional = false, kramaValue = 840061,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.4.61", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.4.61.htm")

    private fun target(state: DerivationState): DerivationTerm? {
        if (!state.context.has(DerivationalEnvironment.ROGA)) return null
        val sounded = state.terms.filter { it.varnas.isNotEmpty() }
        return sounded.zipWithNext().firstOrNull { (left, right) -> left.upadesha == "उद्" && right.upadesha in setOf("स्कन्दिँर्", "स्कन्द्") && right.varnas.first() == Vyanjana.SA }?.second
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(root.id, 0, 1, sutra), "$text: the स् of ${root.surface} becomes one with the sound before it.")
    }
}
