package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.6 स्वरितो वाऽनुदात्ते पदादौ: when an udātta and a word-initial anudātta become one vowel, it is svarita or udātta:
 * वी॑क्षते/वीक्ष॑ते, वसुको॑ऽसि/वसुकोऽसि॑ (Kāśikā).
 */
object SvaritoVanudattePadadauSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.6",
    text = "स्वरितो वाऽनुदात्ते पदादौ",
    hindiExplanation = "पद के आदि अनुदात्त के साथ उदात्त का एकादेश विकल्प से स्वरित होता है, जैसे वीक्षते।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820006,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SVARA,
), DerivationSutra {
    internal fun governs(j: SvaraJunction) = j.kind == SvaraJunctionKind.EKADESHA && j.padadi &&
        j.left == AccentType.UDATTA && j.right == AccentType.ANUDATTA
    private fun site(context: DerivationState) = context.context.svaraJunctions.firstOrNull { sutra !in context.appliedSutras && governs(it) }
    override fun matches(context: DerivationState) = site(context) != null
    override val hasAlternatives = true
    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val at = requireNotNull(site(state)).vowelIndex
        return listOf(AccentType.SVARITA, AccentType.UDATTA).map { accent ->
            DerivationChange(state.reassignSvara(at, accent, sutra), "8.2.6 makes the ekādeśa ${if (accent == AccentType.SVARITA) "svarita" else "udātta"}.")
        }
    }
}
