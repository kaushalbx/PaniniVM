package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.45 इग्यणः सम्प्रसारणम्: an इक् in the place of a यण् is सम्प्रसारण: यज्, इष्टम्; वप्, उप्तम्; ग्रह्, गृहीतम्. */
object IgYanahSamprasaranamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.45", text = "इग्यणः सम्प्रसारणम्",
    hindiExplanation = "यण् के स्थान का इक् सम्प्रसारण होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110045,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val places = mapOf<Varna, Svara>(Vyanjana.YA to Svara.I, Vyanjana.VA to Svara.U, Vyanjana.RA to Svara.R, Vyanjana.LA to Svara.L)

    /** The इक् that stands for this यण्. */
    fun samprasarana(sound: Varna): Svara? = places[sound]

    /** 6.1.13–6.1.44 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.45 acts through 6.1.13–6.1.44.")
}
