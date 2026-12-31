package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 2.4.77: गातिस्थाघुपाभूभ्यः सिचः परस्मैपदेषु. */
object GatisthaghupabhubhyahSicahParasmaipadesuSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.77",
    text = "गातिस्थाघुपाभूभ्यः सिचः परस्मैपदेषु",
    hindiExplanation = "भू आदि धातुओं से परे सिच् का परस्मैपद में लुक् होता है।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240077,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
    blocks = setOf("6.1.68", "6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.97", "6.1.101"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val sicIndex = context.terms.indexOfFirst { it.upadesha == "सिँच्" }
        if (sicIndex <= 0 || sicIndex == context.terms.lastIndex) return false
        val dhatu = context.terms.subList(0, sicIndex).lastOrNull { it.kind == TermKind.DHATU } ?: return false
        // The aṅga must be the root itself: after a sanādi affix it is the stem बुभूष, not भू (अबुभूषीत्).
        if (context.terms.subList(context.terms.indexOf(dhatu) + 1, sicIndex).any { it.kind == TermKind.PRATYAYA && it.varnas.isNotEmpty() }) return false
        val ending = context.terms.last()
        // धेट् is घु, but 2.4.78 makes its luk optional.
        return dhatu.sourceDhatuId !in VibhashaGhradhetshachasahSutra.ghradi && isGatisthaGhuPaBhu(context, dhatu) && ending.sourceTingAffix?.pada == dev.panini.core.PadaType.PARASMAIPADA
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sic = context.terms.first { it.upadesha == "सिँच्" }
        return DerivationChange(
            context.removeTerm(sic.id, sutra),
            "2.4.77 applies luk to सिच् after गा, स्था, घु, पा or भू before a Parasmaipada ending.",
        )
    }
}

/** The roots of 2.4.77: गा (substitute of इण्, 2.4.45), स्था (ष्ठा, 01.1077), घु (1.1.20), पा पाने (01.1074, not पा रक्षणे), भू. */
internal fun isGatisthaGhuPaBhu(context: DerivationState, dhatu: dev.panini.derivation.DerivationTerm): Boolean =
    dhatu.matchesUpadesha("भू") || dhatu.sourceDhatuId in setOf("01.1077", "01.1074") ||
        dev.panini.derivation.SamjnaAssignment(dhatu.id, dev.panini.shiksha.Samjna.GHU) in context.samjnas ||
        ((dhatu.matchesUpadesha("इण्") || dhatu.matchesUpadesha("इक्")) && dhatu.surface == "गा")
