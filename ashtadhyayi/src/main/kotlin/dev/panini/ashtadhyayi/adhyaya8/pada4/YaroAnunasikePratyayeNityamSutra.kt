package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.term
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * Vārttika on 8.4.45: यरोऽनुनासिके प्रत्यये भाषायां नित्यम्. Before an anunāsika that begins a pratyaya the
 * substitution is obligatory: षड् + णाम् → षण्णाम्, वाक् + मय → वाङ्मय.
 */
object YaroAnunasikePratyayeNityamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.45-v1", text = "यरोऽनुनासिके प्रत्यये भाषायां नित्यम्",
    hindiExplanation = "अनुनासिकादि प्रत्यय परे होने पर लौकिक भाषा में यर् को नित्य अनुनासिक होता है (वार्त्तिक)।",
    type = SutraType.APAVADA, chapter = 8, pada = 4, optional = false, kramaValue = 840045,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA,
    // The suffix lies inside the word, so this is word-internal phonology after 8.4.41 ष्टुत्व, not pada-boundary sandhi.
    scope = SutraScope.VARNA, stage = SutraStage.THUK_PHONOLOGY, priority = SutraPriority.APAVADA, blocks = setOf("8.4.45"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = yarNasalTarget(context, inPratyaya = true) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (term, replacement) = requireNotNull(yarNasalTarget(context, inPratyaya = true))
        return DerivationChange(
            context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(replacement.varna), sutra,
                nasalizedReplacement = replacement.nasalized),
            "यरोऽनुनासिके प्रत्यये भाषायां नित्यम्: obligatory nasal before a pratyaya-initial anunāsika.",
        )
    }
}
