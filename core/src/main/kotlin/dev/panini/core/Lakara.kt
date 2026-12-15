package dev.panini.core

/** The ten lakāras, retaining their grammatical upadeśa forms. */
enum class Lakara(val upadesha: String) {
    LAT("लट्"),
    LIT("लिट्"),
    LUT("लुट्"),
    LRT("लृट्"),
    LET("लेट्"),
    LOT("लोट्"),
    LANG("लङ्"),
    LING("लिङ्"),
    LUNG("लुङ्"),
    LRNG("लृङ्");

    /** 3.3.161 विधिनिमन्त्रणामन्त्रणाधीष्टसम्प्रश्नप्रार्थनेषु लिङ्, 3.3.162 लोट् च: both command an action. */
    val commands: Boolean get() = this == LOT || this == LING

    companion object {
        private val upadeshaMap = entries.associateBy { it.upadesha }
        fun fromUpadesha(value: String) = upadeshaMap[value] ?: error("अज्ञातः लकारः: $value")
    }
}
