package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.2.76 क्विप् च: any root, with or without an upapada, in the Veda and in speech, takes क्विप्: उखास्रत्, पर्णध्वत् (Kāśikā).
 * Where a habit is stated, 3.2.178 gives it instead.
 */
object KvipCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.2.76",
    text = "क्विप् च",
    hindiExplanation = "सभी धातुओं से, उपपद के साथ या बिना, क्विप् प्रत्यय होता है: उखास्रत्, पर्णध्वत्।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 2,
    optional = false,
    kramaValue = 320076,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.stage != DerivationStage.INITIAL && context.stage != DerivationStage.PRATYAYA_SELECTED) return false
        if (context.samjnas.none { it.samjna == Samjna.KVIP } || context.effectiveContext.requestedMeaning == DerivationalMeaning.TACCHILYA) return false
        return context.terms.none { it.kind == TermKind.PRATYAYA && !SanadiAffixes.contains(it.upadesha) }
    }

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.addTerm(KrtAffix.KVIP.rawTerm("kvip", sutra)), "3.2.76 introduces क्विप्.")
}
