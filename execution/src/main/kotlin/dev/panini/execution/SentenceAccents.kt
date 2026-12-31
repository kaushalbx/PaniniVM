package dev.panini.execution

import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.derivation.AccentType
import dev.panini.derivation.AccentedForm
import dev.panini.derivation.AccentedSandhi
import dev.panini.derivation.AccentedWord
import dev.panini.derivation.DerivationResult
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.NominalStemFormation
import dev.panini.derivation.PlutaAccent
import dev.panini.derivation.PlutaWord
import dev.panini.derivation.SentenceAccent
import dev.panini.derivation.SentenceWord
import dev.panini.derivation.VakyaSense
import dev.panini.derivation.VakyaWord
import dev.panini.derivation.VakyaWordKind
import dev.panini.derivation.WordAccent
import dev.panini.ganapatha.ChadiGana
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import dev.panini.vyakaranam.ast.AvyayaKridantaDerivation
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pratipadika
import dev.panini.vyakaranam.ast.SamasaPratipadika
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada

/**
 * A PVM sentence with all its accents: each word by its affixes and members, then the words together (8.1.16–8.1.74), then a prolated vowel where the speaker states the
 * occasion for one (8.2.82–8.2.108). The words stand as before sandhi. What the program does not say, such as which compound is meant, is asked of the speaker; a word whose
 * accent cannot be told is written without marks and the reason is given.
 */
object SentenceAccents {
    /** What the speaker states: the senses of 8.1, the occasions of 8.2, and the kind of the compounds. */
    data class Meant(val senses: Set<VakyaSense> = emptySet(), val occasions: Set<DerivationalEnvironment> = emptySet(), val samasa: SamasaType? = null)

    data class Word(val surface: String, val marked: String, val reason: String)

    data class Sentence(val marked: String, val words: List<Word>)

    private val occasions = setOf(DerivationalEnvironment.PRATYABHIVADA, DerivationalEnvironment.DURAD_DHUTA, DerivationalEnvironment.YAJNAKARMA, DerivationalEnvironment.YAJYANTA, DerivationalEnvironment.PRANAVA, DerivationalEnvironment.AGNIT_PRESHANA, DerivationalEnvironment.PRSHTA_PRATIVACANA, DerivationalEnvironment.NIGRHYANUYOGA, DerivationalEnvironment.BHARTSANA, DerivationalEnvironment.VICARYAMANA, DerivationalEnvironment.PRATISHRAVANA, DerivationalEnvironment.PRASHNANTA,
        DerivationalEnvironment.ABHIPUJITA, DerivationalEnvironment.UPAMA, DerivationalEnvironment.ASUYA, DerivationalEnvironment.SAMMATI, DerivationalEnvironment.KOPA, DerivationalEnvironment.KUTSANA, DerivationalEnvironment.KSHIYA, DerivationalEnvironment.ASHIH, DerivationalEnvironment.PRAISHA, DerivationalEnvironment.AKHYANA, DerivationalEnvironment.ABHYADANA)

    val names: List<String> get() = (VakyaSense.entries.map { it.name } + occasions.map { it.name } + SamasaType.entries.map { it.name }).distinct()

    /** Each name is taken wherever it says something: KSHIYA is a sense of 8.1.60 and an occasion of 8.2.104. */
    fun meant(names: List<String>): Meant {
        names.firstOrNull { it !in this.names }?.let { error("'$it' is not one of ${this.names.joinToString()}") }
        return Meant(VakyaSense.entries.filter { it.name in names }.toSet(), occasions.filter { it.name in names }.toSet(), SamasaType.entries.firstOrNull { it.name in names })
    }

    /** Each sentence up to its daṇḍa. */
    fun of(source: String, meant: Meant = Meant()): List<Sentence> = source.lines().map { it.substringBefore('#').substringBefore("//") }.joinToString(" ")
        .split('।', '॥').map(String::trim).filter(String::isNotEmpty).map { sentence(it, meant) }

    /** [upasargas] stand before the verb, each a word of its own for 8.1.70 and 8.1.71. */
    private class Told(val surface: String, val said: VakyaWord, val form: AccentedForm?, val reason: String, val upasargas: List<Pair<String, AccentedForm>> = emptyList())

    private val accents by lazy { WordAccent() }

    private fun sentence(text: String, meant: Meant): Sentence {
        val certified = runCatching { PvmUktiSadhaka().certify("$text ।") }.getOrElse { return Sentence("$text ।", listOf(Word(text, text, "the sentence is not read: ${it.message?.lines()?.first()}"))) }
        certified.filter { word -> word.surface.any { it in "+-()0123456789०१२३४५६७८९" } }.takeIf { it.isNotEmpty() }?.let { left ->
            return Sentence("$text ।", left.map { Word(it.surface, it.surface, "the word is not derived") }) }
        val told = certified.map { tell(it, meant) }
        val words = told.flatMap { word -> word.upasargas.map { (name, form) -> SentenceWord(form.word, VakyaWord(form.surface, VakyaWordKind.GATI, name)) } +
            SentenceWord(word.form?.word ?: AccentedWord.of(word.said.surface, null), word.said) }
        val forms = SentenceAccent().first(words, meant.senses).iterator()
        val joined = told.map { word ->
            val before = word.upasargas.map { forms.next() }
            val own = forms.next()
            val known = word.form != null || own.applications.isNotEmpty() && own.word.accents.none { it != AccentType.ANUDATTA }
            Triple(word, if (!known) null else if (before.isEmpty()) own else withUpasargas(before, own, word.surface), own)
        }
        val pluta = if (meant.occasions.isEmpty()) null else PlutaAccent().all(joined.map { (word, form, own) -> PlutaWord(form?.word ?: AccentedWord.of(own.surface, null), word.said.kind == VakyaWordKind.TINANTA) }, meant.occasions).first()
        val done = joined.mapIndexed { at, (word, form, own) ->
            val prolated = pluta?.get(at)?.takeIf { '३' in it.surface }
            val shown = prolated ?: form
            Word(shown?.surface ?: word.surface, shown?.marked() ?: word.surface, listOfNotNull(
                (word.form?.let { rule(it) } ?: word.reason).takeIf { form == null || word.form != null },
                own.applications.takeIf { form != null }?.lastOrNull()?.let { titled(it.sutra) },
                prolated?.applications?.lastOrNull { step -> step.sutra != "8.2.107" && prolongs(step.after, at) && !prolongs(step.before, at) }?.let { titled(it.sutra) }).distinct().joinToString("; "))
        }
        return Sentence(done.joinToString(" ") { it.marked } + " ।", done)
    }

    private fun prolongs(state: DerivationState, at: Int) = state.samjnas.any { it.samjna == Samjna.Phono.PLUTA && it.targetId.substringBefore("@") == "w$at" }

    /** प्र + पचति: the upasargas are written with their verb. Where two vowels have become one, 8.2.4–8.2.6 say what accent it has. */
    private fun withUpasargas(before: List<AccentedForm>, verb: AccentedForm, surface: String): AccentedForm? {
        val apart = before.flatMap { it.word.accents } + verb.word.accents
        if (vowels(surface) == apart.size) return AccentedForm(AccentedWord(surface, apart), verb.applications)
        return runCatching {
            val whole = before.foldRight(verb.word) { upasarga, rest -> AccentedSandhi().join(upasarga.word, rest).first().let { AccentedWord(it.final.surface, AccentedSandhi.accents(it)) } }
            AccentedForm(AccentedWord(surface, whole.accents), verb.applications)
        }.getOrNull()
    }

    private fun vowels(text: String) = text.toVarnas().count { it is Svara }

    private fun tell(word: PvmUktiSadhaka.WordCertificate, meant: Meant): Told = when (val pada = word.pada) {
        is TingantaPada -> verb(word, pada)
        is SubantaPada -> noun(word, pada, meant)
        is AvyayaPada -> indeclinable(word, pada)
        null -> particle(word.surface)
        else -> Told(word.surface, VakyaWord(word.surface), null, UNKNOWN)
    }

    private fun verb(word: PvmUktiSadhaka.WordCertificate, pada: TingantaPada): Told {
        val ting = TingAffix.fromUpadesha(pada.ting.text)
        // With an upasarga the last derivation is that of the join, so the verb is the last one that made a tiṅanta.
        val made = word.derivations.lastOrNull { it.final.context.rupa.lakara == pada.lakara && it.final.context.rupa.purusha != null }
        val form = made?.let { result -> attempt { accents.accented(result) } }
        val upasargas = pada.upasargas.map { it to accents.upasarga(it) }
        val surface = made?.final?.surface ?: word.surface
        return Told(word.surface, VakyaWord(surface, VakyaWordKind.TINANTA, surface, pada.lakara, ting?.purusha, ting?.vacana,
            dhatuId = made?.initial?.terms?.firstNotNullOfOrNull { it.sourceDhatuId }), form, UNKNOWN, upasargas.takeIf { made != null }.orEmpty())
    }

    private fun noun(word: PvmUktiSadhaka.WordCertificate, pada: SubantaPada, meant: Meant): Told {
        val sup = SupAffix.fromUpadesha(pada.sup.text)
        val said = VakyaWord(word.surface, if (word.addressed) VakyaWordKind.AMANTRITA else VakyaWordKind.SUBANTA, (pada.pratipadika as? MulaPratipadika)?.text ?: pada.pratipadika.sourceText,
            vacana = sup?.vacana, vibhakti = sup?.vibhakti)
        val declined = word.derivations.lastOrNull { it.final.surface == word.surface && it.initial.context.rupa.vibhakti != null } ?: return Told(word.surface, said, null, UNKNOWN)
        val stem = declined.initial.terms.first().surface
        val linga = declined.initial.context.rupa.linga ?: Linga.PUMS
        val compound = pada.pratipadika is SamasaPratipadika || '-' in pada.pratipadika.sourceText
        if (compound && meant.samasa == null) return Told(word.surface, said, null, "which compound it is, is not said")
        val own = attempt { if (compound) compound(pada.pratipadika, stem, requireNotNull(meant.samasa)) else named(stem) ?: NounAccent.forms(pada.pratipadika) } ?: return Told(word.surface, said, null, UNKNOWN)
        val base = feminine(own, stem, word.derivations) ?: return Told(word.surface, said, null, UNKNOWN)
        val ap = linga == Linga.STRI && stem.toVarnas().last() == Svara.AA
        val form = sup?.let { attempt { accents.inflect(base.word, it.vibhakti, it.vacana, linga, word.addressed, stemFormation = if (ap) NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED) } }
            ?.takeIf { it.surface == word.surface } ?: return Told(word.surface, said, null, UNKNOWN)
        // The ending has its own rule only where it takes the accent; else the rule of the stem is the one to name.
        val moved = form.applications.any { it.sutra !in setOf("6.1.158", "3.1.4") }
        return Told(word.surface, said, if (moved) form else form.copy(applications = base.applications), UNKNOWN)
    }

    /** देवदत्त, विष्णुश्रुत: a name with दत्त or श्रुत is a wish, "may the god give him", and is accented at its end (6.2.148). */
    private fun named(stem: String): List<AccentedForm>? = listOf("दत्त", "श्रुत").firstOrNull { stem.endsWith(it) && stem != it }?.let { last ->
        accents.compound(stem, accents.stem(stem.removeSuffix(last), emptySet()).first().word, last, SamasaType.TATPURUSA, dev.panini.derivation.PurvapadaKind.TRTIYA,
            setOf(dev.panini.derivation.SamasaSense.KTANTA, dev.panini.derivation.SamasaSense.ASHIS, dev.panini.derivation.SamasaSense.SAMJNA)) }

    private fun compound(stem: Pratipadika, surface: String, type: SamasaType): List<AccentedForm> {
        val members = (stem as? SamasaPratipadika)?.angas?.map { it.pratipadika } ?: stem.sourceText.split('-').map { MulaPratipadika(it.trim(), it.trim()) }
        val (first, second) = members.also { require(it.size == 2) }
        return accents.compound(surface, NounAccent.forms(first).first().word, requireNotNull(second as? MulaPratipadika).text, type)
    }

    /** The accent of [stem], which टाप् or an ई may have made from [own]: प् leaves the accent where it was (3.1.4), and one that stood on the lost अ goes to the ई (6.1.161). */
    private fun feminine(own: AccentedForm, stem: String, derivations: List<DerivationResult>): AccentedForm? {
        if (own.surface == stem) return own
        val made = derivations.lastOrNull { it.final.surface == stem } ?: return null
        val affix = made.applications.flatMap { it.after.terms }.map { it.upadesha }.lastOrNull { it in setOf("टाप्", "ङीप्", "ङीष्", "ङीन्") } ?: return null
        val count = vowels(stem)
        val udatta = own.word.accents.indexOfFirst { it != AccentType.ANUDATTA }
        val at = when (affix) { "ङीष्" -> count - 1; "ङीन्" -> 0; else -> udatta.coerceAtMost(count - 1) }
        return AccentedForm(AccentedWord.of(stem, at), if (affix == "ङीष्" || affix == "ङीन्") emptyList() else own.applications)
    }

    private fun indeclinable(word: PvmUktiSadhaka.WordCertificate, pada: AvyayaPada): Told {
        if (pada.derivation == null) return particle(word.surface, pada.form)
        // पक्त्वा, प्रकर्तुम्: indeclinable, but made as any kṛt word is.
        val form = (pada.derivation as? AvyayaKridantaDerivation)?.let { made -> attempt { NounAccent.forms(KridantaPratipadika(word.source, made.upasargas, made.dhatu, made.pratyaya)) } }
            ?.takeIf { vowels(it.surface) == vowels(word.surface) }?.let { it.copy(word = AccentedWord(word.surface, it.word.accents)) }
        return Told(word.surface, VakyaWord(word.surface, stem = pada.form), form, UNKNOWN)
    }

    /** च, वा, यदि: the चादि are nipātas (1.4.57), and the Phiṭsūtras give their accent (4.12, 4.16). Of any other indeclinable only one with a single vowel is sure. */
    private fun particle(surface: String, stem: String = surface): Told {
        val nipata = ChadiGana.contains(stem) || stem in setOf("यदि", "तर्हि")
        val form = if (!nipata && vowels(surface) != 1) null else attempt { if (nipata) accents.nipata(surface) else accents.stem(surface, emptySet()) }
        return Told(surface, VakyaWord(surface, VakyaWordKind.NIPATA, stem), form, UNKNOWN)
    }

    private fun attempt(work: () -> List<AccentedForm>): AccentedForm? = runCatching { work().firstOrNull() }.getOrNull()

    private fun rule(form: AccentedForm): String = NounAccent.said(form).substringAfter(" (", "").removeSuffix(")")

    private fun titled(sutra: String): String = "$sutra ${(runCatching { dev.panini.ashtadhyayi.Ashtadhyayi.requireExecutable(sutra) }.getOrNull() as? dev.panini.sutra.Sutra<*, *>)?.text.orEmpty()}".trim()

    private const val UNKNOWN = "the accent is not worked out"
}
