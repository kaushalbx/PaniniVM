package dev.panini.derivation

import dev.panini.ashtadhyayi.adhyaya6.pada1.UdattayanoHalpurvatSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.EkadeshaUdattenodattahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.SvaritoVanudattePadadauSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.UdattasvaritayorYanahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.UdattadAnudattasyaSvaritahSutra
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

/** A word with the accent of each of its vowels, as the speaker states them. A pluta vowel has ३ after it. */
data class AccentedWord(val surface: String, val accents: List<AccentType>,
    /** Where a final visarga comes from, as the speaker states it (स् in वसुकः): sandhi needs it before a vowel. */
    val visargaSource: VisargaSource? = null) {
    init { require(surface.filter { it != '३' && it != ' ' }.toVarnas().count { it is Svara } == accents.size) { "$surface needs one accent for each vowel." } }

    companion object {
        /** One udātta, the rest anudātta (6.1.158); a null [udatta] is an unaccented word (8.1.28 तिङ्ङतिङः). */
        fun of(surface: String, udatta: Int?, visargaSource: VisargaSource? = null): AccentedWord = AccentedWord(surface,
            List(surface.toVarnas().count { it is Svara }) { if (it == udatta) AccentType.UDATTA else AccentType.ANUDATTA }, visargaSource)
    }
}

/**
 * Carries stated accents through sandhi: 6.1.174, 8.2.4–8.2.6 and 8.4.66. The sounds come from the ordinary engines;
 * this reads where two vowels became one, or a vowel became यण्, and lets the accent sūtras decide.
 */
class AccentedSandhi(private val sandhi: SandhiEngine = SandhiEngine(), private val subanta: SubantaEngine = SubantaEngine()) {
    private val yan = setOf("6.1.77", "6.4.82", "6.4.83")

    /** Two words in a sentence or compound. Each result is one way to accent the joined form. */
    fun join(left: AccentedWord, right: AccentedWord, environments: Set<DerivationalEnvironment> = emptySet(),
        /** Which of the two ends in a pluta vowel: "left" or "right". */
        pluta: String? = null): List<DerivationResult> =
        accent(sandhi.join(pada("left", left, pluta), pada("right", right, pluta), if (pluta == null) DerivationConfig() else heldPluta, environments = environments), left.accents, right.accents, padadi = true)

    /** 6.1.130 lets a pluta count as none before a vowel; that is the form without it. */
    private val heldPluta = DerivationConfig(OptionalRulePolicy.CUSTOM, optionalRuleSelector = { it != "6.1.130" })

    private fun pada(id: String, word: AccentedWord, pluta: String?) = SandhiEngine.Pada(
        DerivationTerm(id, word.surface, TermKind.PRATIPADIKA, upadesha = word.surface,
        // 6.1.120 and 6.1.121 ask for the accent of an अ that begins the word.
        grammaticalAccents = if (word.surface.toVarnas().first() is Svara) listOf(GrammaticalAccent(0, word.accents.first(), "stated")) else emptyList()), visargaSource = word.visargaSource,
        samjnas = if (id == pluta) setOf(dev.panini.shiksha.Samjna.Phono.PLUTA) else emptySet())

    /**
     * A stem, with the vowel that is udātta, before a case ending of one vowel (औ, जस्, औट्, शस्, भिस्, and टा after a stem
     * not in अ). A case ending is anudātta (3.1.4).
     */
    fun inflect(stem: String, udatta: Int, vibhakti: Vibhakti, vacana: Vacana, linga: dev.panini.core.Linga = dev.panini.core.Linga.PUMS): List<DerivationResult> {
        val strong = vibhakti == Vibhakti.PRATHAMA && vacana != Vacana.EKAVACANA || vibhakti == Vibhakti.DVITIYA && vacana == Vacana.DVIVACANA
        val weak = vibhakti == Vibhakti.DVITIYA && vacana == Vacana.BAHUVACANA ||
            vibhakti == Vibhakti.TRTIYA && (vacana == Vacana.BAHUVACANA || vacana == Vacana.EKAVACANA && stem.toVarnas().last() != Svara.A)
        require(strong || weak) { "Only a case ending of one vowel is carried through sandhi here." }
        val result = subanta.derive(SubantaDerivationRequest(stem, vibhakti, vacana, linga))
        return accent(result, AccentedWord.of(stem, udatta).accents, listOf(AccentType.ANUDATTA), padadi = false, weak = weak)
    }

    private fun accent(result: DerivationResult, left: List<AccentType>, right: List<AccentType>, padadi: Boolean, weak: Boolean = false): List<DerivationResult> {
        val sounds = result.final.terms.flatMap { it.varnas }
        val count = sounds.count { it is Svara }
        val total = left.size + right.size
        val (accents, junction) = when (count) {
            total -> left + right to null
            total - 1 -> {
                val isYan = result.applications.any { it.sutra in yan }
                // Both ways the first vowel of the right part stands at the index the left's last vowel had.
                val at = left.size - 1
                val vowel = sounds.indices.filter { sounds[it] is Svara }[at]
                val merged = left.dropLast(1) + right
                val kind = if (isYan) SvaraJunctionKind.YAN else SvaraJunctionKind.EKADESHA
                merged to SvaraJunction(kind, left.last(), right.first(), at, padadi,
                    ajadiVibhakti = weak && isYan && sounds.getOrNull(vowel - 2) is Vyanjana)
            }
            else -> error("${result.final.surface} has $count vowels from $total; the accents cannot be placed.")
        }
        val start = result.final.copy(
            svaraAssignments = accents.mapIndexed { i, a -> SvaraAssignment(i, a, SvaraAssignmentSource.Lexical("stated")) },
            appliedSutras = result.final.appliedSutras.filter { number -> rules.none { it.sutra == number } },
            context = result.final.context.copy(svaraJunctions = listOfNotNull(junction),
                environments = result.final.context.environments + DerivationalEnvironment.STATED_SVARA))
        var branches = listOf(start to emptyList<DerivationApplication>())
        for (rule in rules) branches = branches.flatMap { (state, done) ->
            if (!rule.matches(state)) listOf(state to done) else rule.applyAll(state).map { change ->
                change.state.recordAppliedSutra(rule.sutra, false) to done + DerivationApplication(rule.sutra, rule.role, rule.action,
                    rule.scope, rule.renderTrace(), state, change.state, change.explanation)
            }
        }
        return branches.map { (state, done) -> DerivationResult(result.initial, state, result.applications + done, result.events) }
    }

    companion object {
        private val rules = listOf<DerivationSutra>(UdattayanoHalpurvatSutra, UdattasvaritayorYanahSutra, EkadeshaUdattenodattahSutra,
            SvaritoVanudattePadadauSutra, UdattadAnudattasyaSvaritahSutra)

        /** 6.1.174 or 8.2.4 at a vowel that became a semivowel inside a word, before 8.4.66. */
        internal fun settle(state: DerivationState, junction: SvaraJunction): List<Pair<DerivationState, List<DerivationApplication>>> {
            val start = state.copy(context = state.context.copy(svaraJunctions = listOf(junction),
                environments = state.context.environments + DerivationalEnvironment.STATED_SVARA))
            val rule = listOf(UdattayanoHalpurvatSutra, UdattasvaritayorYanahSutra).first { it.matches(start) }
            return rule.applyAll(start).map { change -> change.state to listOf(DerivationApplication(rule.sutra, rule.role, rule.action,
                rule.scope, rule.renderTrace(), start, change.state, change.explanation)) }
        }

        /** The accents of the result's vowels in order. */
        fun accents(result: DerivationResult): List<AccentType> = result.final.svaraAssignments.sortedBy { it.vowelIndex }.map { it.accent }
    }
}
