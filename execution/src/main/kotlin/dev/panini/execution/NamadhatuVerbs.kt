package dev.panini.execution

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import dev.panini.derivation.DerivationalMeaning
import dev.panini.derivation.NamadhatuStems
import dev.panini.derivation.TingantaDerivationRequest
import dev.panini.derivation.TingantaEngine
import dev.panini.dhatupatha.Dhatu
import dev.panini.shiksha.Karmatva

/**
 * The verbs made of nouns (3.1.8–3.1.25) as the analysis of a sentence sees them: पुत्र + क्यच् in पुत्रीयति, शब्द + क्यङ् in शब्दायते, सेना + णिच् in सेनयति. They are roots by
 * 3.1.32 and no entries of the Dhātupāṭha. The five nouns that [DenominativeConversion] reads as another kind stay with it.
 */
object NamadhatuVerbs {
    /** What each affix gives: the pada (1.3.12, 1.3.74, 1.3.78, 1.3.90) and whether an object may stand beside the verb: पुत्रीयति छात्रम् (3.1.10), मुण्डयति माणवकम् (3.1.21). */
    private enum class Affix(val upadesha: String, val pada: PadaType, val karmatva: Karmatva, val artha: String, val hindi: String, val english: String) {
        KYAC("क्यच्", PadaType.PARASMAIPADA, Karmatva.SAKARMAKA, "आत्मेच्छायाम् आचारे च", "अपने लिए चाहना, या वैसा आचरण करना", "to wish for oneself, or to treat as"),
        KAMYAC("काम्यच्", PadaType.PARASMAIPADA, Karmatva.AKARMAKA, "आत्मेच्छायाम्", "अपने लिए चाहना", "to wish for oneself"),
        KYANG("क्यङ्", PadaType.ATMANEPADA, Karmatva.AKARMAKA, "आचारे करणे च", "वैसा आचरण करना, या करना", "to behave as, or to make"),
        KYASH("क्यष्", PadaType.UBHAYAPADA, Karmatva.AKARMAKA, "भवने", "वैसा होना", "to become"),
        NIC("णिच्", PadaType.UBHAYAPADA, Karmatva.SAKARMAKA, "करणे", "वैसा करना, या उससे करना", "to make so, or to do with it"),
        NING("णिङ्", PadaType.ATMANEPADA, Karmatva.SAKARMAKA, "करणे", "उससे करना", "to do with it"),
        KVIP("क्विप्", PadaType.PARASMAIPADA, Karmatva.AKARMAKA, "आचारे", "वैसा आचरण करना", "to behave as"),
    }

    private val roots = java.util.concurrent.ConcurrentHashMap<String, Dhatu>()

    /** The root that [stem] with [sanadi] is, or null when the noun takes no such affix. */
    fun root(stem: String, sanadi: List<String>): Dhatu? {
        val affix = Affix.entries.firstOrNull { sanadi == listOf(it.upadesha) } ?: return null
        if (affix in setOf(Affix.NIC, Affix.NING) && !NamadhatuStems.takesNic(stem)) return null
        return roots.getOrPut("${affix.upadesha}.$stem") {
            // 8.3.65 knows the root of अभिषेणयति by its noun.
            Dhatu(id = stem, krama = 0, upadesha = stem, sourceSurface = stem, artha = affix.artha, arthaHindi = affix.hindi, arthaEnglish = affix.english,
                gana = DhatuGana.BHVADI, pada = if (affix == Affix.KVIP) dev.panini.ashtadhyayi.vartika.adhyaya3.pada1.AcareKvipVartika.pada(stem) else NamadhatuStems.naming(stem, affix.upadesha)?.pada(stem) ?: affix.pada, karmatva = affix.karmatva)
        }
    }

    /** The verbs [noun] makes, each in the third person singular with the sūtra that gives its affix, for the editors to offer. */
    internal fun of(noun: String): List<AffixSuggestions.Suggestion> = Affix.entries.mapNotNull { affix ->
        val root = root(noun, listOf(affix.upadesha)) ?: return@mapNotNull null
        val made = runCatching { engine.derive(TingantaDerivationRequest(noun, Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LAT, sanadiPratyayas = listOf(affix.upadesha),
            pada = if (root.pada == PadaType.ATMANEPADA) PadaType.ATMANEPADA else PadaType.PARASMAIPADA, nama = meaning(noun, listOf(affix.upadesha)))) }.getOrNull() ?: return@mapNotNull null
        val rule = made.applications.firstOrNull { it.sutra.removePrefix("vartika:").substringBefore(':') in makers }?.sutra ?: return@mapNotNull null
        AffixSuggestions.Suggestion(affix.upadesha, made.final.surface, rule, affix.english)
    }

    private val engine by lazy { TingantaEngine() }
    private val makers = (8..25).mapTo(mutableSetOf()) { "3.1.$it" }

    /** What the derivation of the word is to be told: the sense of a णिच् or णिङ् after a noun, and that of a sūtra which names the noun; the other affixes say their own. */
    internal fun meaning(stem: String, sanadi: List<String>): DerivationalMeaning? = NamadhatuStems.naming(stem, sanadi.single())?.meaning ?: DerivationalMeaning.NAMA_KARANA.takeIf { sanadi == listOf("णिच्") || sanadi == listOf("णिङ्") }
}
