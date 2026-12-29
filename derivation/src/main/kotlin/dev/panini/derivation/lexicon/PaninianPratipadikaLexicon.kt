package dev.panini.derivation.lexicon

import dev.panini.ganapatha.GanaPatha
import dev.panini.linganushasanam.LingaRuleContext
import dev.panini.linganushasanam.LinganushasanamEngine
import dev.panini.shiksha.toVarnas
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import dev.panini.vyakaranam.lexicon.PratipadikaLexicon
import dev.panini.vyakaranam.lexicon.StandardPratipadikaLexicon

/** Composes lexical metadata from Gaṇapāṭha and Liṅgānuśāsanam authorities. */
object PaninianPratipadikaLexicon : PratipadikaLexicon {
    private val lingaEngine = LinganushasanamEngine()

    override fun findPratipadika(text: String): PratipadikaEntry? {
        val normalized = text.trim()
        val base = StandardPratipadikaLexicon.findPratipadika(normalized)
        val ganas = GanaPatha.ganasContaining(normalized)
        // A Uṇādi derivative's vṛtti citation is sourced evidence. When its sūtra derives an अ-stem whose
        // attested feminine is that stem + आ, the आ is टाप् and the Liṅgānuśāsana assigns the gender.
        val unadi = UnadiLingaAttestations.find(normalized)
            ?.takeIf { base?.linga.isNullOrEmpty() && base?.lingaPratyaya == null }
        val tapFormed = unadi?.tapFormed == true
        // A derived action noun (योग: युज् + घञ्) brings its affix and the भाव sense of its vidhi sūtra.
        val krdanta = KrdantaLingaAttestations.find(normalized)?.takeIf { base?.lingaPratyaya == null }
        val pratyaya = base?.lingaPratyaya ?: krdanta?.pratyaya ?: "टाप्".takeIf { tapFormed }
        val linga = lingaEngine.resolveOrNull(LingaRuleContext(normalized,
            pratyaya = pratyaya,
            // 152 असन्तो द्व्यच्कः (तपः, पयः) and the other rules that count vowels.
            // A pronoun has the gender of what it stands for (असौ), and विद्वस् is an adjective in क्वसुँ.
            syllableCount = if (normalized in setOf("अदस्", "विद्वस्")) null else normalized.toVarnas().count { it is dev.panini.shiksha.Svara },
            semanticClasses = base?.lingaSemanticClasses.orEmpty() +
                (if (krdanta != null) KrdantaLingaAttestations.semanticClasses else emptySet())))
        // The Liṅgānuśāsana is the authority on gender (its enumerations give full sets, दण्ड पुंनपुंसक);
        // a Uṇādi citation supplies gender only where no Liṅgānuśāsana sūtra applies.
        if (base == null && ganas.isEmpty() && linga == null && unadi == null && krdanta == null) return null
        val ganaLinga = ganas.firstOrNull { it.genders.isNotEmpty() }

        return (base ?: PratipadikaEntry(normalized, emptySet())).copy(
            // An explicitly sourced lexical gender is stronger evidence than a
            // broad shape-based rule; the latter fills only undeclared gender.
            // A gaṇa whose sūtra states its gender (2.4.31 अर्धर्चाः पुंसि च: कोश is पुंनपुंसक) comes next.
            linga = base?.linga?.takeIf { it.isNotEmpty() } ?: linga?.lingas
                ?: ganaLinga?.genders ?: unadi?.lingas.orEmpty(),
            ganaNames = base?.ganaNames.orEmpty() + ganas.map { it.name },
            lingaRuleIds = base?.lingaRuleIds.orEmpty() + listOfNotNull(linga?.ruleId) +
                listOfNotNull(ganaLinga?.sutra?.takeIf { linga == null }) +
                unadi?.sutraNumbers.orEmpty().filter { linga == null && ganaLinga == null }.map { "उणादि $it" },
            lingaPratyaya = pratyaya,
            stemFormation = if (tapFormed) dev.panini.derivation.NominalStemFormation.AP
                else base?.stemFormation ?: dev.panini.derivation.NominalStemFormation.UNSPECIFIED,
        )
    }

    /** Declared stems enriched with Liṅgānuśāsanam and sourced lexical gender. */
    fun declaredPratipadikas(): List<PratipadikaEntry> =
        StandardPratipadikaLexicon.declaredPratipadikas().map { requireNotNull(findPratipadika(it.text)) }
}
