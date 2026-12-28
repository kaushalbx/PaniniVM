package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.59 चवायोगे प्रथमा: गर्दभांश्च का॒लय॑ति, वीणां च वा॒द॒य॒ति॒ (Kāśikā). */
object CavayogePrathamaSutra : VakyaSvaraSutra("8.1.59", "चवायोगे प्रथमा",
    "च, वा के योग में पहला तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.firstVerb && it.verbs > 1 && it.said("च", "वा")
}
