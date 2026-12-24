package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/**
 * 6.3.92 विष्वग्देवयोश्च टेरद्र्यञ्चतौ वप्रत्यये: before अञ्च् with its zero affix the टि of विष्वच्, देव or a pronoun is अद्रि: विष्वद्र्यङ्, देवद्र्यङ्, तद्र्यङ्, यद्र्यङ्;
 * but अश्वाची, विष्वग्युक् (Kāśikā).
 */
object VishvagdevayoshCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.92",
    text = "विष्वग्देवयोश्च टेरद्र्यञ्चतौ वप्रत्यये",
    hindiExplanation = "वप्रत्ययान्त अञ्च् परे रहते विष्वच्, देव और सर्वनाम के टि को अद्रि होता है: विष्वद्र्यङ्, तद्र्यङ्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630092,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    /** विष्वच्, देव, and the pronouns of सर्वादि that stand before अञ्च्. */
    val purvapadas = setOf("विष्वच्", "देव", "सर्व", "विश्व", "अन्य", "त्यद्", "तद्", "यद्", "एतद्", "अदस्", "किम्")

    /** The word with अद्रि for its टि, the part from its last vowel on (1.1.64): विष्वद्रि, तद्रि. */
    fun adri(word: String): String {
        val sounds = word.toVarnas()
        return (sounds.take(sounds.indexOfLast { it is Svara }) + "अद्रि".toVarnas()).toDevanagari()
    }

    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) && context.purvaPada.upadesha in purvapadas && context.uttaraPada.upadesha == "अञ्च्"

    override fun apply(context: SamasaRuleContext) = substitution(context, adri(context.purvaPada.upadesha), "6.3.92")
}
