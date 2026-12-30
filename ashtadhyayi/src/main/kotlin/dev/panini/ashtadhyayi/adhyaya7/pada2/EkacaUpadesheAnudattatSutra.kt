package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.10 एकाच उपदेशेऽनुदात्तात्: कर्ता, पक्ता, भेत्ता; the Dhātupāṭha marks these roots aniṭ, as the anit-kārikās list them. */
object EkacaUpadesheAnudattatSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.10", text = "एकाच उपदेशेऽनुदात्तात्",
    hindiExplanation = "उपदेश में एकाच् अनुदात्त धातु से पर इट् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720010,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(root: DerivationTerm) = root.itStatus != ItStatus.SET && root.itStatus != ItStatus.VET

    /** 7.2.35 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.10 acts through 7.2.35.")
}
