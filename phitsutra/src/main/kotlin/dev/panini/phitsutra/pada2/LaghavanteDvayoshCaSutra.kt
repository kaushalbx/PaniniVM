package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.19 लघावन्ते द्वयोश्च बह्वषो गुरुः: in a word of more than two vowels that ends in one light vowel or in two, the heavy one: कल्याण, कोलाहल. Of several heavy vowels it is the one before those light ones, as कल्याण shows. कोलाहल also shows that 2.25 is not for a word with such a vowel. */
object LaghavanteDvayoshCaSutra : PhitSutra(
    number = "2.19",
    text = "लघावन्ते द्वयोश्च बह्वषो गुरुः",
    hindiExplanation = "अन्त में एक या दो लघु हों तो बहुत स्वरों वाले शब्द का गुरु स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.guruBeforeLaghu != null) listOf(word.at(requireNotNull(word.guruBeforeLaghu))) else emptyList()

    override fun bars(word: PhitWord): Set<String> = if (word.guruBeforeLaghu != null) setOf("2.25") else emptySet()
}
