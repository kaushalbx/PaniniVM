package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/**
 * 5.4.77
 * अचतुरविचतुरसुचतुरस्त्रीपुंसधेन्वनडुहर्क्सामवाङ्मनसाक्षिभ्रुवदारगवोर्वष्ठीवपदष्ठीवनक्तंदिवरत्रिंदिवाहर्दिवसरजसनिःश्रेयसपुरुषायुषद्व्यायुषत्र्यायुषर्ग्यजुषजातोक्षमहोक्षवृद्धोक्षोपशुनगोष्ठश्वाः:
 * the words of the list are given ready-made, each in the one compound that the Kāśikā names for it: अचतुर in a bahuvrīhi; स्त्रीपुंसौ, धेन्वनडुहौ,
 * ऋक्सामे, वाङ्मनसे, अक्षिभ्रुवम्, दारगवम्, ऊर्वष्ठीवम्, पदष्ठीवम्, नक्तंदिवम्, रात्रिंदिवम्, अहर्दिवम् and ऋग्यजुषम् in a dvandva; सरजसम् and उपशुनम् in an avyayībhāva;
 * निःश्रेयसम्, पुरुषायुषम् and गोष्ठश्वः in a tatpuruṣa; द्व्यायुषम् in a dvigu; जातोक्षः in a karmadhāraya. In any other the word is as its members make it: पुरुषायुषी, जातोक्षा.
 */
object AcaturadicCanonicalSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.77",
    text = "अचतुरविचतुरसुचतुरस्त्रीपुंसधेन्वनडुहर्क्सामवाङ्मनसाक्षिभ्रुवदारगवोर्वष्ठीवपदष्ठीवनक्तंदिवरत्रिंदिवाहर्दिवसरजसनिःश्रेयसपुरुषायुषद्व्यायुषत्र्यायुषर्ग्यजुषजातोक्षमहोक्षवृद्धोक्षोपशुनगोष्ठश्वाः",
    hindiExplanation = "अचतुर, विचतुर, सुचतुर आदि शब्द अच् समासान्त के साथ निपातित हैं।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540077,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 60,
), SamasaSutra, UniversalSamasaTransformation {
    private enum class Whole(val linga: Linga?, val vacana: Vacana?) { ITS_OWN(null, null), NEUTER(Linga.NAPUMSAKA, null), ONE(Linga.NAPUMSAKA, Vacana.EKAVACANA), MASCULINE(Linga.PUMS, null) }

    /** A word of the list: its members as they are taught, the compound it is ready-made in, and the members as the word has them. */
    private class Word(val first: Set<String>, val last: Set<String>, val types: Set<SamasaType>, val firstForm: String?, val lastForm: String, val whole: Whole = Whole.ITS_OWN, val case: Vibhakti? = null)

    private val dvandva = setOf(SamasaType.DVANDVA)
    private val tatpurusha = setOf(SamasaType.TATPURUSA)
    private val diva = setOf("दिवा", "दिव")
    private val words = listOf(
        Word(setOf("नञ्", "अ", "वि", "सु"), setOf("चतुर्"), setOf(SamasaType.BAHUVRIHI), null, "चतुर"),
        Word(setOf("स्त्री"), setOf("पुंस्"), dvandva, null, "पुंस"),
        Word(setOf("धेनु"), setOf("अनडुह्"), dvandva, null, "अनडुह"),
        Word(setOf("ऋच्"), setOf("सामन्"), dvandva, null, "साम", Whole.NEUTER),
        Word(setOf("वाच्"), setOf("मनस्"), dvandva, "वाङ्", "मनस", Whole.NEUTER),
        Word(setOf("अक्षि"), setOf("भ्रू"), dvandva, null, "भ्रुव", Whole.ONE),
        Word(setOf("दार"), setOf("गो"), dvandva, null, "गव", Whole.ONE),
        Word(setOf("ऊरु"), setOf("अष्ठीवत्"), dvandva, null, "अष्ठीव", Whole.ONE),
        Word(setOf("पाद"), setOf("अष्ठीवत्"), dvandva, "पद्", "अष्ठीव", Whole.ONE),
        Word(setOf("नक्तम्"), diva, dvandva, "नक्तं", "दिव", Whole.ONE),
        Word(setOf("रात्रि", "रात्रिम्"), diva, dvandva, "रात्रिं", "दिव", Whole.ONE),
        Word(setOf("अहन्", "अहर्"), diva, dvandva, "अहर्", "दिव", Whole.ONE),
        Word(setOf("सह", "स"), setOf("रजस्"), setOf(SamasaType.AVYAYIBHAVA), null, "रजस"),
        Word(setOf("निस्"), setOf("श्रेयस्"), tatpurusha, null, "श्रेयस", Whole.NEUTER),
        Word(setOf("पुरुष"), setOf("आयुस्"), tatpurusha, null, "आयुष", Whole.NEUTER, Vibhakti.SASTHI),
        Word(setOf("द्वि", "त्रि"), setOf("आयुस्"), setOf(SamasaType.DVIGU), null, "आयुष", Whole.ONE),
        Word(setOf("ऋच्"), setOf("यजुस्"), dvandva, null, "यजुष", Whole.ONE),
        Word(setOf("जात", "महत्", "वृद्ध"), setOf("उक्षन्"), setOf(SamasaType.KARMADHARAYA), null, "उक्ष", Whole.MASCULINE),
        Word(setOf("उप"), setOf("श्वन्"), setOf(SamasaType.AVYAYIBHAVA), null, "शुन"),
        Word(setOf("गोष्ठ"), setOf("श्वन्"), tatpurusha, null, "श्व", Whole.MASCULINE, Vibhakti.SAPTAMI),
    )

    private fun word(context: SamasaRuleContext) = if (context.padas.size != 2) null else words.firstOrNull {
        context.samasaType in it.types && context.purvaPada.upadesha in it.first && context.uttaraPada.upadesha in it.last && (it.case == null || context.purvaPadaVibhakti == it.case) }

    override fun matches(context: SamasaRuleContext) = word(context) != null

    override fun apply(context: SamasaRuleContext): SamasaRuleResult.Formed {
        val word = requireNotNull(word(context))
        return formedWithMembers(context, listOfNotNull(word.firstForm?.let { 0 to it.toVarnas() }, 1 to word.lastForm.toVarnas()).toMap()).copy(linga = word.whole.linga, vacana = word.whole.vacana)
    }
}
