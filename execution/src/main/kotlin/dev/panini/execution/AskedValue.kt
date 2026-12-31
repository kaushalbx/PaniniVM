package dev.panini.execution

import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.SubantaDerivationRequest
import dev.panini.derivation.SubantaEngine
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SupPratyaya

/**
 * What a sentence asks about one value, worked out as a value phrase ([ValuePhrases.Phrase.Asked]) in both backends: a word's case form
 * (रामस्य तृतीया), its syllables (अक्षराणि, लघूनि, गुरूणि) and mātrās, the size of a whole (त्रितयी), and what a name was (अङ्कचरम्).
 */
object AskedValue {
    const val SIZE: String = "size"
    const val FORMER: String = "former"
    /** Whether a genitive of the value owns a key ([hasFields]). */
    const val HAS_KEYS: String = "keys"
    const val CAUSE: String = "cause"
    private const val FORM = "form"
    private const val SYLLABLES = "syllables"
    private const val LIGHT = "light"
    private const val HEAVY = "heavy"
    private const val MATRAS = "matras"

    private const val TOLD = "told"

    /** What गर्ग + यञ् is asked beside its form: सूत्रम्, the sūtra that gives it its affix, सूत्राणि, each that does, and अर्थः, the sense it gives it in. */
    private const val SUTRA = "सूत्र"

    /** Answered from the word as it is written, whatever value it may hold; null where [stem] has no affix stated, or [head] asks nothing of the kind. */
    internal fun told(head: String?, many: Boolean, stem: dev.panini.vyakaranam.ast.Pratipadika): String? {
        if (head != SUTRA && head != StatedSense.ARTHA) return null
        val words = StatedAffixReading.words(stem)?.ifEmpty { null } ?: return null
        val all = if (head == SUTRA) words.map { word -> "${word.sutra.removePrefix("vartika:").substringBefore(':')} ${dev.panini.derivation.StatedAffixes.sutraText(word.sutra).orEmpty()}".trim() }
            else words.map { it.senseName ?: dev.panini.derivation.SenseNames.of(it.sense) ?: return null }
        return if (many) "$TOLD:many:${all.distinct().joinToString("|")}" else "$TOLD:one:${all.first()}"
    }

    const val NOT_A_WORD: String = "NOT_A_WORD"
    const val NO_FORMER_VALUE: String = "NO_FORMER_VALUE"

    private const val MARK = "__pvm_asked_"

    /** A private word, written by a lowering and not by the program: [what] is asked of the value named [name]. */
    fun pada(what: String, name: String, sup: SupPratyaya, sourceText: String): SubantaPada = "$MARK$what$MARK$name".let {
        SubantaPada(sourceText, MulaPratipadika(it, it), sup) }

    /** What [pada] asks and of which name, when a lowering wrote it. */
    internal fun read(pada: Pada): Pair<String, String>? = ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text
        ?.takeIf { it.startsWith(MARK) }?.removePrefix(MARK)?.split(MARK, limit = 2)?.let { it[0] to it[1] }

    private val cases = mapOf("प्रथमा" to Vibhakti.PRATHAMA, "द्वितीया" to Vibhakti.DVITIYA, "तृतीया" to Vibhakti.TRTIYA, "चतुर्थी" to Vibhakti.CHATURTHI,
        "पञ्चमी" to Vibhakti.PANCHAMI, "षष्ठी" to Vibhakti.SASTHI, "सप्तमी" to Vibhakti.SAPTAMI)
    private val numbers = mapOf("एकवचन" to Vacana.EKAVACANA, "द्विवचन" to Vacana.DVIVACANA, "बहुवचन" to Vacana.BAHUVACANA)
    private val weights = mapOf("लघु" to LIGHT, "गुरु" to HEAVY)

    fun isCase(stem: String?): Boolean = stem in cases

    /** A word's form in the case named [case], singular unless [number] says otherwise (तृतीयायाः बहुवचनम्). */
    fun form(case: String, number: String? = null): String? {
        val vibhakti = cases[case] ?: return null
        val vacana = if (number == null) Vacana.EKAVACANA else numbers[number] ?: return null
        return "$FORM:$vibhakti:$vacana"
    }

    /** अक्षराणि or मात्राः, of the whole word or of its syllable at [position]; [weight] keeps only the light or the heavy. */
    fun syllables(head: String, weight: String? = null, position: Long? = null): String? = when (head) {
        "अक्षर" -> (if (weight == null) SYLLABLES else weights[weight]) + (position?.let { ":$it" } ?: "")
        "मात्रा" -> if (weight != null) null else MATRAS + (position?.let { ":$it" } ?: "")
        else -> null
    }

    fun isWeight(stem: String?): Boolean = stem in weights

    fun isForm(what: String): Boolean = what.startsWith(FORM)

    private val subanta by lazy { SubantaEngine() }

    fun answer(what: String, value: SanskritValue?): ExecutionResult {
        if (what.startsWith("$TOLD:one:")) return success(SanskritValue.Shabda(what.removePrefix("$TOLD:one:")))
        if (what.startsWith("$TOLD:many:")) return success(SanskritValue.Suchi(what.removePrefix("$TOLD:many:").split('|').map { SanskritValue.Shabda(it) }, ListMemberType.TEXT))
        val parts = what.split(':')
        return when (parts[0]) {
            SIZE -> membersOf(value)?.items?.size?.toLong()?.let(::number) ?: CollectionDiagnostics.failure(CollectionDiagnostics.notACollection())
            HAS_KEYS -> success(SanskritValue.Satya(hasFields(value)))
            // The name itself stands for a value that was never kept.
            FORMER, CAUSE -> value?.takeUnless { it is SanskritValue.Shabda && FormerValue.isKept(it.text) } ?.let(::success) ?: failure(NO_FORMER_VALUE,
                if (parts[0] == FORMER) "'${FormerValue.plain(value)}' इत्यस्य पूर्वं मूल्यं नास्ति। (Its value has not changed yet, so there is no former one.)"
                else "'${FormerValue.plain(value)}' इत्यस्य कारणं न ज्ञायते। (No sentence of this program has set it yet.)")
            else -> {
                val word = (value as? SanskritValue.Shabda)?.text?.takeIf { it.isNotBlank() && ' ' !in it } ?: return notWord(value)
                if (parts[0] == FORM) return form(word, Vibhakti.valueOf(parts[1]), Vacana.valueOf(parts[2]))
                val all = runCatching { syllables(word) }.getOrNull()?.takeIf { it.isNotEmpty() } ?: return notWord(value)
                if (parts.getOrNull(1) == "0") return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                    "अक्षरस्य क्रमः अपेक्षितः, यथा चतुर् + थ। (Which syllable is said with an ordinal: चतुर् + थ + ङस् अक्षर + ङस् …)")
                val asked = parts.getOrNull(1)?.toLong()?.let { at ->
                    listOf(all.getOrNull((at - 1L).coerceIn(-1L, Int.MAX_VALUE.toLong()).toInt())
                        ?: return CollectionDiagnostics.failure(CollectionDiagnostics.position(at, all.size))) }
                if (parts[0] == SYLLABLES && asked != null) return success(SanskritValue.Shabda(asked.single().text))
                success(SanskritValue.Suchi((asked ?: all).flatMap { syllable -> when (parts[0]) {
                    LIGHT -> listOfNotNull(syllable.takeUnless { it.heavy })
                    HEAVY -> listOfNotNull(syllable.takeIf { it.heavy })
                    // One member for each mātrā: a light syllable has one, a heavy one two.
                    MATRAS -> List(if (syllable.heavy) 2 else 1) { syllable }
                    else -> listOf(syllable)
                } }.map { SanskritValue.Shabda(it.text) }, ListMemberType.TEXT))
            }
        }
    }

    private fun form(stem: String, vibhakti: Vibhakti, vacana: Vacana): ExecutionResult {
        val entry = PaninianPratipadikaLexicon.findPratipadika(stem)
        return runCatching { subanta.derive(SubantaDerivationRequest(stem, vibhakti, vacana, entry?.linga?.singleOrNull() ?: Linga.PUMS,
            entry?.stemFormation ?: dev.panini.derivation.NominalStemFormation.UNSPECIFIED)).final.surface }
            .fold({ success(SanskritValue.Shabda(it)) }, { ExecutionResult.Failure(ExecutionError.ACTION_FAILED, "'$stem' इत्यस्य रूपं न सिद्धम्। (The form was not derived: ${it.message})") })
    }

    private class Syllable(val text: String, val heavy: Boolean)

    /**
     * The syllables of [word]: each vowel with the consonants before it, the anusvāra or visarga after it, and at the end the last consonants.
     * A long vowel is heavy (1.4.12 दीर्घं च), a short one too before a conjunct (1.4.11 संयोगे गुरु), any other is light (1.4.10 ह्रस्वं
     * लघु). A conjunct is two or more consonants with no vowel between (1.1.7); anusvāra and visarga count among them.
     */
    private fun syllables(word: String): List<Syllable> {
        val sounds = word.toVarnas()
        val vowels = sounds.indices.filter { sounds[it] is Svara }
        fun ends(index: Int): Int {
            if (index == vowels.lastIndex) return sounds.size
            var end = vowels[index] + 1
            while (sounds[end] is dev.panini.shiksha.Ayogavaha) end++
            return end
        }
        return vowels.indices.map { index ->
            val at = vowels[index]
            val next = vowels.getOrElse(index + 1) { sounds.size }
            val part: List<Varna> = sounds.subList(if (index == 0) 0 else ends(index - 1), ends(index))
            Syllable(part.toDevanagari(), sounds[at] !in short || next - at - 1 >= 2)
        }
    }

    private val short = setOf(Svara.A, Svara.I, Svara.U, Svara.R, Svara.L)

    private fun notWord(value: SanskritValue?) = failure(NOT_A_WORD,
        "'${value?.toDisplayText().orEmpty()}' इति शब्दः न। (Case forms and syllables are asked of one Sanskrit word.)")

    private fun failure(code: String, message: String) = CollectionDiagnostics.failure(ExecutionDiagnostic(code, message))

    private fun number(value: Long) = success(SanskritValue.Sankhya(value, renderSankhyaResult(value) ?: value.toString()))

    private fun success(value: SanskritValue) = ExecutionResult.Success(value.toDisplayText(), "pvm.asked", typedValue = value)
}
