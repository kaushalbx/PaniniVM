package dev.panini.ashtadhyayi.vartika.adhyaya1.pada2

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.core.KrtAffix
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource


/** Vārttika on 1.2.1: व्यच् counts among कुटादि before a kṛt affix other than अस्: विचिता, विचितुम्, विचितव्यम्; but उरुव्यचाः. The exclusion of a kṛt affix shows that kṛt affixes are meant, so विव्यचिथ (Kāśikā on 6.1.17) and व्यचिता of the लकारas. */
object VyacehKutaditvamAnasiVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:1.2.1:vyaceh-kutaditvam", text = "व्यचेः कुटादित्वमनसीति वक्तव्यम्",
    hindiExplanation = "अस् से भिन्न कृत् परे व्यच् धातु कुटादि मानी जाती है।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 2, optional = false, kramaValue = 120001,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.PADA_BOUNDARY,
), DerivationSutra {
    override val source = SutraSource.Vartika("1.2.1", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/1/1.2.1.htm")

    internal fun governs(root: DerivationTerm, affix: DerivationTerm) = VartikaSetting.on && (root.sourceDhatuId == "06.0013" && KrtAffix.fromUpadesha(affix.upadesha.orEmpty()) != null)

    /** 1.2.1 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 1.2.1.")
}
