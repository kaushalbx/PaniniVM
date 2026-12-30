package dev.panini.derivation

import dev.panini.analysis.ParticipantFacts
import dev.panini.analysis.VibhaktiRuleContext
import dev.panini.analysis.VibhaktiRuleResult
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.GatiSamjnaSutra
import dev.panini.ashtadhyayi.KarmapravacaniyaSutra
import dev.panini.ashtadhyayi.NipataNaming
import dev.panini.ashtadhyayi.NipataUse
import dev.panini.ashtadhyayi.adhyaya2.pada3.KarmapravacaniyayukteDvitiyaSutra
import dev.panini.ashtadhyayi.adhyaya2.pada3.PancamyApangParibhihSutra
import dev.panini.ashtadhyayi.adhyaya2.pada3.PratinidhiPratidaneCaYasmatSutra
import dev.panini.ashtadhyayi.adhyaya2.pada3.YasmadAdhikamYasyaCesvaravacanamTatraSaptamiSutra
import dev.panini.core.Karaka
import dev.panini.core.Vibhakti
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.ganapatha.GanaPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas
import dev.panini.vyakaranam.ast.AvyayaPada

/**
 * A particle and what comes of its name (1.4.56–1.4.98): the word of a gati with क्त्वा is one compound and takes ल्यप् (2.2.18, 7.1.37: अलंकृत्य), and a
 * कर्मप्रवचनीय asks a case of its noun (2.3.8–2.3.11). What is meant by the particle the speaker states.
 */
class NipataEngine(private val krdanta: KrdantaEngine = KrdantaEngine(), private val sandhi: SandhiEngine = SandhiEngine()) {
    /** The names the word may have, the first by what a sūtra gives; an empty list is a word with none of them. */
    fun namings(use: NipataUse): List<List<NipataNaming>> {
        val governing = karmapravacaniyas.filter { it.matches(use) }.map { it.apply(use) }
        val gati = (gatis.filter { it.matches(use) }.map { it.apply(use) } + byGana(use)).firstOrNull()
        val withVerb = when { gati == null -> listOf(emptyList()); gati.optional -> listOf(listOf(gati), emptyList()); else -> listOf(listOf(gati)) }
        // 1.4.1 आ कडारादेका संज्ञा: a कर्मप्रवचनीय is no gati.
        return when { governing.isEmpty() -> withVerb; governing.all { it.optional } -> listOf(governing) + withVerb; else -> listOf(governing) }
    }

    /** 1.4.60, 1.4.61 and 1.4.74 by their gaṇas; those of साक्षात्प्रभृति with कृ, as an option. */
    private fun byGana(use: NipataUse): List<NipataNaming> = when {
        use.root == null -> emptyList()
        GanaPatha.contains(PRADI, use.word) -> listOf(NipataNaming("1.4.60", Samjna.GATI, false))
        GanaPatha.contains(URYADI, use.word) -> listOf(NipataNaming("1.4.61", Samjna.GATI, false))
        GanaPatha.contains(SAKSHATPRABHRTI, use.word) && use.withKr -> listOf(NipataNaming("1.4.74", Samjna.GATI, true))
        else -> emptyList()
    }

    /** The word with the क्त्वा of its root: अलंकृत्य as a gati, अलम् कृत्वा as two words. */
    fun gerunds(use: NipataUse): List<String> {
        val root = requireNotNull(use.root?.let(DhatuPatha::find)) { "A gati goes with a root." }
        return namings(use).flatMap { names ->
            if (names.none { it.samjna == Samjna.GATI }) return@flatMap listOf(use.word + " " + krdanta.derive(KrdantaDerivationRequest(root.id, Samjna.KTVA)).final.surface)
            // The ल्यप् word is made after a prefix that changes nothing in it, and the gati then joins it.
            krdanta.deriveAll(KrdantaDerivationRequest(root.id, Samjna.KTVA, upasarga = "वि")).map { made ->
                val stem = made.final.terms.filter { it.id != "upasarga_1" }.joinToString("") { it.surface }.toVarnas().toDevanagari()
                sandhi.render(sandhi.join(pada("gati", use.word, Samjna.GATI), pada("krdanta", stem)))
            }
        }.distinct()
    }

    private fun pada(id: String, text: String, vararg samjnas: Samjna) = SandhiEngine.Pada(DerivationTerm(id, text, TermKind.PRATIPADIKA, upadesha = text), samjnas = samjnas.toSet())

    /** The cases a noun may stand in with the कर्मप्रवचनीय, each with the sūtra that gives it; none where the particle asks for no case (1.4.93–1.4.96). */
    fun cases(use: NipataUse): Map<Vibhakti, String> = namings(use).first().filter { it.samjna == Samjna.KARMAPRAVACANIYA }.mapNotNull { naming ->
        val asked = VibhaktiRuleContext(Karaka.ANIRDHARITA, Vibhakti.entries.toSet(),
            participant = ParticipantFacts("noun", AvyayaPada(use.word, use.word), Vibhakti.entries.toSet(), semanticRelations = naming.relations))
        rules.firstOrNull { it.matches(asked) }?.let { rule -> (rule.apply(asked) as? VibhaktiRuleResult.Assigned)?.let { it.vibhakti to rule.number } }
    }.toMap()

    private companion object {
        const val PRADI = 4
        const val URYADI = 5
        const val SAKSHATPRABHRTI = 6
        val gatis by lazy { Ashtadhyayi.cataloguedSutras.filterIsInstance<GatiSamjnaSutra>().sortedBy { it.kramaValue } }
        val karmapravacaniyas by lazy { Ashtadhyayi.cataloguedSutras.filterIsInstance<KarmapravacaniyaSutra>().sortedBy { it.kramaValue } }
        val rules = listOf(YasmadAdhikamYasyaCesvaravacanamTatraSaptamiSutra, PancamyApangParibhihSutra, PratinidhiPratidaneCaYasmatSutra, KarmapravacaniyayukteDvitiyaSutra)
    }
}
