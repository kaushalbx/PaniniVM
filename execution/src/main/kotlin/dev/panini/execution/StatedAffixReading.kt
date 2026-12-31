package dev.panini.execution

import dev.panini.core.ItMarker
import dev.panini.core.KrtAffix
import dev.panini.core.Linga
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.DerivationalMeaning
import dev.panini.derivation.SenseNames
import dev.panini.derivation.StatedAffixes
import dev.panini.derivation.StatedWord
import dev.panini.derivation.StriPratyayaEngine
import dev.panini.derivation.StriPratyayaRequest
import dev.panini.derivation.UnadiWords
import dev.panini.derivation.NominalStemFormation
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pratipadika
import dev.panini.vyakaranam.ast.PratipadikaVikara
import dev.panini.vyakaranam.ast.StriVikara
import dev.panini.vyakaranam.ast.SamasaPratipadika
import dev.panini.vyakaranam.ast.TaddhitaVikara
import dev.panini.vyakaranam.ast.UnadyantaPratipadika

/** A word written as a stem, or a root, and an affix that a sūtra gives it: गर्ग + यञ् (4.1.105), कुम्भ-डुकृञ् + अण् (3.2.1). */
object StatedAffixReading {
    /** The affixes with a reading of their own in the language: records, degrees, parts, tens and measures. */
    private val ownReading = setOf("मतुप्", "वतुप्", "मत्", "वत्", "तरप्", "तमप्", "चरट्", "तयप्", "तसिल्", "दा", "धा")

    /** The words the sūtras give, empty where none gives the affix; null where [stem] is not of this kind. */
    fun words(stem: Pratipadika): List<StatedWord>? = when (stem) {
        is SamasaPratipadika -> upapada(stem)
        is KridantaPratipadika -> if (KrtAffix.fromUpadesha(stem.krtPratyaya) in productive || stem.krtPratyaya in unread || !taught(stem.krtPratyaya)) null else root(stem, null)
        is UnadyantaPratipadika -> UnadiWords.of(stem.dhatu.mulaDhatu, stem.unadiPratyaya, stem.upasargas).let { words -> if (words.isEmpty() || stem.vikaras.none { it is TaddhitaVikara && it.pratyaya !in ownReading }) words else built(words.first().stem, stem.vikaras) }
        is MulaPratipadika -> stem.vikaras.takeIf { all -> all.any { it is TaddhitaVikara } && all.none { it is TaddhitaVikara && it.pratyaya in ownReading } }?.let { all -> built(stem.text, all) }
        else -> null
    }

    /** Each affix is put after what the ones before it made: गर्ग + यञ् + फक्, विनत + टाप् + ढक्. A feminine affix at the end is left to the declension. */
    private fun built(text: String, vikaras: List<PratipadikaVikara>): List<StatedWord> {
        var stems = listOf(Made(text, if (PaninianPratipadikaLexicon.findPratipadika(text)?.stemFormation == NominalStemFormation.AP) setOf("टाप्") else emptySet()))
        var words = emptyList<StatedWord>()
        for (vikara in vikaras.dropLastWhile { it is StriVikara }) {
            if (vikara is StriVikara) {
                val samjna = feminineAffix(vikara.pratyaya) ?: return emptyList()
                stems = stems.mapNotNull { feminine(it, samjna, vikara.pratyaya) }.distinct()
            } else if (vikara is TaddhitaVikara) {
                words = stems.flatMap { StatedAffixes.taddhita(it.stem, vikara.pratyaya, it.making, vikara.artha?.let(SenseNames::named), it.said) }
                if (words.isEmpty() && vikaras.size == 1 && vikara.artha == null && isRoot(text)) words = StatedAffixes.krt(text, vikara.pratyaya)
                stems = words.map { Made(it.stem, setOf(it.affix), if (bringsVrddhi(it)) setOf(DerivationalEnvironment.VRDDHI_NIMITTA_TADDHITA) else emptySet()) }.distinct()
                    // The sense not being stated, that in which the feminine is kept is taken first.
                    .sortedBy { it.said.isEmpty() }
            }
        }
        return words
    }

    /** A stem on the way, the affixes it has and what they tell of it. */
    private data class Made(val stem: String, val making: Set<String>, val said: Set<DerivationalEnvironment> = emptySet())

    private val ordinals by lazy { dev.panini.sankhya.SankhyaGenerator().let { all -> (4L..100L).map { all.ordinal(it).final.surface }.toSet() } }

    /** The affix written tells which sūtra is meant: ङीष् after उ is that of a quality (4.1.44, पट्वी), and one that no other sūtra gives is that of a class (4.1.63, कठी). */
    private fun feminine(made: Made, samjna: Samjna, upadesha: String): Made? {
        // An ordinal from चतुर्थ on is made with डट् (5.2.48), though written whole: पञ्चमी (4.1.15).
        val making = made.making.ifEmpty { if (made.stem in ordinals) setOf("डट्") else emptySet() }
        fun derived(vararg said: DerivationalEnvironment) =
            runCatching { StriPratyayaEngine().derive(StriPratyayaRequest(made.stem, samjna, sourceSuffixUpadeshas = making, environments = setOf(*said))).final.surface }.getOrNull()
        val known = made.said + DerivationalEnvironment.STRYANTA
        return (derived() ?: derived(DerivationalEnvironment.GUNA_VACANA))?.let { Made(it, setOf(upadesha), known) } ?: derived(DerivationalEnvironment.JATI)?.let { Made(it, setOf(upadesha), known + DerivationalEnvironment.JATI) }
    }

    /** 6.3.39 वृद्धिनिमित्तस्य च तद्धितस्यारक्तविकारे: the affix has ञ्, ण् or क् as its marker (7.2.117, 7.2.118), and the word is neither what is dyed nor what is made of a thing. */
    private fun bringsVrddhi(word: StatedWord) = word.sutra.first() in '4'..'5' && word.sense != DerivationalMeaning.RAKTA && word.sense != DerivationalMeaning.VIKARA &&
        word.derivation.applications.any { step -> step.after.terms.any { term -> term.upadesha == word.affix && listOf(ItMarker.NYIT, ItMarker.NIT, ItMarker.KIT).any(term::hasEffectiveMarker) } }

    fun feminineAffix(upadesha: String): Samjna? = when (upadesha) {
        "टाप्" -> Samjna.TAP
        "ङीप्" -> Samjna.NIP
        "ङीष्" -> Samjna.NIS
        "ङीन्" -> Samjna.NIN
        else -> null
    }

    /** Affixes that go after any root, which are derived from the root alone. */
    private val productive = setOf(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KVASU, KrtAffix.TAVYAT, KrtAffix.ANIYAR, KrtAffix.YAT, KrtAffix.NYAT, KrtAffix.SHATR, KrtAffix.SHANAC,
        KrtAffix.GHAN, KrtAffix.LYUT, KrtAffix.NVUL, KrtAffix.TRC, KrtAffix.KHAL, KrtAffix.KVIP, KrtAffix.KTIN, KrtAffix.AP)

    /** Accepted in the source for long and read as written: names of affixes that no sūtra teaches in this form. */
    private val unread = setOf("णिन्", "इन्", "अनिन्", "ति", "त्र", "उक्")

    private val krtTaught by lazy { dev.panini.ashtadhyayi.Ashtadhyayi.executableSutras.filterIsInstance<dev.panini.ashtadhyayi.KrtAffixSutra>().flatMap { it.affixes }.map(::plain).toSet() }
    private fun plain(affix: String) = affix.replace("ँ", "")
    private fun taught(affix: String) = plain(affix) in krtTaught
    private fun isRoot(text: String) = DhatuPatha.find(text) != null || DhatuPatha.all.any { it.upadesha == text || it.sourceSurface == text }

    /** An upapada and a root with its affix, written with a hyphen (2.2.19): कुम्भ-डुकृञ् + अण्. */
    private fun upapada(samasa: SamasaPratipadika): List<StatedWord>? {
        if (samasa.angas.size != 2) return null
        val before = (samasa.angas.first().pratipadika as? MulaPratipadika)?.takeIf { it.vikaras.isEmpty() }?.text ?: return null
        return when (val last = samasa.angas.last().pratipadika) {
            is UnadyantaPratipadika -> UnadiWords.of(last.dhatu.mulaDhatu, last.unadiPratyaya, last.upasargas, before)
            is KridantaPratipadika -> if (taught(last.krtPratyaya)) root(last, before)?.ifEmpty { null } else null
            // अण् and क after a root are read as taddhitas by the grammar of the source, which does not know roots from stems.
            is MulaPratipadika -> last.vikaras.singleOrNull()?.takeIf { it is TaddhitaVikara && isRoot(last.text) }?.let { StatedAffixes.krt(last.text, (it as TaddhitaVikara).pratyaya, upapada = before) }
            else -> null
        }
    }

    private fun root(stem: KridantaPratipadika, before: String?): List<StatedWord>? =
        if (stem.dhatu.sanadiPratyayas.any { it != "णिच्" }) null
        else StatedAffixes.krt(stem.dhatu.mulaDhatu, stem.krtPratyaya, stem.upasargas, before, nic = stem.dhatu.sanadiPratyayas.isNotEmpty())

    /** The gender a word has from its affix: a noun of state in त्व or ष्यञ् is neuter, in तल् or क्तिन् feminine, in इमनिच् masculine. */
    fun linga(word: StatedWord): Linga? = when {
        plain(word.affix) == "तल्" || word.sense == DerivationalMeaning.STRI_BHAVA -> Linga.STRI
        plain(word.affix) == "इमनिच्" -> Linga.PUMS
        word.affix == "त्व" || word.affix == "ष्यञ्" -> Linga.NAPUMSAKA
        else -> null
    }

    /** 4.1.15 टिड्ढाणञ्… and 4.1.41 षिद्गौरादिभ्यश्च name the affixes whose words take ङीप् and ङीष्; the rest take टाप् (4.1.4). */
    fun feminineSamjna(word: StatedWord): Samjna = when (val affix = plain(word.affix)) {
        "अण्", "अञ्", "द्वयसच्", "दघ्नच्", "मात्रच्", "तयप्", "ठक्", "ठञ्", "कञ्", "क्वरप्", "ट्युल्", "ण्युट्", "टक्", "ढक्", "ढञ्" -> Samjna.NIP
        "विनि", "मिनि", "इनि", "णिनि", "घिनुण्", "तृन्", "ईयसुन्" -> Samjna.NIP
        else -> if (affix.startsWith("ष्")) Samjna.NIS else Samjna.TAP
    }
}
