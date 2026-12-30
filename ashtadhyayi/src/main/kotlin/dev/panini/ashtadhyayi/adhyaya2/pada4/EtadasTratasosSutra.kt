package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.EtadoAshSutra
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.33 एतदस्त्रतसोस्त्रतसौ चानुदात्तौ: in repeated mention एतद् gives अश् before त्र and तस्, and the whole word is without an accent: अत्र, अतः. */
object EtadasTratasosSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.33", text = "एतदस्त्रतसोस्त्रतसौ चानुदात्तौ",
    hindiExplanation = "अन्वादेश में त्र और तस् परे एतद् को अनुदात्त अश् होता है और त्र, तस् भी अनुदात्त होते हैं।",
    type = SutraType.APAVADA, chapter = 2, pada = 4, optional = false, kramaValue = 240033,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.3.5", "7.2.102"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.ANVADESHA) &&
        context.terms.lastOrNull()?.sourceTaddhitaAffix in setOf(TaddhitaAffix.TRAL, TaddhitaAffix.TASIL) && EtadoAshSutra.matches(context)

    override fun apply(context: DerivationState) = EtadoAshSutra.introduce(context, sutra, "2.4.33 introduces अश्, here without an accent.")
}
