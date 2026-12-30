package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.9 लिङ् चोर्ध्वमौहूर्तिके: ऊर्ध्वं मुहूर्तादुपाध्यायश्चेदागच्छेत्, आगच्छति, आगमिष्यति, आगन्ता. */
object LingCordhvamauhurtikeSutra : LakaraSutra(
    "3.3.9", "लिङ् चोर्ध्वमौहूर्तिके",
    "मुहूर्त के बाद की ऐसी क्रिया से लिङ् और लट् विकल्प से होते हैं।",
    setOf(Lakara.LING, Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.means(LakaraArtha.LODARTHA_LAKSHANA) && ask.means(LakaraArtha.URDHVA_MAUHURTIKA)
}
