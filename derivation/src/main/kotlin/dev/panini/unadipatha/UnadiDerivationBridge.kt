package dev.panini.unadipatha

import dev.panini.dhatupatha.Dhatu
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDevanagari

/**
 * Bridges Uṇādi suffix assignment matches to the Aṣṭādhyāyī DerivationEngine.
 */
object UnadiDerivationBridge {

    /**
     * Constructs an initial DerivationState for a Dhātu and an Uṇādi match.
     */
    fun createInitialState(dhatu: Dhatu, match: UnadiMatch, rootVarnas: List<Varna> = dhatu.sourceVarnas): DerivationState {
        val rootTerm = DerivationTerm(
            id = "root",
            surface = rootVarnas.toDevanagari(),
            kind = TermKind.DHATU,
            upadesha = dhatu.upadesha
        )

        val pratyayaTerm = DerivationTerm(
            id = "unadi_${match.sutraNumber}",
            surface = match.pratyayaSurfaceVarnas.toDevanagari(),
            kind = TermKind.PRATYAYA,
            itMarkers = match.itMarkers,
            upadesha = match.pratyaya,
            // The surface is the audible affix the Uṇādi sūtra states after its own it-analysis (गन् → ग, it न्);
            // its varṇas are not raw upadeśa, so 1.3.2–1.3.8 must not designate them again.
            itUpadeshaVarnaIndices = emptySet(),
        )

        val samjnas = setOf(
            SamjnaAssignment(rootTerm.id, Samjna.DHATU),
            SamjnaAssignment(pratyayaTerm.id, Samjna.PRATYAYA),
            SamjnaAssignment(pratyayaTerm.id, Samjna.KRT)
        )

        return DerivationState(
            terms = listOf(rootTerm, pratyayaTerm),
            samjnas = samjnas,
            stage = DerivationStage.PRATYAYA_SELECTED
        )
    }
}

/**
 * The root as the Uṇādi sūtra conditions it before the affix: its stated conditioned stem or ādeśa, then its
 * stated varṇa substitutions (1.120 गम् → गङ्, म् → ङ्). Null when the sūtra prescribes any other operation
 * (āgama, lopa, reduplication, upapada, nipātana, …), which this bridge does not apply; a derivation that
 * silently skipped it would be wrong.
 */
fun UnadiSutra.conditionedRootVarnas(dhatu: Dhatu): List<Varna>? {
    if (isNipatita || isAkritiGana || upapadas.isNotEmpty() || upasargas.isNotEmpty() || sanvatTreatment != null ||
        varnaSubstitutions.isNotEmpty() || varnaExpansions.isNotEmpty() || varnaLopas.isNotEmpty() ||
        varnaSequenceLopas.isNotEmpty() || varnaAgamas.isNotEmpty() || varnaViparyayas.isNotEmpty() ||
        upapadaFormations.isNotEmpty()) return null
    val morphology = rootMorphology[dhatu.upadesha] ?: rootMorphology[dhatu.sourceSurface]
        ?: return dhatu.sourceVarnas
    with(morphology) {
        if (requiredSanadiAffixes.isNotEmpty() || lopaSanadiAffixes.isNotEmpty() || requiredUpasargas.isNotEmpty() ||
            requiredUpapadas.isNotEmpty() || varnaAgamas.isNotEmpty() || optionalVarnaAgamas.isNotEmpty() ||
            varnaExpansions.isNotEmpty() || varnaLopas.isNotEmpty() || varnaSequenceLopas.isNotEmpty() ||
            optionalVarnaSubstitutions.isNotEmpty() || pratyayaVarnaSubstitutions.isNotEmpty() || reduplication != null) return null
        val stem = stemAdesha ?: conditionedStem ?: dhatu.sourceVarnas
        return stem.map { varna -> varnaSubstitutions.firstOrNull { it.source == varna }?.replacement ?: varna }
    }
}
