package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.164 लिङ् चोर्ध्वमौहूर्तिके: ऊर्ध्वं मुहूर्ताद् भवान् खलु कटं कुर्यात्, करोतु, भवता कटः कर्तव्यः. */
object LingCordhvaPraishaSutra : LakaraSutra(
    "3.3.164", "लिङ् चोर्ध्वमौहूर्तिके",
    "प्रेरणा आदि में मुहूर्त के बाद की क्रिया से लिङ् भी होता है।",
    setOf(Lakara.LING, Lakara.LOT), krts = setOf("तव्यत्", "अनीयर्", "यत्", "ण्यत्", "क्यप्"),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.PRAISHA) && ask.means(LakaraArtha.URDHVA_MAUHURTIKA)
}
