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

/** 8.4.12 एकाजुत्तरपदे णः: when the later member is of one vowel, always ण्: वृत्रहणौ, क्षीरपाणि, सुरापेण. */
object EkajUttarapadeNahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.12",
    text = "एकाजुत्तरपदे णः",
    hindiExplanation = "एकाच् उत्तरपद होने पर प्रातिपदिकान्त, नुम् और विभक्ति के नकार को नित्य णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840012,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = stemEndingNa(state)?.takeIf { ekac(it.third) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = stemEndingNatva(context, requireNotNull(site(context)), sutra, "after a one-vowel later member")
}
