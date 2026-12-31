package dev.panini.unadipatha

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationalContext
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.dhatupatha.Dhatu
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.Vyanjana

/**
 * Bridges Uṇādi suffix assignment matches to the Aṣṭādhyāyī DerivationEngine.
 */
object UnadiDerivationBridge {

    /**
     * Constructs an initial DerivationState for a Dhātu and an Uṇādi match.
     */
    fun createInitialState(dhatu: Dhatu, match: UnadiMatch, rootVarnas: List<Varna> = dhatu.sourceVarnas, barred: Set<String> = emptySet()): DerivationState {
        val rootTerm = DerivationTerm(
            id = "dhatu_1",
            surface = rootVarnas.toDevanagari(),
            kind = TermKind.DHATU,
            // What the sūtra puts in the place of the root is no longer the root of the Dhātupāṭha for the rules that name one.
            upadesha = if (rootVarnas == dhatu.sourceVarnas) dhatu.sourceSurface else rootVarnas.toDevanagari(),
            itStatus = dhatu.itStatus,
            gana = dhatu.gana,
            sourceDhatuId = dhatu.id.takeIf { it.first().isDigit() && rootVarnas == dhatu.sourceVarnas },
        )

        val pratyayaTerm = DerivationTerm(
            id = "krt",
            surface = match.pratyayaSurfaceVarnas.toDevanagari(),
            kind = TermKind.PRATYAYA,
            itMarkers = match.itMarkers,
            upadesha = match.pratyaya,
            createdBySutra = "3.3.1",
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
            activeAdhikaras = setOf("6.4.1"),
            stage = DerivationStage.ANGAKARYA,
            blockedSutras = (waiting(match) + (if (rootVarnas == dhatu.sourceVarnas) emptySet() else REPLACED_ROOT) + barred).associateWith { "3.3.1" },
            // 3.4.114: a kṛt affix is ārdhadhātuka, unless it has श् for its it (3.4.113).
            context = DerivationalContext(environments = if (ItMarker.SH in match.itMarkers && match.pratyaya.startsWith("श")) emptySet() else setOf(DerivationalEnvironment.ARDHADHATUKA)),
        )
    }
}

/** 3.3.1 बहुलम्: an uṇādi affix takes the इ of 7.2.35 only where it is taught with it. No vikaraṇa (3.1.68, 3.1.69) stands before a kṛt affix either. */
private val IT_RULES = setOf("3.1.68", "3.1.69", "7.2.35", "7.2.38", "7.2.44")

/**
 * The final sound that the sūtra or 6.4.37 took from the root still counts for 6.4.48 (6.4.22): रथ, गथ. A diphthong or a nasal that the sūtra
 * leaves stays: वेतस (6.1.45), तन्द्रि (6.4.24).
 */
private val REPLACED_ROOT = setOf("6.4.48", "6.1.45", "6.4.24")

/** The stem is not yet a pada, so the rules for the end of one wait: सरस्, वणिज्, not सरः, वणिक्. */
private fun waiting(match: UnadiMatch): Set<String> = IT_RULES + when (match.pratyayaSurfaceVarnas.lastOrNull()) {
    null -> setOf("8.2.30", "8.2.36", "8.2.39", "8.2.66", "8.3.15", "8.4.56")
    in setOf(Vyanjana.CA, Vyanjana.JA) -> setOf("8.2.30", "8.2.39", "8.4.56")
    is Vyanjana -> setOf("8.2.23", "8.2.39", "8.2.66", "8.3.15", "8.4.56")
    else -> emptySet()
}
