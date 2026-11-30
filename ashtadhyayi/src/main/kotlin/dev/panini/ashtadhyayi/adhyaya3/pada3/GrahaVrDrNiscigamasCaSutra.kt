package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * Sūtra 3.3.58 ग्रहवृदृनिश्चिगमश्च: अप् (from 3.3.57) also after ग्रह्, वृ, दृ, चि with निस्, and गम्, blocking
 * घञ्: ग्रहः, वरः, दरः, निश्चयः, गमः. With सम्, ग्रह् gives सङ्ग्रहः.
 */
object GrahaVrDrNiscigamasCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.3.58", text = "ग्रहवृदृनिश्चिगमश्च",
    hindiExplanation = "ग्रह्, वृ, दृ, निस्-पूर्वक चि तथा गम् धातुओं से भी 'अप्' प्रत्यय होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 3, optional = false, kramaValue = 330058,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val roots = setOf("ग्रह्", "वृ", "दृ", "गम्")

    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != null) return false
        if (context.samjnas.none { it.samjna == Samjna.Affix.AP }) return false
        if (context.allEffectiveTerms.any { it.upadesha == "अप्" }) return false
        val terms = context.allEffectiveTerms
        val dhatu = terms.firstOrNull { it.kind == TermKind.DHATU }?.surface ?: return false
        val upasarga = terms.firstOrNull { it.id == "upasarga_1" }?.upadesha
        return dhatu in roots || (dhatu == "चि" && upasarga == "निस्")
    }

    override fun apply(context: DerivationState): DerivationChange {
        val ap = DerivationTerm("ap", "अप्", TermKind.PRATYAYA, upadesha = "अप्", createdBySutra = number,
            itProcessingPhase = dev.panini.derivation.ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(state = context.addTerm(ap), explanation = "3.3.58 prescribes अप् after ${context.allEffectiveTerms.first { it.kind == TermKind.DHATU }.surface}.")
    }
}
