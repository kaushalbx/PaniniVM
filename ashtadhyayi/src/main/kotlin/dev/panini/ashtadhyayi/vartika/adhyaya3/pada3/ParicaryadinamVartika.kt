package dev.panini.ashtadhyayi.vartika.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.3.101: परिचर्या, परिसर्या, मृगया, अटाट्या, with श and what else each needs. */
object ParicaryadinamVartika : KrtAffixSutra(
    "vartika:3.3.101:paricaryadi", "परिचर्यापरिसर्यामृगयाटाट्यानामुपसंख्यानम्",
    "परिचर्या, परिसर्या, मृगया, अटाट्या शब्द श और यक् से निपातित हैं।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("श"),
) {
    override fun applies(it: KrtAsk) = form(it) != null || it.pres.isEmpty() && it.root("मृग")

    private fun form(ask: KrtAsk): String? = when {
        ask.pre == "परि" && ask.root("चर्") -> "चर्य्"
        ask.pre == "परि" && ask.root("सृ") -> "सर्य्"
        ask.pres.isEmpty() && ask.root("अट्") -> "अटाट्य्"
        else -> null
    }

    /** मृगया has lost the णि of its root as well. */
    override fun readyForm(ask: KrtAsk): String? = if (ask.pres.isEmpty() && ask.root("मृग")) "मृगया" else null

    override fun rootForm(ask: KrtAsk) = form(ask)
}
