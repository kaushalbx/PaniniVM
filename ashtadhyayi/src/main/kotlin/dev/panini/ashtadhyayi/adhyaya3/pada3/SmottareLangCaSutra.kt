package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.176 स्मोत्तरे लङ् च: मा स्म करोत्, मा स्म कार्षीत्. */
object SmottareLangCaSutra : LakaraSutra(
    "3.3.176", "स्मोत्तरे लङ् च",
    "स्म जिसके बाद हो ऐसे माङ् के योग में लङ् और लुङ् होते हैं।",
    setOf(Lakara.LANG, Lakara.LUNG),
) {
    override fun applies(ask: LakaraAsk) = ask.beside("माङ्") && ask.beside("स्म")
}
