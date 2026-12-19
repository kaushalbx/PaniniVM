package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.4 उदात्तस्वरितयोर्यणः स्वरितोऽनुदात्तस्य: an anudātta vowel after a यण् that replaced an udātta or svarita becomes svarita:
 * कुमार्यौ॑; but not कुमार्यत्र, where the next vowel is udātta (Kāśikā).
 */
object UdattasvaritayorYanahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.4",
    text = "उदात्तस्वरितयोर्यणः स्वरितोऽनुदात्तस्य",
    hindiExplanation = "उदात्त या स्वरित के स्थान पर हुए यण् से परे अनुदात्त को स्वरित होता है, जैसे कुमार्यौ।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820004,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.context.svaraJunctions.firstOrNull { j -> sutra !in context.appliedSutras && j.kind == SvaraJunctionKind.YAN && j.left != AccentType.ANUDATTA && j.right == AccentType.ANUDATTA && "6.1.174" !in context.appliedSutras }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(site(context)).vowelIndex
        return DerivationChange(context.reassignSvara(at, AccentType.SVARITA, sutra), "8.2.4 makes the anudātta after the यण् svarita.")
    }
}
