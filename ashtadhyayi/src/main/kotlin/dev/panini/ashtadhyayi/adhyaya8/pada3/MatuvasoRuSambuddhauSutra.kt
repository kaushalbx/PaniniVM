package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.1 मतुवसो रु सम्बुद्धौ छन्दसि: in the Veda a word in मतुप् or वसु takes रुँ for its final in the singular of address: मरुत्वः, हरिवः, मीढ्वः;
 * in speech हे गोमन्, हे पपिवन्. By its vārttikas वन् too (प्रातरित्वः), and भवत्, भगवत्, अघवत् optionally, in speech as well, with ओ for their अव:
 * हे भोः / हे भवन्, हे भगोः / हे भगवन्, हे अघोः / हे अघवन्. The affix is known by its upadeśa, never by the spelling.
 */
object MatuvasoRuSambuddhauSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.1",
    text = "मतुवसो रु सम्बुद्धौ छन्दसि",
    hindiExplanation = "वेद में सम्बुद्धि में मतुप्-अन्त और वसु-अन्त पद के अन्तिम वर्ण को रु होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = true,
    kramaValue = 830001,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
), DerivationSutra {
    private val affixes = setOf("मतुँप्", "मतुप्", "क्वसुँ", "क्वसु", "क्वनिप्", "वनिप्", "ङ्वनिप्")
    /** 6.1.12 gives these in क्वसु ready-made. */
    private val vasu = setOf("दाश्वस्", "साह्वस्", "मीढ्वस्")
    private val bhavadadi = setOf("भवत्", "भगवत्", "अघवत्")
    private val ava = listOf(Svara.A, Vyanjana.VA, Svara.A, Vyanjana.NA)

    private fun target(state: DerivationState): DerivationTerm? {
        val rupa = state.context.rupa
        if (!rupa.isVocative || rupa.vacana != Vacana.EKAVACANA || rupa.linga != Linga.PUMS) return null
        val word = state.terms.singleOrNull()?.takeIf { it.varnas.lastOrNull() == Vyanjana.NA } ?: return null
        if (state.droppedTerms.none { it.sourceSupAffix == SupAffix.SU }) return null
        return word.takeIf { isBhavadadi(it) || state.context.has(DerivationalEnvironment.CHANDAS) &&
            (it.sourceSuffixUpadeshas.any(affixes::contains) || it.upadesha in vasu) }
    }

    private fun isBhavadadi(word: DerivationTerm) = word.upadesha in bhavadadi && word.varnas.takeLast(4) == ava

    override fun matches(context: DerivationState) = target(context) != null

    /** भोः and the rest are the option; मरुत्वः has none. */
    override val appliesByDefault = false

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val word = requireNotNull(target(state))
        if (!isBhavadadi(word)) return listOf(DerivationChange(state.substituteFinalVarnaWithRutva(word.id, sutra),
            "8.3.1 substitutes रुँ for the final of ${word.surface} in address, in the Veda."))
        val short = state.replaceTermVarnaRange(word.id, word.varnas.size - 4, 3, listOf(Svara.O), annotationSources = mapOf(0 to 0), sutra = sutra)
        return listOf(DerivationChange(short.substituteFinalVarnaWithRutva(word.id, sutra),
            "8.3.1 (vārttika) optionally substitutes रुँ for the final of ${word.surface} and ओ for its अव."),
            DerivationChange(state, "8.3.1 (vārttika) declined.", applied = false))
    }
}
