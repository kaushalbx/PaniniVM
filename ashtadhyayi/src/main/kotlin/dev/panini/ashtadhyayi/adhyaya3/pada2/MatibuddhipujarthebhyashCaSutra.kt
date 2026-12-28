package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.188 मतिबुद्धिपूजार्थेभ्यश्च: मत, इष्ट, बुद्ध, ज्ञात, पूजित, अर्चित; and by the च रक्षित, तुष्ट, सुप्त and the others the Kāśikā lists. */
object MatibuddhipujarthebhyashCaSutra : KrtAffixSutra(
    "3.2.188", "मतिबुद्धिपूजार्थेभ्यश्च",
    "इच्छा, ज्ञान और पूजा अर्थ वाले धातुओं से वर्तमान में क्त होता है।",
    senses = setOf(DerivationalMeaning.VARTAMANA_KTA),
    affixes = listOf("क्त"),
) {
    override fun applies(it: KrtAsk) = it.sanadi == null && (it.id in roots || it.nic && it.root("पूज्", "अर्च्"))

    /** मन्, इष्, बुध्, ज्ञा, and from the Kāśikā's verse शील्, रक्ष्, क्षम्, जुष्, तुष्, हृष्, कम्, with स्वप्, शी, लिप्, तृप्. */
    private val roots by lazy {
        setOf("मनँ", "बुधँ", "ज्ञा", "शीलँ", "रक्षँ", "क्षमूँष्", "जुषीँ", "तुषँ", "हृषँ", "कमुँ", "ञिष्वपँ", "शीङ्", "लिपँ", "तृपँ").flatMap { upadesha ->
            dev.panini.dhatupatha.DhatuPatha.all.filter { it.upadesha == upadesha && it.gana != dev.panini.core.DhatuGana.CURADI }.map { it.id } }.toSet() + "06.0078"
    }
}
