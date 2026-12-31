package dev.panini.ashtadhyayi.vartika.adhyaya7.pada3

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.3.8: a word that already has इञ् takes no औ before another taddhita either: श्वाभस्त्र, what is of श्वाभस्त्रि. */
object TadantasyaCanyatrapiVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.3.8:tadanta", text = "तदन्तस्य चान्यत्रापि तद्धिते प्रतिषेध इष्यते",
    hindiExplanation = "इञ्-अन्त श्वाभस्त्रि आदि को दूसरे तद्धित में भी औ आगम नहीं होता।",
    type = SutraType.PARIBHASHA, chapter = 7, pada = 3, optional = false, kramaValue = 730008,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("7.3.8", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.3.8.htm")

    internal fun names(stem: DerivationTerm) = VartikaSetting.on && stem.upadesha in setOf("श्वाभस्त्रि", "श्वादंष्ट्रि")

    /** 7.3.8 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 7.3.8.")
}
