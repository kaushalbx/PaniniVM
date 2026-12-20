package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

/** What the first member of a tatpuruṣa is, where 6.2.2 lets it keep its accent. The speaker states it. */
enum class PurvapadaKind { TULYARTHA, TRTIYA, SAPTAMI, UPAMANA, AVYAYA, DVITIYA, KRTYA }

/** A word with its accents and the sūtras that gave them. */
data class AccentedForm(val word: AccentedWord, val applications: List<DerivationApplication>) {
    val surface: String get() = word.surface

    /**
     * The word as it is written in accented texts: the anudātta after an udātta is svarita (8.4.66) and takes ॑, the other
     * anudāttas take ॒, and those that follow a svarita are left bare (1.2.39 स्वरितात्संहितायामनुदात्तानाम्): पच॑ति, क॒र॒णीय॑.
     */
    fun marked(): String {
        val accents = word.accents.toMutableList()
        for (i in 1..accents.lastIndex) if (accents[i] == AccentType.ANUDATTA && word.accents[i - 1] == AccentType.UDATTA &&
            accents.getOrNull(i + 1) !in setOf(AccentType.UDATTA, AccentType.SVARITA)) accents[i] = AccentType.SVARITA
        var afterSvarita = false
        val signs = accents.map { accent ->
            when (accent) {
                AccentType.SVARITA -> "\u0951".also { afterSvarita = true }
                AccentType.UDATTA -> "".also { afterSvarita = false }
                else -> if (afterSvarita) "" else "\u0952"
            }
        }
        val positions = DevanagariVowelLoci.positions(surface)
        return buildString { surface.forEachIndexed { i, c -> append(c); positions.indexOf(i).takeIf { it >= 0 }?.let { append(signs[it]) } } }
    }
}

/**
 * Works out the accent of a word from its root, its affixes and, for a compound, its members. Each list holds every accent the
 * optional rules allow, the default first.
 *
 * A case form needs the accent of its stem. [krdanta] gives it for a kṛt stem; for any other stem the speaker states it, since
 * the accents of underived stems are taught in lists (उणादि, Phiṭsūtra) that are not here.
 */
class WordAccent(private val tinantaEngine: TingantaEngine = TingantaEngine(), private val krdantaEngine: KrdantaEngine = KrdantaEngine(),
    private val subantaEngine: SubantaEngine = SubantaEngine()) {

    fun tinanta(request: TingantaDerivationRequest): List<AccentedForm> = of(tinantaEngine.derive(request))

    fun krdanta(request: KrdantaDerivationRequest): List<AccentedForm> = of(krdantaEngine.derive(request))

    private fun of(result: DerivationResult): List<AccentedForm> {
        val state = result.final.copy(svaraAssignments = emptyList(), svaraNimittas = emptyList(),
            appliedSutras = result.applications.filter { it.after.svaraAssignments.isEmpty() }.map { it.sutra })
        val forms = SvaraEngine.alternatives(state) ?: return listOf(
            AccentedForm(AccentedWord(result.final.surface, AccentedSandhi.accents(result)), result.applications.filter { it.after.svaraAssignments.isNotEmpty() }))
        return forms.map { form -> form(result.final.surface, form.state, form.applications) }
    }

    private fun form(surface: String, state: DerivationState, applications: List<DerivationApplication>) =
        AccentedForm(AccentedWord(surface, state.svaraAssignments.sortedBy { it.vowelIndex }.map { it.accent }), applications)

    /**
     * A case form of a stem whose accent is known. A case ending is anudātta (3.1.4), but takes the udātta where the stem's accented vowel
     * became a semivowel (6.1.174, else 8.2.4 makes it svarita) or was dropped (6.1.161), after a stem of one vowel (6.1.168), in नाम् (6.1.177), and after the
     * numerals (6.1.179–6.1.180). A vocative is accented on its first vowel (6.1.198).
     */
    fun inflect(stem: AccentedWord, vibhakti: Vibhakti, vacana: Vacana, linga: Linga = Linga.PUMS, vocative: Boolean = false,
        sourceSuffixUpadeshas: Set<String> = emptySet()): List<AccentedForm> {
        val result = subantaEngine.derive(SubantaDerivationRequest(stem.surface, vibhakti, vacana, linga, sambodhana = vocative, sourceSuffixUpadeshas = sourceSuffixUpadeshas))
        val surface = result.final.surface
        val sounds = surface.toVarnas()
        val total = sounds.count { it is Svara }
        val carrier = stem.accents.indexOfFirst { it != AccentType.ANUDATTA }
        val stemLast = stem.accents.lastIndex
        val yan = carrier == stemLast && result.applications.any { it.sutra in setOf("6.1.77", "6.4.82", "6.4.83") }
        val dropped = carrier == stemLast && result.applications.any { it.sutra in setOf("6.4.134", "6.4.142", "6.4.143", "7.1.88") }
        val sarvanamasthana = vibhakti == Vibhakti.PRATHAMA || vibhakti == Vibhakti.DVITIYA && vacana != Vacana.BAHUVACANA
        // The ending begins after the stem's last vowel, unless that vowel is gone or joined with the ending's own.
        val endingFirst = (if (yan || dropped) stemLast else stemLast + 1).coerceAtMost(total - 1)
        val ending = { marks: Set<SvaraMark> -> SvaraStep("सुप्", 0, endingFirst, total - 1, (endingFirst - 1).coerceAtLeast(0), marks) }
        val firstSound = sounds.withIndex().filter { (_, v) -> v is Svara }.map { it.index }.let { at -> sounds.getOrNull(at[endingFirst] - 1) }
        val lastStemVowel = stem.surface.toVarnas().last { it is Svara }
        val oblique = vibhakti !in setOf(Vibhakti.PRATHAMA, Vibhakti.DVITIYA)
        val nam = vibhakti == Vibhakti.SASTHI && vacana == Vacana.BAHUVACANA && firstSound in setOf(Vyanjana.NA, Vyanjana.NNA)
        val marks = when {
            vocative -> setOf(SvaraMark.AMANTRITA)
            stem.surface in shat && firstSound is Vyanjana && endingFirst > stemLast && vibhakti != Vibhakti.PRATHAMA ->
                setOf(SvaraMark.SHAT_HALADI) + (if (total >= 3 && firstSound in jhal) setOf(SvaraMark.SHAT_JHALADI) else emptySet())
            oblique && ekacInSu(stem, lastStemVowel) -> setOf(SvaraMark.EKAC_VIBHAKTI)
            nam && carrier == stemLast && lastStemVowel in hrasva -> setOf(SvaraMark.NAM)
            dropped -> setOf(SvaraMark.UDATTA_LOPA)
            else -> setOf(SvaraMark.PIT_OR_SUP)
        }
        val placed = result.final.copy(appliedSutras = emptyList(), svaraNimittas = emptyList(),
            svaraAssignments = listOf(SvaraAssignment(carrier.coerceAtMost(total - 1), stem.accents[carrier], SvaraAssignmentSource.Lexical("stem"))))
        if (yan && marks == setOf(SvaraMark.PIT_OR_SUP)) {
            val junction = SvaraJunction(SvaraJunctionKind.YAN, stem.accents[carrier], AccentType.ANUDATTA, endingFirst, padadi = false, ajadiVibhakti = !sarvanamasthana)
            return AccentedSandhi.settle(placed.copy(svaraAssignments = List(total) { i ->
                SvaraAssignment(i, AccentType.ANUDATTA, SvaraAssignmentSource.Lexical("stem")) }), junction).map { (state, done) -> form(surface, state, done) }
        }
        return SvaraWalk.all(placed, listOf(ending(marks))).map { form(surface, it.state, it.applications) }
    }

    /** सौ एकाच् (6.1.168), without the stems 6.1.182 keeps out: गो, श्वन्, those ending in अ or आ before सुँ, राज्, क्रुञ्च्, कृत्. */
    private fun ekacInSu(stem: AccentedWord, vowel: dev.panini.shiksha.Varna): Boolean = stem.accents.size == 1 &&
        stem.surface !in setOf("गो", "श्वन्", "राज्", "क्रुञ्च्", "कृत्") &&
        !(vowel in setOf(Svara.A, Svara.AA) && stem.surface.toVarnas().last() is Svara)

    private val shat = setOf("पञ्चन्", "षष्", "सप्तन्", "अष्टन्", "नवन्", "दशन्", "त्रि", "चतुर्")
    private val hrasva = setOf(Svara.A, Svara.I, Svara.U, Svara.R, Svara.L)
    private val jhal = setOf(Vyanjana.BHA, Vyanjana.SA, Vyanjana.SSA)

    /**
     * A compound [surface] with the accents of its members known. It is accented at its end (6.1.223), but a bahuvrīhi keeps the accent of its
     * first member (6.2.1) unless that is नञ् or सु (6.2.172), and so does a tatpuruṣa whose first member is one that 6.2.2 names.
     */
    fun compound(surface: String, first: AccentedWord, type: SamasaType, purvapada: PurvapadaKind? = null): AccentedForm {
        val total = surface.toVarnas().count { it is Svara }
        val mark = when {
            type == SamasaType.BAHUVRIHI && first.surface in setOf("अ", "अन्", "न", "नञ्", "सु") -> SvaraMark.NAN_SU_BAHUVRIHI
            type == SamasaType.BAHUVRIHI -> SvaraMark.BAHUVRIHI
            type == SamasaType.NAN_TATPURUSA || purvapada != null -> SvaraMark.TATPURUSHA_PRAKRTI
            else -> SvaraMark.SAMASA
        }
        val state = DerivationState(listOf(DerivationTerm("samasa", surface, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL)
        val step = SvaraStep("समास", 0, 0, total - 1, first.accents.indexOfFirst { it != AccentType.ANUDATTA }, setOf(mark))
        return SvaraWalk.all(state, listOf(step)).single().let { form(surface, it.state, it.applications) }
    }

    enum class SentenceWord { TINANTA, AMANTRITA, OTHER }

    /**
     * The words of one sentence. A finite verb after a word that is not one loses its accent (8.1.28), and so does a vocative after any word
     * (8.1.19). [yadvrtta] says that a form of यद् or one of यत्, यदि, चेत् and the like goes with the verb, which then keeps it (8.1.30, 8.1.66).
     */
    fun sentence(words: List<Pair<AccentedWord, SentenceWord>>, yadvrtta: Boolean = false): List<AccentedForm> = words.mapIndexed { i, (word, kind) ->
        val previous = words.getOrNull(i - 1)?.second
        val mark = when {
            kind == SentenceWord.TINANTA && previous != null && previous != SentenceWord.TINANTA && !yadvrtta -> SvaraMark.TIN_AFTER_ATIN
            kind == SentenceWord.AMANTRITA && previous != null -> SvaraMark.AMANTRITA_AFTER_PADA
            else -> null
        } ?: return@mapIndexed AccentedForm(word, emptyList())
        val state = DerivationState(listOf(DerivationTerm("pada", word.surface, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL,
            svaraAssignments = word.accents.mapIndexed { at, accent -> SvaraAssignment(at, accent, SvaraAssignmentSource.Lexical("word")) })
        val applied = SvaraWalk.all(state, listOf(SvaraStep(word.surface, 0, 0, word.accents.lastIndex, -1, setOf(mark)))).single()
        AccentedForm(AccentedWord(word.surface, word.accents.map { AccentType.ANUDATTA }), applied.applications)
    }
}
