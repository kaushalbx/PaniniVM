package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.167 अन्: a stem in अन् stays before अण्: सामन, आश्मन, यौवन. */
object AnSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.167", text = "अन्",
    hindiExplanation = "अण् परे अन्-अन्त प्रकृति से रहता है।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640167,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.144"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha == "अण्" && it.stem.varnas.takeLast(2) == an && !NaMapurvopatyevarmanahSutra.forbids(it, state) && !dev.panini.ashtadhyayi.vartika.adhyaya6.pada4.AshmanoVikareVartika.drops(it.stem, state) && !BrahmojatauSutra.forbids(it, state) && !AukshamAnapatyeSutra.drops(it, state) && !state.forbidden(it, "6.4.144") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.forbid(at, "6.4.144", sutra), "6.4.167 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
