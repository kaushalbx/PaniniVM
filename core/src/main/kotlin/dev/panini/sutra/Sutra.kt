package dev.panini.sutra

/**
 * Shared sūtra base. All descriptive information belongs here directly;
 * executable subclasses contribute only their condition and operation.
 */
abstract class Sutra<C, R>(
    val number: String,
    val text: String,
    val hindiExplanation: String,
    val englishExplanation: String? = null,
    val type: SutraType,
    val chapter: Int, val pada: Int,
    val optional: Boolean,
    val kramaValue: Int,
    val role: SutraRole,
    val action: SutraAction,
    val scope: SutraScope,
    val nimittaScope: NimittaScope = NimittaScope.UNKNOWN,
    val inputs: Set<SutraInput> = emptySet(),
    override val dependencies: Set<String> = emptySet(),
    override val adhikara: Set<String> = emptySet(),
    override val anuvrtti: Set<String> = emptySet(),
    val stage: SutraStage = SutraStage.UNSPECIFIED,
    override val restrictions: Set<String> = emptySet(),
    override val exceptions: Set<String> = emptySet(),
    val priority: SutraPriority = SutraPriority.NORMAL,
    val visibility: SutraVisibility = when {
        kramaValue >= 820000 -> SutraVisibility.ASIDDHA
        kramaValue in 640022..640129 -> SutraVisibility.ASIDDHAVAT
        else -> SutraVisibility.NORMAL
    },
    val blocks: Set<String> = emptySet(),
    private val traceTemplateValue: String? = null,
    private val examplesValue: List<SutraExample> = emptyList(),
    /** Segmented Sanskrit source accepted by the PaniniVM parser, when available. */
    val segmentedSource: String? = null,
    val samasaType: dev.panini.core.SamasaType? = null,
    val isAluk: Boolean = samasaType == dev.panini.core.SamasaType.ALUK_TATPURUSA,
    val isNitya: Boolean = true,
    val isGeneralFallback: Boolean = false,
    val samasaPriority: Int = 0,
    val samasaPhase: SamasaRulePhase = samasaRulePhaseOf(chapter, pada, kramaValue),
) : ScopedSutra, GovernedSutra, TraceableSutra {

    /** Every loaded sūtra must state its own eligibility and grammatical change. */
    abstract fun matches(context: C): Boolean

    abstract fun apply(context: C): R

    val sutra: String get() = number
    val sutraText: String get() = text
    val krama: Int get() = kramaValue


    override val governance: SutraGovernance
        get() = SutraGovernance(optional, priority, blocks, visibility)

    override val traceTemplate: String?
        get() = traceTemplateValue

    override val examples: List<SutraExample>
        get() = examplesValue
}

/** The part of making a compound that a sūtra of these numbers belongs to. */
fun samasaRulePhaseOf(chapter: Int, pada: Int, krama: Int): SamasaRulePhase = when {
    chapter == 2 && pada == 1 -> SamasaRulePhase.CLASSIFICATION
    chapter == 2 && pada == 2 && krama <= 220029 -> SamasaRulePhase.CLASSIFICATION
    chapter == 2 && pada == 2 -> SamasaRulePhase.MEMBER_ORDERING
    chapter == 2 && pada == 4 -> SamasaRulePhase.NUMBER_GENDER
    chapter == 5 && pada == 4 -> SamasaRulePhase.SAMASANTA
    else -> SamasaRulePhase.STEM_TRANSFORMATION
}
