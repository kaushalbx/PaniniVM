package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.22 नेन्द्रस्य परस्य: सौमेन्द्रः, आग्नेन्द्रः; but ऐन्द्राग्नः. */
object NendrasyaParasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.22", text = "नेन्द्रस्य परस्य",
    hindiExplanation = "देवताद्वन्द्व में उत्तरपद इन्द्र को वृद्धि नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730022,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** इन्द्र is no later member for 7.3.21, which leaves the first one to 7.2.117. */
    fun forbids(stem: List<Varna>, start: Int) = stem.drop(start).takeLast(3) == listOf(Vyanjana.DA, Vyanjana.RA, Svara.A) && stem.drop(start).first() is Svara

    /** 7.3.21 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.22 acts through 7.3.21.")
}
