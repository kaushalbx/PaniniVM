package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.107 सुञः: in the Veda the स् of the particle सु (सुञ्) becomes ष् after इण् or कु: अभी षु णः.
 */
internal object SunahSutra : ShatvaSutra("8.3.107", "सुञः",
    "वेद में इण् या कवर्ग के बाद निपात सु (सुञ्) के सकार को षकार होता है, जैसे अभी षु णः।", 830107) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.CHANDAS !in state.context.environments) null else (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
            val left = state.terms[i].takeIf { it.varnas.isNotEmpty() } ?: return@firstNotNullOfOrNull null
            val right = state.nextSoundedTerm(i) ?: return@firstNotNullOfOrNull null
            SaSite(right.id, 0).takeIf { inKuNimitta(left) && right.upadesha == "सुञ्" }
        }
}
