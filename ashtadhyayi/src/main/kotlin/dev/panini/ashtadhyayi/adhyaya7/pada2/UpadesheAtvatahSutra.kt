package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.62 उपदेशेऽत्वतः: पपक्थ, इयष्ठ, शशक्थ; but चकर्षिथ, रराधिथ. */
object UpadesheAtvatahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.62", text = "उपदेशेऽत्वतः",
    hindiExplanation = "उपदेश में ह्रस्व अकार वाले नित्य अनिट् धातु से पर थल् को इट् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720062,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(taught: List<Varna>) = Svara.A in taught

    /** 7.2.35 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.62 acts through 7.2.35.")
}
