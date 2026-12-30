package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.183 दिवो झल्: the ending in झल् after दिव् is not udātta: द्युभ्या॑म्, द्युभिः॑; but दि॒वा. */
object DivoJhalSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.183", text = "दिवो झल्",
    hindiExplanation = "दिव् से परे झलादि विभक्ति उदात्त नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 1, optional = false, kramaValue = 610183,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(sup: SupSvara) = sup.stem == "दिव्" && sup.jhaladi

    /** 6.1.168, 6.1.171 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.183 acts through 6.1.168, 6.1.171.")
}
