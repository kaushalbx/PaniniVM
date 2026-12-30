package dev.panini.derivation

import dev.panini.ashtadhyayi.EkasheshaNirnaya
import dev.panini.ashtadhyayi.SahaVacana
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti

/** Words said together of which one stays (1.2.64–1.2.73), declined for all of them: ब्राह्मणी च ब्राह्मणश्च ब्राह्मणौ. */
class EkasheshaEngine(private val subanta: SubantaEngine = SubantaEngine()) {
    data class Form(val surface: String, val vacana: Vacana, val sutra: String, val derivation: DerivationResult)

    /** Empty where no word stays and they make a dvandva. */
    fun derive(said: SahaVacana, vibhakti: Vibhakti = Vibhakti.PRATHAMA): List<Form> {
        val choice = EkasheshaNirnaya.of(said) ?: return emptyList()
        return choice.vacanas.map { vacana ->
            val made = subanta.derive(SubantaDerivationRequest(choice.shesha.stem, vibhakti, vacana, choice.shesha.linga,
                stemFormation = if (choice.shesha.affix in setOf("टाप्", "डाप्", "चाप्")) NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED))
            Form(made.final.surface, vacana, choice.sutra, made)
        }
    }
}
