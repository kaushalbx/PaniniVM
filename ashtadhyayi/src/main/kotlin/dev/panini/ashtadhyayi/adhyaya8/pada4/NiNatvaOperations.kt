package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** The upasarga नि at the start of a verbal form whose root is known by its Dhātupāṭha upadeśa. */
internal fun DerivationTerm.niBeforeRoot(): Dhatu? {
    if (varnas.getOrNull(0) != Vyanjana.NA || varnas.getOrNull(1) != Svara.I) return null
    return sourceDhatuId?.let { DhatuPatha.find(it) }
}

internal fun DerivationState.niTarget(accepts: (Dhatu) -> Boolean): String? =
    (0 until terms.lastIndex).firstNotNullOfOrNull { i ->
        val verb = terms[i + 1]
        val root = verb.niBeforeRoot() ?: return@firstNotNullOfOrNull null
        if (!accepts(root)) return@firstNotNullOfOrNull null
        UpasargadAsamasePiSutra.nasalAfterUpasarga(this, terms[i], verb, 0)?.let { verb.id }
    }

/** 8.4.17: roots by upadeśa — गद्, नद्, पत्, पद्, घु (1.1.20), मा, सो, हन्, या, वा, द्रा, प्सा, वप्, वह्, शम्, चि, दिह्. */
internal val NER_GADA_ROOTS = setOf(
    "गदँ", "णदँ", "पतॢँ", "पदँ", "डुदाञ्", "दाण्", "दो", "देङ्", "डुधाञ्", "धेट्",
    "माङ्", "मा", "मेङ्", "षो", "हनँ", "या", "वा", "द्रा", "प्सा", "डुवपँ", "वहँ", "शमुँ", "चिञ्", "दिहँ",
)
