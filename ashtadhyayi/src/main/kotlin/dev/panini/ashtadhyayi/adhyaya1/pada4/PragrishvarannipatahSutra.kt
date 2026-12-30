package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.56 प्राग्रीश्वरान्निपाताः: from here to 1.4.97 the words named are निपात. */
object PragrishvarannipatahSutra : PrashnaSutra<Int, Samjna>("1.4.56", "प्राग्रीश्वरान्निपाताः",
    "यहाँ से अधिरीश्वरे तक निपात संज्ञा का अधिकार है।", SutraType.ADHIKARA, SutraAction.ADHIKARA, SutraRole.Adhikara(140098)) {
    /** [context] is the order number of a sūtra. */
    override fun matches(context: Int) = context in 140057..140098

    override fun apply(context: Int) = Samjna.NIPATA
}
