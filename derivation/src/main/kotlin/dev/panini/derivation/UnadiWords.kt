package dev.panini.derivation

import dev.panini.dhatupatha.Dhatu
import dev.panini.unadipatha.UnadiDerivationEngine
import dev.panini.unadipatha.UnadiPatha
import dev.panini.unadipatha.UnadiSutra
import dev.panini.unadipatha.UnadiWord

/** The words the Uṇādi sūtras make from a root that a writer names, as [StatedAffixes] gives those of the Aṣṭādhyāyī: डुकृञ् + मनिन् is कर्मन् (4.144). */
object UnadiWords {
    /** Stands before the number of an Uṇādi sūtra, whose 1.1 is not that of the Aṣṭādhyāyī. */
    const val SOURCE = "उणादि "

    private val all: List<Pair<UnadiSutra, UnadiWord>> by lazy { UnadiPatha.sutras.flatMap { sutra -> sutra.words.map { sutra to it } } }

    private fun Dhatu.named(text: String) = upadesha == text || sourceSurface == text

    /**
     * The words of the root [dhatu], one for each sūtra and form, with the affix [affix] where one is given. What a sūtra asks to stand before the root has to stand there,
     * as [upasargas] or as [upapada]: वचँ takes ञुण् only after कृक (1.6 कृकवाकु).
     */
    fun of(dhatu: String, affix: String? = null, upasargas: List<String> = emptyList(), upapada: String? = null): List<StatedWord> {
        val before = upapada ?: upasargas.joinToString("").ifEmpty { null }
        return all.filter { (_, word) -> word.root.named(dhatu) && sameBefore(word.before, before) }
            .filter { (sutra, word) -> affix == null || sutra.match(word).pratyaya == affix }
            .distinctBy { (sutra, word) -> sutra.number to word.form }
            .map { (sutra, word) ->
                // 3.3.1 उणादयो बहुलम् has संज्ञायाम् with it: such a word is a name.
                StatedWord(word.form, sutra.match(word).pratyaya, SOURCE + sutra.number, DerivationalMeaning.KARTR, UnadiDerivationEngine.derive(sutra, word), senseName = "संज्ञा", lingas = word.lingas)
            }
    }

    /** नञ् is अ or अन्; दुस् and a prefix whose vowel the sūtra lengthens (नीलङ्गु 1.36) are the same words before the root. */
    private fun sameBefore(asked: String?, written: String?): Boolean = asked == written || asked != null && written != null &&
        (asked in setOf("अ", "अन्") && written in setOf("नञ्", "न", "अ") || asked == "दु" && written in setOf("दुस्", "दुर्") || asked == "नी" && written == "नि" ||
            asked == "कि" && written == "किम्" || asked == "पुरू" && written == "पुरु" || asked == "आ" && written == "आङ्")

    /** The accents of the first word that [of] gives, by its affix. */
    fun accents(dhatu: String, affix: String, upasargas: List<String>, by: WordAccent): List<AccentedForm> = of(dhatu, affix, upasargas).firstOrNull()?.let { said ->
        all.firstOrNull { (sutra, word) -> SOURCE + sutra.number == said.sutra && word.form == said.stem }?.let { (sutra, word) -> by.unadi(sutra, word) } }.let(::listOfNotNull)

    /** The accent of [stem] where the Uṇādi sūtras make it and all that do agree on it, else null: ओ॒द॒न by युच्. */
    fun accentOf(stem: String, by: WordAccent): AccentedForm? = all.filter { (_, word) -> word.form == stem }.map { (sutra, word) -> by.unadi(sutra, word) }
        .takeIf { found -> found.isNotEmpty() && null !in found && found.distinctBy { it?.word }.size == 1 }?.first()

    /** The sūtras that teach [affix]. */
    fun teaching(affix: String): List<UnadiSutra> = UnadiPatha.sutras.filter { sutra -> sutra.words.any { sutra.match(it).pratyaya == affix } }

    /** The text of the sūtra that [StatedWord.sutra] names, or null where it names one of the Aṣṭādhyāyī. */
    fun sutraText(number: String): String? = if (!number.startsWith(SOURCE)) null else texts[number.removePrefix(SOURCE)]
    private val texts by lazy { UnadiPatha.sutras.associate { it.number to it.text } }
}
