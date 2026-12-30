package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.87 उपोऽधिके च: उप of what is more, with the seventh case (2.3.9), and of the lesser: उप खार्यां द्रोणः, उप शाकटायनं वैयाकरणाः. */
object UpoAdhikeCaSutra : KarmapravacaniyaSutra("1.4.87", "उपोऽधिके च",
    "अधिक और हीन अर्थ में उप कर्मप्रवचनीय होता है।", holds = { it.word == "उप" && it.means(NipataSense.ADHIKA, NipataSense.HINA) }) {
    override fun relations(use: NipataUse) = if (use.means(NipataSense.ADHIKA)) setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, SemanticRelation.SUPERIORITY_REFERENCE, SemanticRelation.UPA_SUPERIORITY_KARMAPRAVACANIYA_LINK) else setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE)
}
