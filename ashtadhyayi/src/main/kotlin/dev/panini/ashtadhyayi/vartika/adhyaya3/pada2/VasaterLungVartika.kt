package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.core.Lakara

/** Vārttika on 3.2.110: अहमत्रावात्सम्, said in the morning by one who stayed there awake all night, though the night is not of this day. */
object VasaterLungVartika : LakaraSutra(
    "vartika:3.2.110:vasater-lung", "वसतेर्लुङ् रात्रिशेषे जागरणसंततौ वक्तव्यः",
    "रात भर जागते हुए रहने में वस् से अनद्यतन भूत में भी लुङ् होता है।",
    setOf(Lakara.LUNG),
) {
    override fun applies(ask: LakaraAsk) = VartikaSetting.on && ask.past && ask.means(LakaraArtha.RATRI_SHESHA_JAGARANA) && ask.dhatu in setOf("वस्", "वसँ", "01.1160")
}
