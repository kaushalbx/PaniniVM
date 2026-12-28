package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.56 यद्धितुपरं छन्दसि: इन्द॑वो वामु॒शन्ति॒ हि. No other of these words counts there when it stands after the verb (Kāśikā). */
object YaddhituparamChandasiSutra : VakyaSvaraSutra("8.1.56", "यद्धितुपरं छन्दसि",
    "वेद में यत्, हि, तु जिसके परे हों वह तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.chandas && (it.next("हि", "तु") || it.next?.let(it::yadvrtta) == true)
}
