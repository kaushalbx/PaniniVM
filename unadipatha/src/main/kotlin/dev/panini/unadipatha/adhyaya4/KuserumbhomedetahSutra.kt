package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.106 कुसेरुम्भोमेदेताः: कुसुम्भ, कुसुम, कुसीद, कुसित. */
object KuserumbhomedetahSutra : UnadiShabdaSutra(
    number = "4.106", text = "कुसेरुम्भोमेदेताः", pratyaya = "उम्भ, उम, ईद, इत", surface = "उम्भ",
    note = "उम्भ, उम, ईद और इत होते हैं; गुण नहीं होता।",
    words = listOf(
        UnadiWord("04.0125", "कुस्", "कुसुम्भ", "कुसुम्भ", setOf(Linga.NAPUMSAKA), affix = UnadiRootPratyaya("उम्भ", "उम्भ"), barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("04.0125", "कुस्", "कुसुम", "फूल", setOf(Linga.NAPUMSAKA), affix = UnadiRootPratyaya("उम", "उम"), barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("04.0125", "कुस्", "कुसीद", "ब्याज", setOf(Linga.NAPUMSAKA), affix = UnadiRootPratyaya("ईद", "ईद"), barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("04.0125", "कुस्", "कुसित", "एक देश", setOf(Linga.PUMS), affix = UnadiRootPratyaya("इत", "इत"), barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
