package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** The अदादि root हन् in [lakara], if neither [sutra] nor 2.4.43–44 has acted yet. */
internal fun DerivationState.hanForVadha(lakara: Lakara, sutra: String): DerivationTerm? {
    if (effectiveContext.rupa.lakara != lakara) return null
    if (appliedSutras.any { it == "2.4.43" || it == "2.4.44" || it == sutra }) return null
    return terms.firstOrNull {
        it.kind == TermKind.DHATU && it.id != "abhyasa" && it.upadesha == "हनँ" && it.gana == DhatuGana.ADADI
    }
}

/** वध in place of हन्. It is अदन्त and anekāc, so 7.2.10 does not withhold इट्; 6.4.48 then drops its अ. */
internal fun DerivationState.replaceHanWithVadha(dhatu: DerivationTerm, sutra: String): DerivationChange {
    val vadha = listOf(Vyanjana.VA, Svara.A, Vyanjana.DHA, Svara.A)
    val replaced = replaceTermVarnaRange(dhatu.id, 0, dhatu.varnas.size, vadha, emptyMap(), sutra)
    val term = replaced.terms.single { it.id == dhatu.id }
    return DerivationChange(
        replaced.replaceTerm(dhatu.id, term.copy(upadesha = "वध", itStatus = ItStatus.SET)),
        "$sutra replaces हन् with वध.",
    )
}
