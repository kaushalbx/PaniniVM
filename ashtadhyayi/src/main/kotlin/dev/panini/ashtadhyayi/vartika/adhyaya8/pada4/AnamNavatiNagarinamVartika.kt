package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** The Kāśikā's extension under 8.4.42: not only नाम् but नवति and नगरी too take ष्टुत्व after a pada-final ट्: षण्णवतिः, षण्णगरी. 8.4.42 asks it. */
object AnamNavatiNagarinamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.4.42:anam-navati-nagari", text = "अनाम्नवतिनगरीणामिति वक्तव्यम्",
    hindiExplanation = "नाम् के साथ नवति और नगरी में भी ष्टुत्व का निषेध नहीं होता, जैसे षण्णवतिः।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 4, optional = false, kramaValue = 840042,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.PADA_BOUNDARY,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.4.42", text,
        "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.4.42.htm")

    private val words = listOf("नवति", "नगरी", "नगर्य")

    internal fun admits(right: DerivationTerm): Boolean = VartikaSetting.on && (words.any { it == right.upadesha || it.toVarnas().let { said -> right.varnas.take(said.size) == said } })

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$sutra is asked by 8.4.42.")
}
