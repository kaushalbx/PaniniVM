package dev.panini.analysis

import dev.panini.core.SamasantaAffix

/**
 * The result returned by every Samāsa Sūtra after application.
 *
 * A sealed interface mirrors the KarakaRuleResult pattern: a Sūtra either
 * forms a compound (Formed) or does not apply (NotApplicable).
 */
sealed interface SamasaRuleResult {
    /**
     * The Sūtra successfully formed a compound stem.
     *
     * @param compoundStem  The joined stem without case ending (e.g. "राजपुरुष").
     * @param explanation   Human-readable Pāṇinian trace of what happened.
     * @param memberEdits   Indexed replacements of compound members.  The
     *                      derivation engine composes these structurally and
     *                      joins the members only when sandhi is performed.
     * @param samasantaSuffix suffix appended after the transformed members.
     * @param wholeStemOverride true only for an indivisible irregular form.
     */
    data class Formed(
        val compoundStem: String,
        val explanation: String,
        val memberEdits: Map<Int, String> = emptyMap(),
        val samasantaSuffix: String? = null,
        val wholeStemOverride: Boolean = false,
        val samasantaAffix: SamasantaAffix? = null,
        /** The ending the first member keeps (6.3.1 अलुगुत्तरपदे). */
        val keptCase: dev.panini.core.Vibhakti? = null,
        /** The gender and number a sūtra of 2.4 gives the whole. */
        val linga: dev.panini.core.Linga? = null,
        val vacana: dev.panini.core.Vacana? = null,
        /** The other gender, where a sūtra allows two (2.4.31). */
        val orLinga: dev.panini.core.Linga? = null,
    ) : SamasaRuleResult

    /**
     * The Sūtra's conditions were not met — no compound was formed.
     */
    data object NotApplicable : SamasaRuleResult
}
