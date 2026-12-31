package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.14 श्वीदितो निष्ठायाम्: शूनः; लग्नः (ओलजीँ), उद्विग्नः (ओविजीँ), दीप्तः (दीपीँ). */
object ShviditoNisthayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.14", text = "श्वीदितो निष्ठायाम्",
    hindiExplanation = "श्वि और ईदित् धातु से पर निष्ठा को इट् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720014,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(dhatu: DerivationTerm) = rootUpadesha(dhatu).let { it == "टुओँश्वि" || withoutFinalShit(it).endsWith("ीँ") || it.startsWith("ईँ") } ||
        dhatu.sourceDhatuId == "04.0030" // The डीङ् read among the ओदित् roots (स्वादय ओदितः) shows that it takes no इट् here: उड्डीन (Kāśikā).

    /** 7.2.35 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.14 acts through 7.2.35.")
}
