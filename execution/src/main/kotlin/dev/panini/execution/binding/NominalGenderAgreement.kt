package dev.panini.execution.binding

import dev.panini.core.Linga
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.vyakaranam.ast.*

/** Partial lexical agreement: unknown gender is not evidence of a mismatch. */
internal object NominalGenderAgreement {
    fun genders(pada: Pada?): Set<Linga> {
        if (pada is SankhyaPuranaPada) {
            if (pada.striAffix != null) {
                dev.panini.execution.OrdinalFeminineDerivation.derive(pada)
                return setOf(Linga.STRI)
            }
            return setOf(Linga.PUMS, Linga.NAPUMSAKA)
        }
        return (pada as? SubantaPada)?.let(dev.panini.analysis.NominalAgreementRule::writtenLinga).orEmpty()
    }

    /** Authoritative gender evidence; unlike [genders], this is not used to narrow legacy attachment candidates. */
    fun knownGenders(pada: Pada?): Set<Linga> {
        val standard = genders(pada)
        if (standard.isNotEmpty()) return standard
        val stem = (pada as? SubantaPada)?.pratipadika as? MulaPratipadika ?: return emptySet()
        if (stem.vikaras.isNotEmpty()) return emptySet()
        return PaninianPratipadikaLexicon.findPratipadika(stem.text)?.linga.orEmpty()
    }

    fun compatible(modifier: Pada?, head: Pada): Boolean {
        return dev.panini.analysis.NominalAgreementRule.lingaCompatible(genders(modifier), genders(head))
    }
}
