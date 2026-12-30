package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.23 दीर्घाच्च वरुणस्य: ऐन्द्रावरुणम्, मैत्रावरुणम्; but आग्निवारुणी. */
object DirghacCaVarunasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.23", text = "दीर्घाच्च वरुणस्य",
    hindiExplanation = "दीर्घ से पर वरुण को वृद्धि नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730023,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(stem: List<Varna>, start: Int) = stem.drop(start) == "वरुण".toVarnas() && stem[start - 1] in setOf(Svara.AA, Svara.II, Svara.UU)

    /** 7.3.21 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.23 acts through 7.3.21.")
}
