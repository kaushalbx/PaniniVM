package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.108 सुविदेः कत्रः: सुविदत्र. */
object SuvidehKatrahSutra : UnadiShabdaSutra(
    number = "3.108", text = "सुविदेः कत्रः", pratyaya = "कत्र", surface = "अत्र",
    itMarkers = setOf(ItMarker.KIT),
    note = "सु उपपद रहते।",
    words = listOf(
        UnadiWord("02.0059", "विद्", "सुविदत्र", "कुटुम्ब", setOf(Linga.NAPUMSAKA), before = "सु"),
    ),
)
