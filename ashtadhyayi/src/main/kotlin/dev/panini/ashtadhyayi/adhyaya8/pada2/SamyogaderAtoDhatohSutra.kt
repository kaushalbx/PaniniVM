package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.43 संयोगादेरातो धातोर्यण्वतः: after an आ-final, cluster-initial root containing a यण्: ग्लान, म्लान, द्राण. */
object SamyogaderAtoDhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.43", text = "संयोगादेरातो धातोर्यण्वतः",
    hindiExplanation = "संयोगादि, यण्-युक्त आकारान्त धातु से परे निष्ठा के त को न होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820043,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val yan = setOf<Varna>(Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA)
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf {
        val v = it.root.varnas
        !it.isNudadi() && v.size >= 3 && v.last() == Svara.AA && v[0] is Vyanjana && v[1] is Vyanjana && v.any { s -> s in yan } }
    override fun matches(context: DerivationState) = "6.1.36" !in context.appliedSutras && (site(context) != null)
    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra), "8.2.43 replaces the niṣṭhā त with न after a cluster-initial आ-final root.")
}
