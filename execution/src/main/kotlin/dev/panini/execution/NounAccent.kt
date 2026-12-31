package dev.panini.execution

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.AccentedForm
import dev.panini.derivation.KrdantaEngine
import dev.panini.derivation.KrdantaSourceStem
import dev.panini.derivation.UnadiWords
import dev.panini.derivation.WordAccent
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pratipadika
import dev.panini.vyakaranam.ast.StriVikara
import dev.panini.vyakaranam.ast.TaddhitaVikara
import dev.panini.vyakaranam.ast.UnadyantaPratipadika

/**
 * The accent of the stem of a noun, for an editor to show: that of a stem taken whole by the Phiṭsūtras, from its form and its genders, and that of a root with its
 * affix by the affix. What a word means can give it another accent (फिट् 2.13 अर्ध, the equal half), and that the source does not say.
 */
object NounAccent {
    private val accents by lazy { WordAccent() }

    /** The accented forms with the sūtras that give them, the default first: घृ॒त (फिट् 1.21 घृतादीनां च). Empty where the accent is not known. */
    fun of(stem: Pratipadika): List<String> = runCatching { forms(stem) }.getOrDefault(emptyList()).map(::said).distinct()

    internal fun forms(stem: Pratipadika): List<AccentedForm> {
        val made = StatedAffixReading.words(stem)?.firstOrNull()
        return when {
            stem is KridantaPratipadika && stem.vikaras.none { it is TaddhitaVikara } ->
                (KrdantaEngine().deriveSourceStem(stem.dhatu.mulaDhatu, stem.krtPratyaya, stem.dhatu.sanadiPratyayas, stem.upasargas, future = stem.future) as? KrdantaSourceStem.Productive)?.let { accents.accented(it.derivation) }.orEmpty()
            stem is UnadyantaPratipadika && stem.vikaras.isEmpty() -> UnadiWords.accents(stem.dhatu.mulaDhatu, stem.unadiPratyaya, stem.upasargas, accents)
            stem is MulaPratipadika && stem.vikaras.all { it is StriVikara } -> whole(stem.text)
            // गर्ग + यञ्: the affix takes the accent, or leaves the stem its own.
            stem is MulaPratipadika && stem.vikaras.size == 1 && made != null ->
                if (made.sutra.startsWith(UnadiWords.SOURCE)) UnadiWords.accents(stem.text, made.affix, emptyList(), accents)
                else if (made.sutra.startsWith("3.")) accents.accented(made.derivation)
                else whole(stem.text).firstOrNull()?.let { accents.taddhita(made.stem, it.word, made.affix) }.orEmpty()
            else -> emptyList()
        }
    }

    /** The rules that go by nothing but the shape of a word (फिट् 1.1, 2.19) give way to the Uṇādi sūtra that makes it. */
    private fun whole(text: String): List<AccentedForm> {
        val told = accents.stem(text, PaninianPratipadikaLexicon.findPratipadika(text)?.linga.orEmpty())
        val general = told.firstOrNull()?.applications?.firstOrNull()?.sutra in setOf(PHIT + "1.1", PHIT + "2.19")
        return if (general) UnadiWords.accentOf(text, accents)?.let(::listOf) ?: told else told
    }

    /** 6.1.158 only leaves every other vowel low, so the rule that puts the accent there is named before it. */
    internal fun said(form: AccentedForm): String = form.marked() + (form.applications.lastOrNull { it.sutra != "6.1.158" } ?: form.applications.lastOrNull())?.let { rule ->
        " (${if (rule.sutra.startsWith(PHIT)) "फिट् " + rule.sutra.removePrefix(PHIT) + " " + rule.trace else rule.sutra + " " + runCatching { (Ashtadhyayi.requireExecutable(rule.sutra) as dev.panini.sutra.Sutra<*, *>).text }.getOrDefault("")})" }.orEmpty()

    private const val PHIT = "phit:"
}
