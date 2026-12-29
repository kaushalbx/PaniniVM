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
)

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

    private fun buildInitialState(request: StriPratyayaRequest): DerivationState {
        val stemTerm = DerivationTerm(
            id = "pratipadika_1",
            surface = request.stem,
            kind = TermKind.PRATIPADIKA,
            upadesha = request.stem,
            itMarkers = request.sourceAffixItMarkers,
            sourceSuffixUpadeshas = request.sourceSuffixUpadeshas,
            sourceDhatuId = request.sourceDhatuId,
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
