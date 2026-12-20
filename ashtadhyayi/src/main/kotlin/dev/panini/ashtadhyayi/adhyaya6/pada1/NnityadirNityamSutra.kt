package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.placeSvara
import dev.panini.derivation.SvaraMark
import dev.panini.derivation.AccentType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.SvaraNimittaKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

object NnityadirNityamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.197", text = "ञ्नित्यादिर्नित्यम्", hindiExplanation = "ञित् अथवा नित् प्रत्यय से बने शब्द का आदि स्वर नित्य उदात्त होता है: गार्ग्यः, वासुदेवकः।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610197,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.PRATYAYA, stage = SutraStage.SVARA,
    blocks = setOf("3.1.3", "3.1.4"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = SvaraMark.NNIT in context.context.svaraStep?.marks.orEmpty() ||
        context.context.svaraStep == null && context.svaraAssignments.none { it.accent == AccentType.UDATTA } &&
            context.svaraNimittas.any { it.kind == SvaraNimittaKind.NYIT_OR_NIT }

    override fun apply(context: DerivationState): DerivationChange {
        context.context.svaraStep?.let { step -> return DerivationChange(context.placeSvara(step.start, number), "6.1.197 accents the first vowel of the word with ${step.name}.") }
        // आदिः is the first vowel of the whole word the affix ends, not of the affix: गार्ग्यः॑ (Kāśikā).
        return DerivationChange(context.assignSvara(0, AccentType.UDATTA, number), "$text assigns udātta to the first vowel of the word.")
    }
}
