package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.ashtadhyayi.adhyaya8.pada4.memberNatva
import dev.panini.ashtadhyayi.adhyaya8.pada4.memberNatvaSite


/** Vārttika on 8.4.10: ण् optionally in गिरिणदी, चक्रणदी, चक्रणितम्बा too, beside गिरिनदी, चक्रनदी, चक्रनितम्बा. */
object GirinadyadinamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.4.10:girinadyadinam", text = "वाप्रकरणे गिरिनद्यादीनामुपसंख्यानम्",
    hindiExplanation = "गिरिनदी आदि में भी न् को विकल्प से ण् होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 4, optional = true, kramaValue = 840010, role = SutraRole.Vidhi, action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY, stage = SutraStage.SANDHI,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.4.10", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.4.10.htm")

    private val words = listOf("गिरि" to "नद्", "चक्र" to "नद्", "चक्र" to "नितम्ब्").map { (left, right) -> left.toVarnas() to right.toVarnas() }

    private fun site(state: DerivationState) = memberNatvaSite(state, null) { left, right -> words.any { (first, second) -> left.varnas == first && right.varnas.take(second.size) == second } }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(site(context)), sutra, "in गिरिणदी and the like")
}
