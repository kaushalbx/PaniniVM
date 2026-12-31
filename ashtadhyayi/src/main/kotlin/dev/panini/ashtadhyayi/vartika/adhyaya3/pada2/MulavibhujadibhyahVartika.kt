package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.5: मूलविभुज, नखमुच, काकगुह, कुमुद; the Siddhāntakaumudī adds महीध्र and कुध्र. */
object MulavibhujadibhyahVartika : KrtAffixSutra(
    "vartika:3.2.5:mulavibhujadi", "कप्रकरणे मूलविभुजादिभ्य उपसंख्यानम्",
    "मूलविभुज आदि शब्दों में क होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && !it.nic && (it.up("मूल") && it.pre == "वि" && it.root("भुज्") ||
        it.pres.isEmpty() && (it.up("नख") && it.root("मुच्") || it.up("काक") && it.root("गुह्") || it.up("कु") && it.root("मुद्") || it.up("मही", "कु") && it.root("धृ")))
}
