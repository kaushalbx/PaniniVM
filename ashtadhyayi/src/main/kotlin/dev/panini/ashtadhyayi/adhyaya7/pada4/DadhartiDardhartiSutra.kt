package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.65: eighteen Vedic words are given ready-made (निपात्यन्ते). What the general rules do not yield in each is licensed by
 * the statement itself, so the sūtra gives the word whole for its root and affix; [Stated.irregular] is what the Kāśikā says
 * is irregular. कनिक्रदत् is its लुङ् (अक्रन्दीत् in common speech), मर्मृज्य its लिट्.
 */
object DadhartiDardhartiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.65",
    text = "दाधर्तिदर्धर्तिदर्धर्षिबोभूतुतेतिक्तेऽलर्ष्यापनीफणत्संसनिष्यदत्करिक्रत्कनिक्रदद्भरिभ्रद्दविध्वतोदविद्युतत्तरित्रतःसरीसृपतंवरीवृजन्मर्मृज्यागनीगन्तीति च",
    hindiExplanation = "वेद में दाधर्ति, दर्धर्ति आदि अठारह रूप निपातन से सिद्ध होते हैं।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740065,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    data class Stated(val word: String, val root: String, val upasarga: String?, val affix: String, val lakara: Lakara?, val irregular: String)

    val words: List<Stated> = listOf(
        Stated("दाधर्ति", "धृञ्", null, "तिप्", Lakara.LAT, "अभ्यासस्य दीर्घत्वम्"),
        Stated("दर्धर्ति", "धृञ्", null, "तिप्", Lakara.LAT, "अभ्यासस्य रुक्"),
        Stated("दर्धर्षि", "धृञ्", null, "सिप्", Lakara.LAT, "अभ्यासस्य रुक्"),
        Stated("बोभूतु", "भू", null, "तिप्", Lakara.LOT, "गुणाभावः"),
        Stated("तेतिक्ते", "तिजँ", null, "त", Lakara.LAT, "यङ्लुक्यात्मनेपदम्"),
        Stated("अलर्षि", "ऋ", null, "सिप्", Lakara.LAT, "हलादिःशेषाभावः, रेफस्य लत्वम्"),
        Stated("आपनीफणत्", "फणँ", "आङ्", "शतृँ", null, "अभ्यासस्य नीक्"),
        Stated("संसनिष्यदत्", "स्यन्दूँ", "सम्", "शतृँ", null, "अभ्यासस्य निक्, धातोः षत्वम्"),
        Stated("करिक्रत्", "डुकृञ्", null, "शतृँ", null, "चुत्वाभावः, रिक्"),
        Stated("कनिक्रदत्", "क्रदिँ", null, "तिप्", Lakara.LUNG, "च्लेरङ्, चुत्वाभावः, निक्"),
        Stated("भरिभ्रत्", "डुभृञ्", null, "शतृँ", null, "इत्वजश्त्वाभावः, रिक्"),
        Stated("दविध्वतः", "ध्वृ", null, "शतृँ + जस्", null, "विक्, ऋलोपः"),
        Stated("दविद्युतत्", "द्युतँ", null, "शतृँ", null, "सम्प्रसारणाभावः, अत्त्वम्, विक्"),
        Stated("तरित्रतः", "तॄ", null, "शतृँ + ङस्", null, "रिक्"),
        Stated("सरीसृपतम्", "सृपॢँ", null, "शतृँ + अम्", null, "रीक्"),
        Stated("वरीवृजत्", "वृजीँ", null, "शतृँ", null, "रीक्"),
        Stated("मर्मृज्य", "मृजूँ", null, "तिप्", Lakara.LIT, "रुक्, धातोर्युक्"),
        Stated("आगनीगन्ति", "गमॢँ", "आङ्", "तिप्", Lakara.LAT, "चुत्वाभावः, नीक्"),
    )

    /** The state the statement speaks of: the root, its upasarga and the affix, in the Veda. */
    fun initial(stated: Stated): DerivationState {
        val dhatu = dev.panini.dhatupatha.DhatuPatha.all.first { it.upadesha == stated.root }
        return DerivationState(
            terms = listOfNotNull(stated.upasarga?.let { DerivationTerm("upasarga_1", it, TermKind.PRATIPADIKA, upadesha = it) },
                DerivationTerm.fromDhatu(dhatu), DerivationTerm("affix", stated.affix, TermKind.PRATYAYA, upadesha = stated.affix)),
            context = DerivationalContext(environments = setOf(DerivationalEnvironment.CHANDAS), rupa = Rupa(lakara = stated.lakara)))
    }

    /** The words stated for this root, upasarga, affix and lakāra; दाधर्ति and दर्धर्ति share theirs. */
    private fun stated(context: DerivationState): List<Stated> {
        if (sutra in context.appliedSutras || !context.context.has(DerivationalEnvironment.CHANDAS)) return emptyList()
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return emptyList()
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: return emptyList()
        val affix = context.terms.lastOrNull()?.takeIf { it.id == "affix" } ?: return emptyList()
        val upasarga = context.terms.first().takeIf { it.id == "upasarga_1" }?.upadesha
        return words.filter { it.root == upadesha && it.upasarga == upasarga && it.affix == affix.upadesha &&
            it.lakara == context.context.rupa.lakara }
    }

    override fun matches(context: DerivationState) = stated(context).isNotEmpty()
    override val hasAlternatives = true
    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> = stated(state).map { it ->
        DerivationChange(state.copy(terms = listOf(DerivationTerm("nipatana", it.word, TermKind.PRATIPADIKA, upadesha = it.word, createdBySutra = sutra)),
            stage = DerivationStage.FINAL), "7.4.65 gives ${it.word} ready-made (${it.irregular}).")
    }
}
