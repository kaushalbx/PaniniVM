package dev.panini.ashtadhyayi.vartika.adhyaya7.pada3

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.3.51: दौष्क, one who swims with the arms. */
object DoshaUpasankhyanamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.3.51:doshah", text = "दोष उपसंख्यानम्",
    hindiExplanation = "दोस् के बाद भी ठ को क होता है।",
    type = SutraType.PARIBHASHA, chapter = 7, pada = 3, optional = false, kramaValue = 730051,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("7.3.51", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.3.51.htm")

    internal fun names(stem: DerivationTerm) = VartikaSetting.on && (stem.upadesha == "दोस्")

    /** 7.3.51 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 7.3.51.")
}
