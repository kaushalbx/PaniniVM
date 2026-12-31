package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.111 अनुप्रवचनादिभ्यश्छः: अनुप्रवचनीय, उत्थापनीय; by the vārttika स्वर्ग्य, यशस्य, आयुष्य, काम्य, धन्य.
 *
 * Vārttika: `PunyahavacanadibhyoLugVartika`.
 */
object AnupravacanadibhyashChahSutra : TaddhitaAffixSutra(
    "5.1.111", "अनुप्रवचनादिभ्यश्छः",
    "अनुप्रवचनादि से प्रयोजन अर्थ में छ, और वार्तिक से स्वर्गादि से यत् होता है।",
    setOf(DerivationalMeaning.PRAYOJANA), listOf("छ"),
) {
    private fun heaven(stem: DerivationTerm) = stem.isIn("स्वर्ग", "यशस्", "आयुस्", "काम", "धन")
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अनुप्रवचन", "उत्थापन", "प्रवेशन", "अनुप्रवेशन", "उपस्थापन", "संवेशन", "अनुवेशन", "अनुवचन", "अनुवादन", "अनुवासन", "आरम्भण", "आरोहण", "प्ररोहण", "अन्वारोहण") || heaven(stem)
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (heaven(stem)) "यत्" else "छ")
}
