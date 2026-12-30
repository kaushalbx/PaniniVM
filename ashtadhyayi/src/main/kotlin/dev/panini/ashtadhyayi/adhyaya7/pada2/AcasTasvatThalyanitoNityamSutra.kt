package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.61 अचस्तास्वत्थल्यनिटो नित्यम्: ययाथ, चिचेथ, निनेथ, जुहोथ; but बिभेदिथ, लुलविथ. */
object AcasTasvatThalyanitoNityamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.61", text = "अचस्तास्वत्थल्यनिटो नित्यम्",
    hindiExplanation = "तास् में नित्य अनिट् अजन्त धातु से पर थल् को इट् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720061,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(taught: List<Varna>) = taught.last() is Svara

    /** 7.2.35 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.61 acts through 7.2.35.")
}
