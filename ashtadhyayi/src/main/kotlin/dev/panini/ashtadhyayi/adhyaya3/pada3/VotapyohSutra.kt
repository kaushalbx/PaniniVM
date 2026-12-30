package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.141 वोताप्योः: up to 3.3.151 the लृङ् of 3.3.140 is optional: कथं नाम तत्रभवान् वृषलमयाजयिष्यत्, याजयेत्. */
object VotapyohSutra : LakaraAdhikaraSutra("3.3.141", "वोताप्योः", "३.३.१५२ से पहले तक भूत में लृङ् विकल्प से होता है।", 330151) {
    override fun matches(context: LakaraAsk) = context.past && context.means(LakaraArtha.KRIYATIPATTI)
}
