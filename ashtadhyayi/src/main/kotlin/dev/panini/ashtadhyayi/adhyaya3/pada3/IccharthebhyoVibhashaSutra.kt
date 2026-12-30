package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.160 इच्छार्थेभ्यो विभाषा वर्तमाने: इच्छति, इच्छेत्; वष्टि, उश्यात्; कामयते, कामयेत. */
object IccharthebhyoVibhashaSutra : LakaraSutra(
    "3.3.160", "इच्छार्थेभ्यो विभाषा वर्तमाने",
    "इच्छार्थक धातुओं से वर्तमान में लिङ् विकल्प से होता है।",
    setOf(Lakara.LING), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.kala == KriyaKala.VARTAMANA && ask.dhatu in setOf("इष्", "वश्", "कम्")
}
