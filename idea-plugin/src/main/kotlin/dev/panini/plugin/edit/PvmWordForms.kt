package dev.panini.plugin.edit

import dev.panini.core.Lakara
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.SubantaDerivationRequest
import dev.panini.derivation.SubantaEngine
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.sankhya.PrimitiveSankhya
import dev.panini.sankhya.SankhyaVacana
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.vyakaranam.ast.Vikarana
import dev.panini.vyakaranam.ast.grammaticalInvocations
import dev.panini.vyakaranam.ast.semanticKey

/** Another form of the word at the caret: what it is called, how it is spoken, and what is written for it. */
internal data class WordForm(val label: String, val surface: String, val edit: Edit)

/** The cases and numbers of a noun, the persons and tenses of a verb. Only the endings change; the stem stays as it is written. */
internal object PvmWordForms {
    private val cases = listOf("प्रथमा", "द्वितीया", "तृतीया", "चतुर्थी", "पञ्चमी", "षष्ठी", "सप्तमी")
    private val numbers = mapOf(Vacana.EKAVACANA to "एकवचनम्", Vacana.DVIVACANA to "द्विवचनम्", Vacana.BAHUVACANA to "बहुवचनम्")
    private val persons = mapOf("PRATHAMA" to "प्रथमपुरुषः", "MADHYAMA" to "मध्यमपुरुषः", "UTTAMA" to "उत्तमपुरुषः")

    /** 3.4.113, 3.4.114, 3.4.115: the tenses whose endings are sārvadhātuka take the vikaraṇa of the root, or यक्. */
    val sarvadhatuka = setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG, Lakara.LING)
    private val tenses = listOf(Lakara.LAT, Lakara.LOT, Lakara.LANG, Lakara.LING, Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LUNG, Lakara.LRNG)

    fun of(text: String, word: Pada): List<WordForm> = when (word) {
        is SubantaPada -> noun(text, word)
        is TingantaPada -> if (word.priorAction == null) verb(text, word) else emptyList()
        else -> emptyList()
    }

    private fun noun(text: String, word: SubantaPada): List<WordForm> {
        val range = word.range ?: return emptyList()
        val ending = WordParts(text, range).parts.takeIf { it.size > 1 }?.last() ?: return emptyList()
        if (SupAffix.candidates(ending.text).isEmpty()) return emptyList()
        val stem = word.pratipadika.semanticKey()
        val linga = runCatching { PaninianPratipadikaLexicon.findPratipadika(stem) }.getOrNull()?.linga?.firstOrNull() ?: dev.panini.core.Linga.PUMS
        // A number word below twenty has its own number: द्वि is dual, त्रि plural.
        val own = PrimitiveSankhya.fromAnnotatedPratipadika(stem)?.value?.let(SankhyaVacana::requiredFor)
        val engine = SubantaEngine()
        return SupAffix.entries.filter { it.vibhakti.ordinal < cases.size && (own == null || it.vacana == own) }.mapNotNull { sup ->
            if (sup.initialSurface == ending.text) return@mapNotNull null
            val surface = runCatching { engine.derive(SubantaDerivationRequest(stem, sup.vibhakti, sup.vacana, linga)).final.surface }.getOrNull() ?: return@mapNotNull null
            WordForm("${cases[sup.vibhakti.ordinal]} ${numbers[sup.vacana]}", surface, ending.copy(text = sup.initialSurface))
        }
    }

    private fun verb(text: String, word: TingantaPada): List<WordForm> {
        val range = word.range ?: return emptyList()
        val parts = WordParts(text, range).parts
        val ting = TingAffix.fromUpadesha(word.ting.text) ?: return emptyList()
        if (parts.size < 3 || parts.last().text != ting.upadesha || parts[parts.size - 2].text != word.lakara.upadesha) return emptyList()
        val head = parts.dropLast(2).map(Edit::text)
        fun form(label: String, lakara: Lakara, affix: TingAffix): WordForm? {
            val written = write(head, word, lakara, affix.upadesha)
            // लृङ् comes back as the command it tries out (§19.5), and is not offered.
            val spoken = spoken(written)?.takeIf { it.first.lakara == lakara } ?: return null
            // A tense that would turn a passive verb into an active one, or the other way, is another sentence.
            if (spoken.first.isKarmani != word.isKarmani) return null
            return WordForm(label, spoken.second, Edit(range, written))
        }
        return TingAffix.entries.filter { it.pada == ting.pada && it != ting }
            .mapNotNull { form("${persons[it.purusha.name]} ${numbers[it.vacana]}", word.lakara, it) } +
            tenses.filter { it != word.lakara }.mapNotNull { form(it.upadesha, it, ting) }
    }

    /** The verb with another tense and ending; the vikaraṇa goes where the tense takes none, and यक् comes where a passive needs it. */
    fun write(head: List<String>, word: TingantaPada, lakara: Lakara, ending: String, passive: Boolean = word.isKarmani): String {
        val vikarana = Vikarana.entries.firstOrNull { it.upadesha == head.last() && head.size > 1 && word.vikarana == it }
        val root = if (vikarana == null) head else head.dropLast(1)
        val between = when {
            lakara !in sarvadhatuka -> emptyList()
            passive -> listOf(Vikarana.YAK.upadesha)
            vikarana == null || vikarana == Vikarana.YAK -> emptyList()
            else -> listOf(vikarana.upadesha)
        }
        return (root + between + lakara.upadesha + ending).joinToString(" + ")
    }

    /** The verb written as [source] and its spoken form, or null where the grammar does not reach one. */
    fun spoken(source: String): Pair<TingantaPada, String>? {
        val body = (parsed("$source ।")?.items?.singleOrNull() as? Ukti)?.body ?: return null
        val word = body.grammaticalInvocations().singleOrNull()?.vakya?.padas?.filterIsInstance<TingantaPada>()?.singleOrNull() ?: return null
        return runCatching { PvmUktiSadhaka().sadhayaTinganta(word) }.getOrNull()?.takeIf { '+' !in it && it.isNotBlank() }?.let { word to it }
    }
}
