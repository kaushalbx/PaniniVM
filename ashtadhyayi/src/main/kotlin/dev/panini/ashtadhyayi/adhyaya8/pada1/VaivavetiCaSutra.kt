package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.64 वैवावेति च च्छन्दसि: अह॑र्वै दे॒वाना॒मासी॒त्; अ॒यं वाव हस्त॒ आसी॑त् (Kāśikā). */
object VaivavetiCaSutra : VakyaSvaraSutra("8.1.64", "वैवावेति च च्छन्दसि",
    "वेद में वै, वाव के योग में पहला तिङन्त विकल्प से अनुदात्त नहीं होता।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.chandas && it.firstVerb && it.said("वै", "वाव")
}
