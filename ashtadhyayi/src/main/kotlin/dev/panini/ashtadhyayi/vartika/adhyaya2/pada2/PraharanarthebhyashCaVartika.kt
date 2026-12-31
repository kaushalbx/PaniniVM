package dev.panini.ashtadhyayi.vartika.adhyaya2.pada2

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 2.2.36: अस्युद्यत, दण्डपाणि, against 2.2.35 and 2.2.36. */
object PraharanarthebhyashCaVartika : SamasaVidhiSutra(
    "vartika:2.2.36:praharanarthebhyah", "प्रहरणार्थेभ्यश्च परे निष्ठासप्तम्यौ भवत इति वक्तव्यम्",
    "शस्त्रवाची शब्द के बाद निष्ठान्त और सप्तम्यन्त पद आते हैं।",
    setOf(SamasaType.BAHUVRIHI), priority = 60,
) {
    private val weapons = setOf("असि", "दण्ड", "चक्र", "वज्र", "शूल", "खड्ग", "गदा", "धनुस्", "मुसल", "पाश", "परशु", "शस्त्र")

    fun ordered(context: SamasaRuleContext): List<SamasaPada>? {
        if (context.samasaType != SamasaType.BAHUVRIHI || context.padas.size != 2) return null
        val weapon = context.padas.singleOrNull { it.upadesha in weapons } ?: return null
        val other = context.padas.single { it !== weapon }
        return listOf(weapon, other).takeIf { other.vibhakti == Vibhakti.SAPTAMI || other.krtAffix in setOf(KrtAffix.KTA, KrtAffix.KTAVATU) }
    }

    override fun applies(context: SamasaRuleContext) = ordered(context) != null
}
