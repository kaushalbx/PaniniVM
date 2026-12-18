package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.17 नेर्गदनदपतपदघुमास्यतिहन्तियातिवातिद्रातिप्सातिवपतिवहतिशाम्यतिचिनोतिदेग्धिषु च —
 * after an upasarga's र्/ष्, the न of नि becomes ण before these roots: प्र + निगदति → प्रणिगदति.
 */
object NerGadaNadaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.17",
    text = "नेर्गदनदपतपदघुमास्यतिहन्तियातिवातिद्रातिप्सातिवपतिवहतिशाम्यतिचिनोतिदेग्धिषु च",
    hindiExplanation = "उपसर्ग के र्/ष् से परे नि के न् को गद्, नद्, पत् आदि धातुओं के परे ण् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840017,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.niTarget { it.upadesha in NER_GADA_ROOTS } != null
    override fun apply(context: DerivationState): DerivationChange {
        val id = requireNotNull(context.niTarget { it.upadesha in NER_GADA_ROOTS })
        return DerivationChange(context.replaceTermVarna(id, 0, listOf(Vyanjana.NNA), sutra),
            "8.4.17: the न of नि becomes ण after the upasarga, before a listed root.")
    }
}
