package dev.panini.derivation.lexicon

import dev.panini.ganapatha.GanaPatha
import dev.panini.linganushasanam.LingaRuleContext
import dev.panini.linganushasanam.LinganushasanamEngine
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
        val pratyaya = base?.lingaPratyaya ?: "टाप्".takeIf { tapFormed }
        val linga = lingaEngine.resolveOrNull(LingaRuleContext(normalized,
            pratyaya = pratyaya,
            semanticClasses = base?.lingaSemanticClasses.orEmpty()))
        // The Liṅgānuśāsana is the authority on gender (its enumerations give full sets, दण्ड पुंनपुंसक);
        // a Uṇādi citation supplies gender only where no Liṅgānuśāsana sūtra applies.
        if (base == null && ganas.isEmpty() && linga == null && unadi == null) return null

        return (base ?: PratipadikaEntry(normalized, emptySet())).copy(
            // An explicitly sourced lexical gender is stronger evidence than a
            // broad shape-based rule; the latter fills only undeclared gender.
            linga = base?.linga?.takeIf { it.isNotEmpty() } ?: linga?.lingas
                ?: unadi?.lingas.orEmpty(),
            ganaNames = base?.ganaNames.orEmpty() + ganas.map { it.name },
            lingaRuleIds = base?.lingaRuleIds.orEmpty() + listOfNotNull(linga?.ruleId) +
                unadi?.sutraNumbers.orEmpty().filter { linga == null }.map { "उणादि $it" },
            lingaPratyaya = pratyaya,
            stemFormation = if (tapFormed) dev.panini.derivation.NominalStemFormation.AP
                else base?.stemFormation ?: dev.panini.derivation.NominalStemFormation.UNSPECIFIED,
        )
    }

    /** Declared stems enriched with Liṅgānuśāsanam and sourced lexical gender. */
    fun declaredPratipadikas(): List<PratipadikaEntry> =
        StandardPratipadikaLexicon.declaredPratipadikas().map { requireNotNull(findPratipadika(it.text)) }
}
