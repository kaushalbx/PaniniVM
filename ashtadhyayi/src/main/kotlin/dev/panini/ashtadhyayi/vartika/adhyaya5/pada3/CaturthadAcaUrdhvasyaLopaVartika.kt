package dev.panini.ashtadhyayi.vartika.adhyaya5.pada3

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 5.3.83: बृहस्पतिक, बृहस्पतिय, बृहस्पतिल, of one named बृहस्पतिदत्त. */
object CaturthadAcaUrdhvasyaLopaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.3.83:caturthad-acah", text = "चतुर्थादच ऊर्ध्वस्य लोपो वक्तव्यः",
    hindiExplanation = "बृहस्पतिदत्त जैसे नाम में चौथे स्वर के बाद का भाग लुप्त होता है।",
    type = SutraType.PARIBHASHA, chapter = 5, pada = 3, optional = false, kramaValue = 530083,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("5.3.83", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/5/5.3.83.htm")

    internal fun names(stem: DerivationTerm) = VartikaSetting.on && (listOf("बृहस्पति", "प्रजापति").map { it.toVarnas() }.any { stem.varnas.size > it.size && stem.varnas.take(it.size) == it })

    /** 5.3.83 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 5.3.83.")
}
