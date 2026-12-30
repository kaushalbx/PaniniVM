package dev.panini.ashtadhyayi

import dev.panini.analysis.SemanticRelation
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.sutra.*

/** What is meant by a particle used with a verb or a noun, as 1.4.62–1.4.98 ask it. The speaker states it. */
enum class NipataSense {
    ANUKARANA, ITIPARA, ADARA, ANADARA, BHUSHANA, PARIGRAHA, SHRADDHA_PRATIGHATA, ANUPALABDHI, UPADESHA, ANTARDHI, ATYADHANA, UPAYAMANA, BANDHANA, AUPAMYA,
    LAKSHANA, TRTIYARTHA, HINA, ADHIKA, VARJANA, MARYADA, ABHIVIDHI, ITTHAMBHUTAKHYANA, BHAGA, VIPSA, PRATINIDHI, PRATIDANA, ANARTHAKA, PUJA, ATIKRAMANA,
    PADARTHA, SAMBHAVANA, ANVAVASARGA, GARHA, SAMUCCAYA, ISHVARA,
}

/** A [word] used with the root of the id [root], or with a noun, in the [senses] stated. */
data class NipataUse(val word: String, val root: String? = null, val senses: Set<NipataSense> = emptySet()) {
    private val dhatu = root?.let(DhatuPatha::find)
    fun means(vararg any: NipataSense) = any.any { it in senses }
    /** कृञि. */
    val withKr get() = dhatu?.upadesha == "डुकृञ्"
    /** गत्यर्थवदेषु. */
    val withGoingOrSpeaking get() = dhatu != null && (dhatu.upadesha == "वदँ" || dhatu.artha.contains("गत"))
}

/** The name [samjna] that [sutra] gives a word; the word may also be without it where the sūtra is [optional]. [relations] are what it says of the noun it goes with (2.3.8–2.3.11). */
data class NipataNaming(val sutra: String, val samjna: Samjna, val optional: Boolean, val relations: Set<SemanticRelation> = emptySet())

abstract class NipataSamjnaSutra(number: String, text: String, hindi: String, private val samjna: Samjna, vibhasha: Boolean, private val holds: (NipataUse) -> Boolean) :
    PrashnaSutra<NipataUse, NipataNaming>(number, text, hindi, if (vibhasha) SutraType.VIBHASHA else SutraType.SAMJNA) {
    /** What the noun stands in to a कर्मप्रवचनीय. */
    protected open fun relations(use: NipataUse): Set<SemanticRelation> = emptySet()
    override fun matches(context: NipataUse) = (!isKrOnly || context.withKr) && holds(context)
    /** कृञि (1.4.72–1.4.79). */
    protected open val isKrOnly = false
    override fun apply(context: NipataUse) = NipataNaming(number, samjna, optional, relations(context))
}

/** 1.4.60 ff.: a word is a गति. */
abstract class GatiSamjnaSutra(number: String, text: String, hindi: String, vibhasha: Boolean = false, override val isKrOnly: Boolean = false, holds: (NipataUse) -> Boolean) :
    NipataSamjnaSutra(number, text, hindi, Samjna.GATI, vibhasha, holds)

/** 1.4.83 ff.: a word is a कर्मप्रवचनीय, and so neither उपसर्ग nor गति (1.4.1). */
abstract class KarmapravacaniyaSutra(number: String, text: String, hindi: String, vibhasha: Boolean = false, override val isKrOnly: Boolean = false, holds: (NipataUse) -> Boolean) :
    NipataSamjnaSutra(number, text, hindi, Samjna.KARMAPRAVACANIYA, vibhasha, holds)
