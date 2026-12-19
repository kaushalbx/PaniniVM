package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.67 अवयाः श्वेतवाः पुरोडाश्च: the डस्-stems अवयस्, श्वेतवस्, पुरोडस् are given with a long vowel in the सम्बुद्धि
 * too, where 6.4.14 (असम्बुद्धौ) does not lengthen it: हे अवयाः, हे श्वेतवाः, हे पुरोडाः. The च adds उक्थशस्: हे उक्थशाः
 * (Kāśikā).
 */
object AvayahShvetavahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.67",
    text = "अवयाः श्वेतवाः पुरोडाश्च",
    hindiExplanation = "सम्बोधन में भी अवयाः, श्वेतवाः, पुरोडाः (और उक्थशाः) दीर्घ सहित निपातन से सिद्ध होते हैं।",
    type = SutraType.APAVADA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820067,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.RUTVA,
), DerivationSutra {
    private val stems = listOf("अवयस्", "श्वेतवस्", "पुरोडस्", "उक्थशस्")

    private fun target(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.samjnas.none { it.samjna == Samjna.SAMBUDDHI }) return null
        val stem = context.terms.lastOrNull { it.kind == TermKind.PRATIPADIKA } ?: return null
        val name = stem.upadesha.takeIf { it in stems } ?: return null
        val base = name.toVarnas().dropLast(1)
        return stem.takeIf { it.varnas.size == base.size + 1 && it.varnas.take(base.size) == base && base.last() == Svara.A }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.size - 2, listOf(Svara.AA), sutra),
            "8.2.67 gives ${stem.upadesha} a long vowel in the सम्बुद्धि.")
    }
}
