package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.72 द्व्यजृद्ब्राह्मणर्क्प्रथमाध्वरपुरश्चरणनामाख्याताट्ठक्: ऐष्टिक, पाशुक, चातुर्होतृक, ब्राह्मणिक, आर्चिक, प्राथमिक. */
object DvyajrdbrahmanarkprathamadhvarapurSutra : TaddhitaAffixSutra(
    "4.3.72", "द्व्यजृद्ब्राह्मणर्क्प्रथमाध्वरपुरश्चरणनामाख्याताट्ठक्",
    "इष्टि, पशु, चतुर्होतृ, पञ्चहोतृ आदि से प्रकृत अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.VYAKHYANA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("इष्टि", "पशु", "चतुर्होतृ", "पञ्चहोतृ", "ब्राह्मण", "ऋच्", "प्रथम", "अध्वर", "पुरश्चरण", "नामन्", "आख्यात", "नामाख्यात")
}
