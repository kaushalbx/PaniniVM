package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.18 क्रमश्च क्त्वि: the upadhā of क्रम् is optionally lengthened before a झलादि क्त्वा (Kāśikā: क्रन्त्वा,
 * क्रान्त्वा; with इट्, क्रमित्वा). Not before ल्यप् (प्रक्रम्य).
 */
object KramashCaKtviSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.18",
    text = "क्रमश्च क्त्वि",
    hindiExplanation = "क्रम् की उपधा को झलादि क्त्वा परे विकल्प से दीर्घ होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640018,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = sutra !in context.appliedSutras && isKramKtva(context) &&
        context.verbalRoot()!!.varnas.let { it.getOrNull(it.lastIndex - 1) == Svara.A }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.AA), sutra),
            "6.4.18 lengthens the upadhā of क्रम् before झलादि क्त्वा.")
    }
}
