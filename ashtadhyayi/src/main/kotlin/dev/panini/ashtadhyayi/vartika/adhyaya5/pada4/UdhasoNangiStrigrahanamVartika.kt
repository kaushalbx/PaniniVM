package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 5.4.131: कुण्डोध्नी of a cow, but घटोधो धैनुकम्. */
object UdhasoNangiStrigrahanamVartika : SamasaVidhiSutra(
    "vartika:5.4.131:udhaso-nangi", "ऊधसोऽनङि स्त्रीग्रहणं कर्तव्यम्",
    "अनङ् केवल स्त्रीलिङ्ग में होता है।",
    setOf(SamasaType.BAHUVRIHI),
) {
    internal fun allows(context: SamasaRuleContext) = !VartikaSetting.on || context.outputLinga == null || context.outputLinga == Linga.STRI

    /** 5.4.131 asks it. */
    override fun applies(context: SamasaRuleContext) = false
}
