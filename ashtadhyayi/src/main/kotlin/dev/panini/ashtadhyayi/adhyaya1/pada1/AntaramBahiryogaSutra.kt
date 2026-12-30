package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.36 अन्तरं बहिर्योगोपसंव्यानयोः: अन्तर, outer, and of a garment worn: अन्तरे गृहाः, अन्तराः गृहाः. */
object AntaramBahiryogaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.36", text = "अन्तरं बहिर्योगोपसंव्यानयोः",
    hindiExplanation = "बाह्य और परिधान अर्थ में अन्तर भी।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110036,
    role = SutraRole.Samjna, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.stemBeforeJas()?.takeIf { (it.upadesha == "अन्तर") && context.hasSamjna(it, Samjna.SARVANAMA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "1.1.36 leaves the stem a noun before जस्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.1.36 declined.", applied = false))
}
