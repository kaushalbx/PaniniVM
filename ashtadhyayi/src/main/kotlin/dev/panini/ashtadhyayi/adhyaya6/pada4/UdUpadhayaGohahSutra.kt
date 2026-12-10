package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.*

/**
 * 6.4.89 ऊदुपधाया गोहः — where गुह् has taken guṇa (hence the गोह of the sūtra), its vowel becomes ऊ before a
 * vowel-initial affix: गूहति, but निगोढा before a consonant and जुगुहुः without guṇa (Kāśikā).
 */
object UdUpadhayaGohahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.89", text = "ऊदुपधाया गोहः",
    hindiExplanation = "अजादि प्रत्यय परे गोह् अङ्ग की उपधा को ऊकार होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640089,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val goh = "गोह्".toVarnas()

    private fun root(context: DerivationState): DerivationTerm? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.varnas != goh) return null
        return root.takeIf { context.terms.dropWhile { it.id != root.id }.drop(1)
            .firstOrNull { it.varnas.isNotEmpty() && !it.itProcessingPending }?.varnas?.first() is Svara }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.replaceTermVarna(requireNotNull(root(context)).id, 1, listOf(Svara.UU), sutra),
            "6.4.89 replaces the penultimate of गोह् with ऊ before a vowel.")
}
