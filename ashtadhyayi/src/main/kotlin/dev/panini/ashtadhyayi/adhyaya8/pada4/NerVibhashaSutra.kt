package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/*
 * The optional ṇatva of 8.4.30, 8.4.31 and 8.4.33. Like the other vibhāṣā rules of this pada they are
 * declined by default and offered as alternatives; 8.4.2 and 8.4.14 leave these cases to them.
 */

/** 8.4.30 णेर्विभाषा — after णि, the kṛt न following an upasarga's र्/ष् is optionally ण: प्रयापणम्/प्रयापनम्. */
object NerVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.30",
    text = "णेर्विभाषा",
    hindiExplanation = "णिजन्त धातु से परे कृत् के न् को उपसर्गस्थ निमित्त से विकल्प से ण् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840030,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override val appliesByDefault = false
    override fun matches(context: DerivationState) =
        AtkupvangnumvyavayePiSutra.eligible(context) && AtkupvangnumvyavayePiSutra.krtVibhasha(context) == number
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState) = listOf(AtkupvangnumvyavayePiSutra.retroflex(state, number),
        DerivationChange(state, "8.4.30 declined.", applied = false))
}
