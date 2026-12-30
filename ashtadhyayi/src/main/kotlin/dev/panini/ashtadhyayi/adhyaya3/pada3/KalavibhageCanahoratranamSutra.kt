package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.137 कालविभागे चानहोरात्राणाम्: योऽयं संवत्सर आगामी तत्र यदवरमाग्रहायण्यास्तत्र युक्ता अध्येष्यामहे; but योऽयं मास आगामी तस्य योऽवरः पञ्चदशरात्रस्तत्र युक्ता अध्येतास्महे. */
object KalavibhageCanahoratranamSutra : LakaraNishedhaSutra(
    "3.3.137", "कालविभागे चानहोरात्राणाम्",
    "काल की सीमा के इधर के भाग में, अहोरात्र के विभाग को छोड़, लुट् नहीं होता।",
    setOf(Lakara.LUT),
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.means(LakaraArtha.MARYADA_AVARA) && ask.means(LakaraArtha.KALA_VIBHAGA) && !ask.means(LakaraArtha.AHORATRA)
}
