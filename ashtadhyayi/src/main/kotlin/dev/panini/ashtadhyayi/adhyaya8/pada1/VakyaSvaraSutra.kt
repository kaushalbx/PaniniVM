package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.sutra.*

/** What a rule of 8.1 does to the word: takes its accent, keeps it, puts another form for it, or settles whether a vocative counts. */
enum class VakyaKarya { NIGHATA, RAKSHA, ADESHA, GANANA }

/** The questions 8.1.17–8.1.74 ask about a word and the sentence around it. */
class VakyaAsk(val step: VakyaStep) {
    val words = step.words
    val word = words[step.at]
    fun says(sense: VakyaSense) = sense in step.senses
    val chandas = says(VakyaSense.CHANDAS)

    /** The words before this one, without the vocatives that count as absent (8.1.72). */
    val before = words.take(step.at).filterIndexed { i, _ -> i !in step.absent }
    val after = words.drop(step.at + 1)
    val previous = before.lastOrNull()
    val next = after.firstOrNull()
    val afterGati = words.getOrNull(step.at - 1)?.kind == VakyaWordKind.GATI
    private val beforeGati = before.dropLastWhile { it.kind == VakyaWordKind.GATI }

    /** पदात् … अपादादौ (8.1.17, 8.1.18). */
    val afterPada = previous != null && !word.padadi
    val tin = word.kind == VakyaWordKind.TINANTA
    /** 8.1.28 would take the verb's accent. */
    val falls = tin && afterPada && previous?.kind != VakyaWordKind.TINANTA
    val firstVerb = tin && words.take(step.at).none { it.kind == VakyaWordKind.TINANTA }
    val verbs = words.count { it.kind == VakyaWordKind.TINANTA }

    fun said(vararg stems: String) = words.withIndex().any { (i, w) -> i != step.at && w.stem in stems }

    /** One of these goes with the verb (युक्त). In the Veda one after the verb does not count (8.1.56). */
    fun yukta(vararg stems: String): Boolean = words.withIndex().any { (i, w) -> i != step.at && w.stem in stems && goesWith(i) && (i < step.at || !chandas) }

    /** The particle or form of यद् at [i] goes with this verb. */
    fun goesWith(i: Int): Boolean {
        val stated = words[i].withVerb
        if (stated != null) return stated == step.at
        val following = (i + 1..words.lastIndex).firstOrNull { words[it].kind == VakyaWordKind.TINANTA }
        return step.at == (following ?: (i - 1 downTo 0).firstOrNull { words[it].kind == VakyaWordKind.TINANTA })
    }

    /** One of these stands right before the word. */
    fun next(vararg stems: String) = next?.stem in stems
    fun anantara(vararg stems: String) = previous?.stem in stems
    /** Only a gati stands between. */
    fun anantaraButGati(vararg stems: String) = afterGati && beforeGati.lastOrNull()?.stem in stems
    /** अपूर्वम्: it is the first word of the sentence. */
    fun apurva(vararg stems: String) = before.firstOrNull()?.stem in stems

    /** A verb of going in लोट् stands before this one (8.1.51). वह् and या are taken as such by the Kāśikā's examples. */
    val gatyarthaLot = words.take(step.at).any { it.kind == VakyaWordKind.TINANTA && it.lakara == Lakara.LOT && it.dhatuId?.let(::gatyartha) == true } &&
        !says(VakyaSense.KARAKA_SARVANYAT)

    private fun gatyartha(id: String) = dev.panini.dhatupatha.DhatuPatha.find(id)?.let { it.artha.contains("गतौ") || it.derivationalSurface in setOf("वह्", "या") } == true

    /** After a word of praise of काष्ठादि (8.1.67), a gati between them or not. */
    val pujita = says(VakyaSense.PUJA) && beforeGati.lastOrNull()?.let { dev.panini.ganapatha.GanaPatha.contains(251, it.stem) } == true && !word.padadi

    fun gotradi(w: VakyaWord) = (says(VakyaSense.KUTSANA) || says(VakyaSense.ABHIKSHNYA)) && (w.stem == "नाम" || dev.panini.ganapatha.GanaPatha.contains(250, w.stem))
    /** A word in which यद् stands: यः, यस्मै, यत्र, यत्काम (8.1.66). */
    fun yadvrtta(w: VakyaWord) = w.stem == "यत्र" || w.stem.startsWith("यद्") || w.stem.startsWith("यत्") && w.kind != VakyaWordKind.TINANTA
    val kriyaPrashna = says(VakyaSense.KRIYA_PRASHNA) && !afterGati && previous?.stem != "न"
    val ehimanye = words.take(step.at).map { it.surface }.let { said -> "एहि" in said && said.any { it in setOf("मन्ये", "मन्यसे") } }
    val sopasargaLot = afterGati && word.lakara == Lakara.LOT && word.purusha != Purusha.UTTAMA
    /** The word that blames the action, right after the verb. */
    val kutsanaFollows = (if (word.kind == VakyaWordKind.GATI) after.dropWhile { it.kind == VakyaWordKind.GATI } else listOf(word) + after).let { rest ->
        rest.getOrNull(0)?.kind == VakyaWordKind.TINANTA && rest.getOrNull(1)?.let { it.kind == VakyaWordKind.SUBANTA && !dev.panini.ganapatha.GanaPatha.contains(250, it.stem) } == true
    }

    /** The case and number of युष्मद् or अस्मद् after a word, for 8.1.20 ff. */
    val enclitic = word.stem in setOf("युष्मद्", "अस्मद्") && afterPada
    val yushmad = word.stem == "युष्मद्"
    fun inCase(vacana: Vacana, vararg vibhaktis: Vibhakti) = enclitic && word.vacana == vacana && word.vibhakti in vibhaktis

    /** The vocative now being judged, when it stands before this word with only vocatives between. */
    val judged = step.amantrita
    val sameOne = judged != null && word.kind == VakyaWordKind.AMANTRITA && (judged + 1..step.at).all { words[it].kind == VakyaWordKind.AMANTRITA && words[it].visheshavacana }
}

/**
 * A rule about a word in its sentence (8.1.17–8.1.74). The words and what is meant by them come from the speaker, in
 * [DerivationalContext.vakyaStep].
 */
abstract class VakyaSvaraSutra(
    number: String, text: String, hindi: String,
    val karya: VakyaKarya,
    optional: Boolean = false,
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi,
    type = if (optional) SutraType.VIBHASHA else if (karya == VakyaKarya.RAKSHA) SutraType.APAVADA else SutraType.NITYA,
    chapter = 8, pada = 1, optional = optional, kramaValue = 810000 + number.substringAfterLast('.').toInt(),
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, stage = SutraStage.SVARA,
), DerivationSutra {

    protected abstract fun applies(it: VakyaAsk): Boolean

    /** An option the rule gives only in some sentences (a vārttika). */
    protected open fun optionalHere(it: VakyaAsk): Boolean = optional

    /** The form put for the word (8.1.20–8.1.23). */
    protected open fun adesha(it: VakyaAsk): String = it.word.surface

    override val hasAlternatives: Boolean get() = true

    override fun matches(context: DerivationState) = context.context.vakyaStep?.let { applies(VakyaAsk(it)) } == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.vakyaStep)
        val word = step.words[step.at].surface
        return when (karya) {
            VakyaKarya.NIGHATA -> DerivationChange(context.copy(svaraAssignments = emptyList()), "$sutra makes every vowel of $word anudātta.")
            VakyaKarya.RAKSHA -> DerivationChange(context, "$sutra: $word stays as it is.")
            VakyaKarya.ADESHA -> adesha(VakyaAsk(step)).let { form ->
                DerivationChange(context.withWord(context.terms.single().id, form, sutra).copy(svaraAssignments = emptyList()), "$sutra puts $form for $word, wholly anudātta.")
            }
            VakyaKarya.GANANA -> DerivationChange(context.copy(context = context.context.copy(vakyaStep = step.copy(amantrita = null,
                absent = if (sutra == "8.1.72") step.absent + requireNotNull(step.amantrita) else step.absent))),
                "$sutra: the vocative ${step.words[requireNotNull(step.amantrita)].surface} ${if (sutra == "8.1.72") "counts as absent" else "counts"} for $word.")
        }
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOfNotNull(apply(state),
        DerivationChange(state, "$sutra is optional and is not taken.", applied = false).takeIf { optionalHere(VakyaAsk(requireNotNull(state.context.vakyaStep))) })
}
