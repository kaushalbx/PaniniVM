package dev.panini.sutra

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType

enum class SamasaRulePhase {
    CLASSIFICATION,
    MEMBER_ORDERING,
    NUMBER_GENDER,
    STEM_TRANSFORMATION,
    SAMASANTA,
}

/**
 * Interface implemented by all nominal compound (Samāsa) Sūtras in the Aṣṭādhyāyī.
 *
 * Exposes compound-specific metadata such as [samasaType], whether the rule creates
 * an Aluk compound, and its matching/application methods.
 */
interface SamasaSutra {
    /** The stage at which this rule participates in compound derivation. */
    val samasaPhase: SamasaRulePhase
    /** The primary compound classification prescribed or governed by this Sūtra. */
    val samasaType: SamasaType?

    /** Whether this Sūtra preserves case endings (Aluk Samāsa). */
    val isAluk: Boolean

    /** Whether this compound is mandatory (Nitya Samāsa). */
    val isNitya: Boolean

    /** Whether this Sūtra acts as a general Utsarga fallback rule for its compound type. */
    val isGeneralFallback: Boolean

    /** Priority rank among Sūtras for the same compound type (higher priority evaluated first). Default: 0. */
    val samasaPriority: Int

    /** Whether an optional sūtra is taken when the speaker asks for one form only. */
    val takenByDefault: Boolean get() = true

    /** Evaluates rule applicability for the given compound context. */
    fun matches(context: SamasaRuleContext): Boolean

    /** Applies the compound transformation rule. */
    fun apply(context: SamasaRuleContext): SamasaRuleResult
}

/** A stem operation whose canonical domain is compounds generally, not one samāsa class. */
interface UniversalSamasaTransformation
