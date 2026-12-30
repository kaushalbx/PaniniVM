package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.143 विभाषा कथमि लिङ् च: कथं नाम तत्रभवान् वृषलं याजयेत्, याजयति; and the lakāra of the time beside them. */
object VibhashaKathamiLingCaSutra : LakaraSutra(
    "3.3.143", "विभाषा कथमि लिङ् च",
    "निन्दा में कथम् के योग में लिङ् और लट् विकल्प से होते हैं।",
    setOf(Lakara.LING, Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.GARHA) && ask.beside("कथम्")
}
