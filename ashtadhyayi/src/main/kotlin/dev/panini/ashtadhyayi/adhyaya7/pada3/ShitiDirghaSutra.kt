package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.3.75 ष्ठिवुक्लम्याचमां शिति, and 7.3.76 क्रमः परस्मैपदेषु: ष्ठीवति, क्रामति. */
object ShitiDirghaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.75",
    text = "ष्ठिवुक्लम्याचमां शिति",
    hindiExplanation = "ष्ठिव्, क्लम् और क्रम् (परस्मैपद) को शित् परे दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730075,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    // क्लम् with शप् (3.1.70): क्लामति.
    // क्रम् is listed as parasmaipada in this Dhātupāṭha, so 7.3.76's pada condition holds for every entry.
    private val roots = listOf("ष्ठिव्", "ष्ठिवु", "क्रम्", "क्लम्").map { it.toVarnas() }
    override fun matches(context: DerivationState) =
        context.rootBefore(roots, setOf("शप्", "श्यन्"))?.let { context.notYetApplied(it, sutra) } == true
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.rootBefore(roots, setOf("शप्", "श्यन्")))
        return DerivationChange(lengthen(context, root, sutra), "7.3.75-76 lengthen the vowel of the root before a śit vikaraṇa.")
    }
}
