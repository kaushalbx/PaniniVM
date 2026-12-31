package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.2 पाटलापालङ्काम्बासागरार्थानाम्: words that mean pāṭalā, apālaṅka, mother or sea: पाटला, आरग्वध, माता, समुद्र. The speaker states the sense. */
object PatalaApalankaSutra : PhitSutra(
    number = "1.2",
    text = "पाटलापालङ्काम्बासागरार्थानाम्",
    hindiExplanation = "पाटला, अपालङ्क, अम्बा और सागर के अर्थ वाले शब्द अन्तोदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.PATALA_APALANKA_AMBA_SAGARA in word.arthas) listOf(word.at(word.last)) else emptyList()
}
