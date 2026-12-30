package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.135 षपूर्वहन्धृतराज्ञामणि: औक्ष्णः, ताक्ष्णः, भ्रौणघ्नः, धार्तराज्ञः; but सामनः. */
object ShapurvahandhrtarajnamAniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.135", text = "षपूर्वहन्धृतराज्ञामणि",
    hindiExplanation = "अण् परे षपूर्व अन्, हन् और धृतराजन् के अ का लोप होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640135,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.167", "6.4.144", "6.4.170"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha == "अण्" && it.stem.varnas.takeLast(2) == an &&
        !AukshamAnapatyeSutra.drops(it, state) && (it.stem.varnas.getOrNull(it.stem.varnas.size - 3) in setOf(Vyanjana.SSA, Vyanjana.HA) || it.stem.upadesha == "धृतराजन्") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(target(context)).let { context.deleteTermVarnas(it.stem.id, it.stem.varnas.size - 2, 1, sutra) }, "6.4.135 drops the अ of अन् before अण्.")
}
