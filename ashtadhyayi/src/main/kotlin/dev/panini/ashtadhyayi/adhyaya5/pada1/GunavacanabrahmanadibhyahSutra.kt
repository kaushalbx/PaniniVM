package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.124 गुणवचनब्राह्मणादिभ्यः कर्मणि च: जाड्य, ब्राह्मण्य, माणव्य.
 * Vārttikas: `CaturvedasyobhayapadavrddhishVartika`, `CaturvarnyadinamSvartheVartika`.
 */
object GunavacanabrahmanadibhyahSutra : TaddhitaAffixSutra(
    "5.1.124", "गुणवचनब्राह्मणादिभ्यः कर्मणि च",
    "गुणवाची और ब्राह्मणादि से भाव और कर्म अर्थ में ष्यञ् होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("ष्यञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.GUNA_VACANA) || stem.inGana(164)
}
