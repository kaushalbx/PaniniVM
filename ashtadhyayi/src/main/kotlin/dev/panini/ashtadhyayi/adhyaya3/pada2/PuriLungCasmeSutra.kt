package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.122 पुरि लुङ् चास्मे: वसन्तीह पुरा छात्राः, अवात्सुरिह पुरा छात्राः, अवसन्, ऊषुः; with स्म only नडेन स्म पुराधीयते. */
object PuriLungCasmeSutra : LakaraSutra(
    "3.2.122", "पुरि लुङ् चास्मे",
    "स्म-रहित पुरा के योग में अनद्यतन भूत में लुङ् और लट् विकल्प से होते हैं।",
    setOf(Lakara.LUNG, Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.kala in setOf(KriyaKala.BHUTA_ANADYATANA, KriyaKala.BHUTA_PAROKSHA) && ask.beside("पुरा") && !ask.beside("स्म")
}
