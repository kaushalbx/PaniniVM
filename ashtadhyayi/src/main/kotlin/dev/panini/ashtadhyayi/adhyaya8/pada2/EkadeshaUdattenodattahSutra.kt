package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.5 एकादेश उदात्तेनोदात्तः: the single substitute of an udātta and an anudātta is udātta: अग्नी, वायू, वृक्षैः (Kāśikā).
 * At the start of a word after an udātta, 8.2.6 gives the choice instead.
 */
object EkadeshaUdattenodattahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.5",
    text = "एकादेश उदात्तेनोदात्तः",
    hindiExplanation = "उदात्त के साथ अनुदात्त का एकादेश उदात्त होता है, जैसे अग्नी, वृक्षैः।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820005,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.context.svaraJunctions.firstOrNull { j -> sutra !in context.appliedSutras && j.kind == SvaraJunctionKind.EKADESHA && AccentType.UDATTA in listOf(j.left, j.right) && !SvaritoVanudattePadadauSutra.governs(j) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(site(context)).vowelIndex
        return DerivationChange(context.reassignSvara(at, AccentType.UDATTA, sutra), "8.2.5 makes the ekādeśa udātta.")
    }
}
