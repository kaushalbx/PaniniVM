package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.74 अनुकाभिकाभीकः कमिता: अनुक, अभिक, अभीक. */
object AnukabhikabhikahSutra : TaddhitaAffixSutra(
    "5.2.74", "अनुकाभिकाभीकः कमिता",
    "अनु और अभि से चाहने वाले के अर्थ में अनुक, अभिक और अभीक निपातित हैं।",
    setOf(DerivationalMeaning.KAMITR), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अनु", "अभि")
    /** अभेः पक्षे दीर्घत्वं च निपात्यते. */
    override val hasAlternatives: Boolean get() = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = super.applyAll(state).flatMap { change ->
        val abhi = change.state.terms.firstOrNull { it.surface == "अभि" }
        if (abhi == null) listOf(change) else listOf(change, change.copy(state = change.state.stemBecomes(abhi, "अभी")))
    }
}
