package dev.panini.ashtadhyayi.vartika

/**
 * Whether the vārttikas are asked. They are, unless the program is started with `-Dpanini.vartikas=off` or with PANINI_VARTIKAS=off in its environment (`--sutras-only` of the
 * command line does the former): then only what Pāṇini's own sūtras give is derived, so हिम takes no यप् (हिम्य, a vārttika on 5.2.120). It is fixed when the grammar is first
 * loaded, since what is derived once is kept.
 */
object VartikaSetting {
    const val PROPERTY = "panini.vartikas"
    val on: Boolean = (System.getProperty(PROPERTY) ?: System.getenv("PANINI_VARTIKAS")) != "off"
}
