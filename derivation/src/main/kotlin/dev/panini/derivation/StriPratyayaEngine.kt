package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.Linga
import dev.panini.core.ItMarker
import dev.panini.shiksha.Samjna
import dev.panini.sutra.SutraStage

data class StriPratyayaRequest(
    val stem: String,
    val samjna: Samjna = Samjna.TAP,
    /** Markers established by the actual stem-forming affix derivation. */
    val sourceAffixItMarkers: Set<ItMarker> = emptySet(),
    /** The kṛt affix and root of the stem, where it has them: 6.4.131 makes जग्मुषी from जग्मिवस्. */
    val sourceSuffixUpadeshas: Set<String> = emptySet(),
    val sourceDhatuId: String? = null,
    /** What the caller states of the stem, such as `DVIGU` for 4.1.21. */
    val environments: Set<DerivationalEnvironment> = emptySet(),
    /** The members of the stem, where it is a compound (चन्द्र and मुख of चन्द्रमुख). */
    val purvapada: String? = null,
    val uttarapada: String? = null,
)

/** A feminine stem and how it was made; two steps where one affix brings another (गार्ग्य + ष्फ + ङीष्). */
data class FeminineForm(val stem: String, val affix: String?, val steps: List<DerivationResult>)

class StriPratyayaEngine(
    private val pipeline: DerivationPipeline = DerivationPipeline(
        stages = listOf(SutraStage.PRATYAYA_SELECTION, SutraStage.IT_PROCESSING, SutraStage.ANGAKARYA, SutraStage.VOWEL_SANDHI, SutraStage.SANDHI, SutraStage.SIBILANT_SANDHI),
        sutrasForStage = Ashtadhyayi::striPratyayaSutrasAt,
        computeSvaraAtCompletion = false,
    ),
) {
    fun derive(request: StriPratyayaRequest): DerivationResult {
        val initial = buildInitialState(request)
        val result = pipeline.derive(initial)
        val requestedUpadesha = when (request.samjna) {
            Samjna.TAP -> "टाप्"
            Samjna.NIP -> "ङीप्"
            Samjna.NIS -> "ङीष्"
            Samjna.NIN -> "ङीन्"
            Samjna.TI_PRATYAYA -> "ति"
            Samjna.DAP -> "डाप्"
            Samjna.CAP -> "चाप्"
            Samjna.UNG -> "ऊङ्"
            else -> throw IllegalArgumentException("Unsupported feminine affix: ${request.samjna}")
        }
        require(result.applications.any { application ->
            application.delta.addedTerms.any { it.upadesha == requestedUpadesha }
        }) { "No supported rule licenses $requestedUpadesha after ${request.stem}." }
        return result.completeSvara()
    }

    /** The forms the options of the aṅga sūtras give: तुदन्ती, तुदती (7.1.80). */
    fun deriveAll(request: StriPratyayaRequest): List<DerivationResult> =
        pipeline.deriveAll(buildInitialState(request), setOf(SutraStage.ANGAKARYA)).distinctBy { it.final.surface }

    /**
     * Every feminine the sūtras give of a stem of which the speaker states what is so and names no affix. The stem itself is among them where the feminine has
     * no affix (पटु beside पट्वी, सीमन् beside सीमा).
     */
    fun forms(request: StriPratyayaRequest): List<FeminineForm> =
        pipeline.deriveAll(buildInitialState(request.copy(samjna = Samjna.STRI_PRATYAYA)), setOf(SutraStage.PRATYAYA_SELECTION, SutraStage.ANGAKARYA)).flatMap { result ->
            val affix = result.applications.flatMap { it.delta.addedTerms }.firstOrNull { it.kind == TermKind.PRATYAYA }?.upadesha
            if (affix == "ष्फ" || affix == "ष्यङ्") forms(StriPratyayaRequest(result.final.surface, sourceAffixItMarkers = if (affix == "ष्फ") setOf(ItMarker.SH) else emptySet(),
                sourceSuffixUpadeshas = setOf(affix))).map { it.copy(steps = listOf(result) + it.steps) }
            else listOf(FeminineForm(result.final.surface, affix, listOf(result)))
        }.distinctBy { it.stem to it.affix }

    private fun buildInitialState(request: StriPratyayaRequest): DerivationState {
        val stemTerm = DerivationTerm(
            id = "pratipadika_1",
            surface = request.stem,
            kind = TermKind.PRATIPADIKA,
            upadesha = request.stem,
            itMarkers = request.sourceAffixItMarkers,
            sourceSuffixUpadeshas = request.sourceSuffixUpadeshas,
            sourceDhatuId = request.sourceDhatuId,
            purvapadaUpadesha = request.purvapada,
            compoundHeadUpadesha = request.uttarapada,
        )
        val samjnas = setOf(
            SamjnaAssignment(stemTerm.id, Samjna.PRATIPADIKA),
            SamjnaAssignment(stemTerm.id, request.samjna),
        )

        return DerivationState(
            terms = listOf(stemTerm),
            samjnas = samjnas,
            activeAdhikaras = setOf("4.1.1", "4.1.3", "6.4.1"),
            stage = DerivationStage.INITIAL,
            context = DerivationalContext(rupa = Rupa(linga = Linga.STRI), environments = request.environments),
        )
    }

}
