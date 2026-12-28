package dev.panini.derivation

import dev.panini.ganapatha.SvaradiGana

/** The members of the स्वरादि gaṇa that end in स् or र्, whose visarga has that source: all of them, not a choice. */
object DeclaredSvaradiAvyayas {
    val upadeshas: List<String> = SvaradiGana.members.filter { !it.isInstruction && !it.isVartika }.map { (it.upadesha ?: it.text).trim() }
        .filter { it.endsWith("स्") || it.endsWith("र्") }.filter(SvaradiGana::contains).distinct()

    val source: String = SvaradiGana.sourceUrl
}
