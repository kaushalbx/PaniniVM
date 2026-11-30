package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 7.3.89 उतो वृद्धिर्लुकि हलि: a short-उ-final aṅga takes vṛddhi, not guṇa, before a हलादि pit sārvadhātuka when the
 * vikaraṇa has gone by luk: स्तौति, यौति, अस्तौत्. Long ऊ (ब्रवीति) and an abhyasta aṅga (जुहोति, ślu not luk) are outside it.
 */
object UtoVrddhirLukiHaliSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.89", text = "उतो वृद्धिर्लुकि हलि",
    hindiExplanation = "लुक् होने पर हलादि पित् सार्वधातुक परे उकारान्त अङ्ग को वृद्धि होती है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730089,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        if (root.varnas.lastOrNull() != Svara.U || context.terms.any { it.id == "abhyasa" }) return false
        if ("2.4.72" !in context.appliedSutras) return false
        val next = context.terms.drop(context.terms.indexOf(root) + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return false
        return next.sourceTingAffix != null && next.varnas.first() is Vyanjana && next.hasEffectiveMarker(ItMarker.P) &&
            context.samjnas.any { it.targetId == next.id && it.samjna == Samjna.SARVADHATUKA }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AU), sutra),
            "7.3.89 gives vṛddhi औ to the उ-final aṅga before a हलादि pit sārvadhātuka after luk.")
    }
}
