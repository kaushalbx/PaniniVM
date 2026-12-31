package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.220 वहिहाधाञ्भ्यश्छन्दसि: वाहस्, विहायस्, विश्वधायस्. */
object VahihadhanbhyashchandasiSutra : UnadiShabdaSutra(
    number = "4.220", text = "वहिहाधाञ्भ्यश्छन्दसि", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.NIT, ItMarker.N),
    note = "वेद में; आकारान्त को युक् ७.३.३३ से होता है।",
    words = listOf(
        UnadiWord("01.1159", "वह्", "वाहस्", "ले जाने वाला", setOf(Linga.PUMS)),
        UnadiWord("03.0009", "हा", "विहायस्", "महान्, आकाश", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "हा", before = "वि"),
        UnadiWord("03.0011", "धा", "विश्वधायस्", "सब का पोषक", setOf(Linga.PUMS), before = "विश्व"),
    ),
)
