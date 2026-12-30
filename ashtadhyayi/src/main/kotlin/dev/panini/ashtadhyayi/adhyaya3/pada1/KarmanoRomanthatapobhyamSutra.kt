package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.15 कर्मणो रोमन्थतपोभ्यां वर्तिचरोः: रोमन्थायते गौः; तपस्यति, whose parasmaipada a vārttika gives. */
object KarmanoRomanthatapobhyamSutra : NamadhatuSutra(
    "3.1.15", "कर्मणो रोमन्थतपोभ्यां वर्तिचरोः",
    "रोमन्थ से जुगाली और तपस् से आचरण में क्यङ् होता है।",
    DerivationalMeaning.VARTI_CARANA, "क्यङ्",
) {
    override fun takes(stem: String, context: DerivationState) = stem in setOf("रोमन्थ", "तपस्")

    override fun pada(stem: String) = if (stem == "तपस्") dev.panini.core.PadaType.PARASMAIPADA else super.pada(stem)
}
