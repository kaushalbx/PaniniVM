package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.165 गाथिविदथिकेशिगणिपणिनश्च: गाथिनः, वैदथिनः, कैशिनः, गाणिनः, पाणिनः, of a descendant. */
object GathividathikeshiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.165", text = "गाथिविदथिकेशिगणिपणिनश्च",
    hindiExplanation = "गाथिन्, विदथिन्, केशिन्, गणिन्, पणिन् अण् परे प्रकृति से रहते हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640165,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.144"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha == "अण्" && !state.forbidden(it, "6.4.144") && it.stem.upadesha in setOf("गाथिन्", "विदथिन्", "केशिन्", "गणिन्", "पणिन्") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.forbid(requireNotNull(target(context)), "6.4.144", sutra), "6.4.165 keeps the stem as it is before अण्.")
}
