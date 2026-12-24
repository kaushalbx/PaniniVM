package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalMeaning
import dev.panini.derivation.TermKind
import dev.panini.shiksha.DevanagariParser
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.3.22 सद्यःपरुत्परार्यैषमःपरेद्यव्यद्यपूर्वेद्युरन्येद्युरन्यतरेद्युरितरेद्युरपरेद्युरधरेद्युरुभयेद्युरुत्तरेद्युः: words for a day or a year, laid down
 * with their stem, substitute, affix and sense together (Kāśikā: सर्वमेतद् निपातनाद् लभ्यते).
 */
object SadyahparutPararyaishamahSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.22", text = "सद्यःपरुत्परार्यैषमःपरेद्यव्यद्यपूर्वेद्युरन्येद्युरन्यतरेद्युरितरेद्युरपरेद्युरधरेद्युरुभयेद्युरुत्तरेद्युः",
    hindiExplanation = "दिन और वर्ष अर्थ में सद्यः, परुत्, परारि, ऐषमः, परेद्यवि, अद्य, पूर्वेद्युः आदि निपातित हैं।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530022,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    /** The id of the affix this sūtra lays down; 1.1.38 knows it by this. */
    const val AFFIX_ID = "nipatita-5-3-22"

    /** The sense and stem, and the substitute and affix laid down for them. */
    private val laidDown: Map<Pair<DerivationalMeaning, String>, Pair<String, String>> = buildMap {
        put(DerivationalMeaning.AHAN to "समान", "स" to "द्यस्")
        put(DerivationalMeaning.SAMVATSARA to "पूर्व", "पर्" to "उत्")
        put(DerivationalMeaning.SAMVATSARA to "पूर्वतर", "पर्" to "आरि")
        put(DerivationalMeaning.SAMVATSARA to "इदम्", "ऐ" to "षमस्")
        put(DerivationalMeaning.AHAN to "पर", "पर्" to "एद्यवि")
        put(DerivationalMeaning.AHAN to "इदम्", "अ" to "द्य")
        listOf("पूर्व", "अन्य", "अन्यतर", "इतर", "अपर", "अधर", "उभय", "उत्तर").forEach { put(DerivationalMeaning.AHAN to it, it + "्" to "एद्युस्") }
    }

    /** Whether the sūtra itself names this stem in this sense, whatever 5.3.2 says of it. */
    fun names(meaning: DerivationalMeaning?, stem: String?): Boolean = laidDown.keys.any { it.first == meaning && it.second == stem }

    override fun matches(context: DerivationState): Boolean = "5.3.1" in context.activeAdhikaras &&
        context.allEffectiveTerms.singleOrNull()?.let { it.kind == TermKind.PRATIPADIKA && names(context.context.requestedMeaning, it.upadesha) } == true

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms.single()
        val (substitute, affix) = laidDown.getValue(context.context.requestedMeaning!! to stem.upadesha!!)
        return DerivationChange(PragdisiyaOperations.replace(context, stem, DevanagariParser.parse(substitute).varnas.map { it.varna }, sutra)
            .addTerm(DerivationTerm(AFFIX_ID, affix, TermKind.PRATYAYA, upadesha = affix, createdBySutra = sutra))
                .copy(stage = dev.panini.derivation.DerivationStage.IT_PROCESSED),
            "5.3.22 lays down the word whole: $substitute + $affix.")
    }
}
