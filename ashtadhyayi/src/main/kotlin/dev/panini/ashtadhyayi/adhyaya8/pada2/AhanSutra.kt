package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.substituteFinalVarnaWithRutva
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.2.68 अहन्: रुँ for the n of अहन् as a pada before a sup. Kāśikā: अहोभ्याम्, अहोभिः. */
object AhanSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.68",
    text = "अहन्",
    hindiExplanation = "अहन् पद के नकार के स्थान पर रुँ आदेश होता है (अहोभ्याम्)।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820068,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
), DerivationSutra {
    override fun matches(context: DerivationState) = Ahan.beforeSup(context) != null
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.substituteFinalVarnaWithRutva(requireNotNull(Ahan.beforeSup(context)).id, number),
        "8.2.68 substitutes रुँ for the न् of the pada अहन्.")
}
