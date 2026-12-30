package dev.panini.analysis

import dev.panini.core.Lakara
import dev.panini.core.Linga
import dev.panini.core.PadaType
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.SanskritValue
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ParyantaRangePada
import dev.panini.vyakaranam.ast.Pratipadika
import dev.panini.vyakaranam.ast.SamasaPratipadika
import dev.panini.vyakaranam.ast.AryabhatiyaPada
import dev.panini.vyakaranam.ast.BhutasamkhyaPada
import dev.panini.vyakaranam.ast.KatapayadiPada
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.SankhyaAbhyasaPada
import dev.panini.vyakaranam.ast.SankhyaPada
import dev.panini.vyakaranam.ast.SankhyaPratipadika
import dev.panini.vyakaranam.ast.SankhyaPuranaPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.UnadyantaPratipadika
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import dev.panini.vyakaranam.lexicon.VyakaranamLexicon

data class SubantaAnalysis(
    val pada: dev.panini.vyakaranam.ast.SupBearingPada,
    val lexicalEntry: PratipadikaEntry?,
    val supCandidates: List<SupAffix>,
    val linga: Set<Linga>,
    /** Intrinsic value evidence without replacing the parser-owned pada node. */
    val semanticValue: SanskritValue? = null,
) {
    /** Compatibility view; semantic analysis must use [supCandidates]. */
    val sup: SupAffix get() = supCandidates.first()
}

data class TingantaAnalysis(
    val pada: TingantaPada,
    val lexicalEntry: Dhatu?,
    val ting: TingAffix,
    val lakara: Lakara,
)

sealed interface PadaAnalysis {
    val pada: Pada
}

data class AnalyzedSubanta(
    override val pada: dev.panini.vyakaranam.ast.SupBearingPada,
    val analysis: SubantaAnalysis,
) : PadaAnalysis

data class AnalyzedTinganta(
    override val pada: TingantaPada,
    val analysis: TingantaAnalysis,
) : PadaAnalysis

data class AnalyzedAvyaya(
    override val pada: AvyayaPada,
) : PadaAnalysis

data class AnalyzedSamuccita(
    override val pada: SamuccitaSubanta,
    val members: List<SubantaAnalysis>,
) : PadaAnalysis

data class AnalyzedParyantaRange(
    override val pada: ParyantaRangePada,
) : PadaAnalysis

/** Resolves encoded numeral syntax before it becomes a typed numeral prātipadika. */
fun interface SankhyaPadaValueResolver {
    fun resolve(pada: Pada): SanskritValue?
}

private fun encodedSankhyaValue(pada: Pada): SanskritValue.Sankhya? {
    val value = when (pada) {
        is SankhyaPada -> pada.value
        is KatapayadiPada -> pada.value
        is AryabhatiyaPada -> pada.value
        is BhutasamkhyaPada -> pada.value
        else -> null
    } ?: return null
    val word = when (pada) {
        is SankhyaPada -> pada.stems.joinToString(" ")
        is KatapayadiPada -> pada.word
        is AryabhatiyaPada -> pada.word
        is BhutasamkhyaPada -> pada.terms.joinToString(" ")
        else -> pada.sourceText
    }
    return SanskritValue.Sankhya(value, word)
}

class PadaAnalyzer(
    private val lexicon: VyakaranamLexicon,
    val validatePadaCompatibility: Boolean = true,
    private val sankhyaValueResolver: SankhyaPadaValueResolver = SankhyaPadaValueResolver(::encodedSankhyaValue),
    private val allowUnresolvedDhatu: Boolean = false,
) {
    fun findDhatu(prakriti: dev.panini.vyakaranam.ast.DhatuPrakriti): Dhatu? = lexicon.findDhatu(prakriti.mulaDhatu)

    fun analyze(pada: Pada): PadaAnalysis =
        when (pada) {
            is SubantaPada ->
                AnalyzedSubanta(
                    pada = pada,
                    analysis = analyzeSubanta(pada),
                )

            is TingantaPada ->
                AnalyzedTinganta(
                    pada = pada,
                    analysis = analyzeTinganta(pada),
                )

            is AvyayaPada ->
                AnalyzedAvyaya(pada)

            is SamuccitaSubanta ->
                AnalyzedSamuccita(
                    pada = pada,
                    members = pada.members.map { member ->
                        if (member is SubantaPada) analyzeSubanta(member)
                        else (analyze(member) as AnalyzedSubanta).analysis
                    },
                )

            is ParyantaRangePada -> AnalyzedParyantaRange(pada)

            is SankhyaPada -> analyzeSankhya(pada, pada.sup)

            is SankhyaPuranaPada -> AnalyzedSubanta(pada, SubantaAnalysis(
                pada = pada,
                lexicalEntry = null,
                supCandidates = pada.sup.affixCandidates.takeIf { it.isNotEmpty() }
                    ?: error("सुप्प्रत्ययस्य विवरणं न प्राप्तम्: ${pada.sup.text}"),
                linga = emptySet(),
            ))

            is SankhyaAbhyasaPada ->
                AnalyzedAvyaya(
                    pada = AvyayaPada(pada.sourceText, pada.sourceText,
                        derivation = dev.panini.vyakaranam.ast.AvyayaTaddhitaDerivation(
                            pratipadika = pada.stems.dropLast(1).joinToString("+"),
                            pratyaya = pada.stems.last(),
                        )),
                )

            is KatapayadiPada -> analyzeSankhya(pada, pada.sup)

            is AryabhatiyaPada -> analyzeSankhya(pada, pada.sup)

            is BhutasamkhyaPada -> analyzeSankhya(pada, pada.sup)
        }

    private fun analyzeSankhya(pada: Pada, sup: dev.panini.vyakaranam.ast.SupPratyaya): AnalyzedSubanta {
        // कति (किम् + डति, 5.2.41) is a saṅkhyā by 1.1.25 whose number is what is asked:
        // its case is known, its value is not.
        if (pada is dev.panini.vyakaranam.ast.SankhyaPada && (pada.stems.map(String::trim) == listOf("किम्", "डति")))
            return AnalyzedSubanta(pada, SubantaAnalysis(pada, null, SupAffix.candidates(sup.text).takeIf { it.isNotEmpty() }
                ?: error("सुप्प्रत्ययस्य विवरणं न प्राप्तम्: ${sup.text}"), emptySet()))
        val semanticValue = requireNotNull(sankhyaValueResolver.resolve(pada)) {
            "सङ्ख्यायाः अर्थः न निर्धारितः: ${pada.sourceText}"
        }
        if (semanticValue is SanskritValue.Purana) {
            require(pada is dev.panini.vyakaranam.ast.SupBearingPada)
            return AnalyzedSubanta(pada, SubantaAnalysis(pada, null,
                sup.affixCandidates.takeIf { it.isNotEmpty() }
                    ?: error("सुप्प्रत्ययस्य विवरणं न प्राप्तम्: ${sup.text}"), emptySet()))
        }
        require(semanticValue is SanskritValue.Sankhya || semanticValue is SanskritValue.MahaSankhya) { "Numeral analysis requires cardinal or ordinal value evidence." }
        require(pada is dev.panini.vyakaranam.ast.SupBearingPada)
        return AnalyzedSubanta(
            pada = pada,
            analysis = SubantaAnalysis(
                pada = pada,
                lexicalEntry = null,
                supCandidates = SupAffix.candidates(sup.text).takeIf { it.isNotEmpty() }
                    ?: error("सुप्प्रत्ययस्य विवरणं न प्राप्तम्: ${sup.text}"),
                linga = emptySet(),
                semanticValue = semanticValue,
            ),
        )
    }

    fun analyzeSubanta(
        pada: SubantaPada,
    ): SubantaAnalysis {
        val lexicalText = lexicalPratipadikaText(pada.pratipadika)
        val lexicalEntry = lexicalText?.let(lexicon::findPratipadika)

        return SubantaAnalysis(
            pada = pada,
            lexicalEntry = lexicalEntry,
            supCandidates = pada.sup.affixCandidates.takeIf { it.isNotEmpty() } ?: error(
                "सुप्प्रत्ययस्य विवरणं न प्राप्तम्: ${pada.sup.text}"
            ),
            linga = lexicalEntry?.linga ?: setOf(),
        )
    }

    fun analyzeTinganta(
        pada: TingantaPada,
    ): TingantaAnalysis {
        val dhatu = lexicon.findDhatu(pada.dhatu.mulaDhatu)
        require(dhatu != null || allowUnresolvedDhatu) {
            "धातुपाठे धातुः न प्राप्तः: ${pada.dhatu.mulaDhatu}"
        }

        val tingAffix = requireNotNull(pada.ting.affix) {
            "तिङ्प्रत्ययस्य विवरणं न प्राप्तम्: ${pada.ting.text}"
        }

        require(pada.dhatu.sanadiAffixes.all { it != null }) {
            "Unknown sanādi affix: ${pada.dhatu.sanadiPratyayas.joinToString()}."
        }

        val passive = pada.isKarmani
        require(!validatePadaCompatibility || !passive || tingAffix.pada == PadaType.ATMANEPADA) {
            "भावकर्मणोः आत्मनेपदम् अपेक्षितम्: ${pada.ting.text}।"
        }

        // 1.3.17–1.3.85: the upasarga before some roots fixes, or adds, their pada.
        val niyamas = dhatu?.let { UpasargaPadaNiyamas.of(pada.upasargaIdentities, it.upadesha) }.orEmpty()
        val niyama = dhatu?.let { UpasargaPadaNiyamas.find(pada.upasargaIdentities, it.upadesha) }
        if (validatePadaCompatibility && niyama != null && pada.priorAction == null && !passive &&
            pada.dhatu.sanadiPratyayas.isEmpty()) {
            val both = setOf(PadaType.ATMANEPADA, PadaType.PARASMAIPADA)
            val lexical = when (val rootPada = dhatu.pada) { null, PadaType.UBHAYAPADA -> both; else -> setOf(rootPada) }
            // An unconditional niyama fixes the pada; a conditioned one adds its pada to the root's own here, and the
            // clause (VakyaAnalyzer) fixes an object-conditioned one once it knows whether the verb has an object.
            val allowed = UpasargaPadaNiyamas.allowedPadas(niyamas, lexical, hasKarman = null)
            require(tingAffix.pada in allowed) {
                "धातोः पदविरोधः: ${pada.upasargas.joinToString(" + ")} + ${dhatu.upadesha} ${niyama.sutra} (${niyama.text}) " +
                    "इति ${niyama.pada} अपेक्षते, किन्तु ${pada.ting.text} ${tingAffix.pada} सूचयति।"
            }
        }
        require(
            !validatePadaCompatibility ||
                niyama != null ||
                pada.priorAction != null ||
                passive ||
                pada.dhatu.sanadiPratyayas.isNotEmpty() ||
                dhatu?.pada == null ||
                dhatu.pada == PadaType.UBHAYAPADA ||
                // 1.3.66 भुजोऽनवने: भुङ्क्ते, eats; it stays parasmaipada for protecting.
                (dhatu.upadesha == "भुजँ" && dhatu.gana == dev.panini.core.DhatuGana.RUDHADI) ||
                // 1.3.61 म्रियतेर्लुङ्लिङोश्च: मृङ् is ātmanepada before a शित् affix, लुङ् and लिङ् only: ममार, मरिष्यति.
                (dhatu.upadesha == "मृङ्" && tingAffix.pada == PadaType.PARASMAIPADA && pada.lakara in
                    setOf(dev.panini.core.Lakara.LIT, dev.panini.core.Lakara.LUT, dev.panini.core.Lakara.LRT, dev.panini.core.Lakara.LRNG)) ||
                dhatu.pada == tingAffix.pada,
        ) {
            buildString {
                append("धातोः पदविरोधः: ")
                append(dhatu?.upadesha)
                append(" धातुः ")
                append(dhatu?.pada)
                append(" स्वीकरोति, किन्तु ")
                append(pada.ting.text)
                append(" ")
                append(tingAffix.pada)
                append(" सूचयति।")
            }
        }

        return TingantaAnalysis(
            pada = pada,
            lexicalEntry = dhatu,
            ting = tingAffix,
            lakara = pada.lakara,
        )
    }

    private fun lexicalPratipadikaText(
        pratipadika: Pratipadika,
    ): String? =
        when (pratipadika) {
            is MulaPratipadika -> pratipadika.text
            is SankhyaPratipadika -> pratipadika.sourceText
            is KridantaPratipadika -> null
            is UnadyantaPratipadika -> null
            is SamasaPratipadika -> null
        }
}
