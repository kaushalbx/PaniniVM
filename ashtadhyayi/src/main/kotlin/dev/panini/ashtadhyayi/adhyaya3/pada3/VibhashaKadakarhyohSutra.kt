package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.5 विभाषा कदाकर्ह्योः: कदा भुङ्क्ते, कदा भोक्ष्यते, कदा भोक्ता. */
object VibhashaKadakarhyohSutra : LakaraSutra(
    "3.3.5", "विभाषा कदाकर्ह्योः",
    "कदा, कर्हि के योग में भविष्यत् में लट् विकल्प से होता है।",
    setOf(Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.beside("कदा", "कर्हि")
}
