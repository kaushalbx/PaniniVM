package dev.panini.ashtadhyayi.vartika.adhyaya2.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 2.4.26: प्राप्तजीविक, आपन्नजीविक, अलंजीविक: the gender is that of the person, and not of जीविका. */
object DvigupraptapannaPratishedhaVartika : SamasaVidhiSutra(
    "vartika:2.4.26:dvigupraptapanna", "द्विगुप्राप्तापन्नालंपूर्वगतिसमासेषु प्रतिषेधो वक्तव्यः",
    "प्राप्त, आपन्न और अलम् पूर्वपद वाले तत्पुरुष में उत्तरपद का लिङ्ग नहीं होता।",
    setOf(SamasaType.TATPURUSA), priority = 60,
) {
    /** 1.2.44 asks it too, for the last member stays in its own case and is shortened. */
    internal fun names(context: SamasaRuleContext) = dev.panini.ashtadhyayi.vartika.VartikaSetting.on && context.samasaType == SamasaType.TATPURUSA && context.padas.size == 2 && when (context.purvaPada.upadesha) {
        "प्राप्त", "आपन्न" -> context.uttaraPada.vibhakti == Vibhakti.DVITIYA
        "अलम्" -> context.uttaraPada.vibhakti == Vibhakti.CHATURTHI
        else -> false
    }

    override fun applies(context: SamasaRuleContext) = names(context)

    override fun apply(context: SamasaRuleContext) = formed(context, linga = context.outputLinga ?: Linga.PUMS)
}
