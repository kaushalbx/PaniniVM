package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.169 आत्माध्वानौ खे: आत्मनीन, अध्वनीन. */
object AtmadhvanauKheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.169", text = "आत्माध्वानौ खे",
    hindiExplanation = "ख परे आत्मन् और अध्वन् प्रकृति से रहते हैं।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640169,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.144"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha == "ख" && it.stem.upadesha in setOf("आत्मन्", "अध्वन्") && !state.forbidden(it, "6.4.144") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.forbid(at, "6.4.144", sutra), "6.4.169 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
