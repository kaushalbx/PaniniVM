package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.19 नमोवरिवश्चित्रङः क्यच्: नमस्यति देवान्, वरिवस्यति गुरून्, चित्रीयते. */
object NamovarivashcitrangahKyacSutra : NamadhatuSutra(
    "3.1.19", "नमोवरिवश्चित्रङः क्यच्",
    "नमस्, वरिवस्, चित्र से पूजा, परिचर्या, आश्चर्य में क्यच् होता है।",
    DerivationalMeaning.NAMA_KARANA, "क्यच्",
) {
    override fun takes(stem: String, context: DerivationState) = stem in setOf("नमस्", "वरिवस्", "चित्र")

    /** चित्रङ् has the mark ङ्. */
    override fun pada(stem: String) = if (stem == "चित्र") dev.panini.core.PadaType.ATMANEPADA else super.pada(stem)
}
