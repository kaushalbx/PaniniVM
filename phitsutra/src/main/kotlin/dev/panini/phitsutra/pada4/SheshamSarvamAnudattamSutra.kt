package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSutras
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.19 शेषं सर्वमनुदात्तम्: in any other word said twice the second has no accent (8.1.3), and the first keeps its own: प्रप्र, दिवेदिवे. */
object SheshamSarvamAnudattamSutra : PhitSutra(
    number = "4.19",
    text = "शेषं सर्वमनुदात्तम्",
    hindiExplanation = "और द्विरुक्ति में दूसरा पूरा अनुदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.PRAKARA !in word.arthas && PhitArtha.DVIRUKTA in word.arthas && word.half != null) PhitSutras.accentsOf(requireNotNull(word.half)).map { it.svara } else emptyList()
}
