package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Varna

/** The left word is a non-final member of a compound, not itself an uttarapada (अनुत्तरपदस्थ). */
internal fun DerivationState.isPurvapadaBoundary() =
    DerivationalEnvironment.SAMASA_PURVAPADA in context.environments

internal fun DerivationState.replaceVisarga(left: DerivationTerm, by: Varna, sutra: String) =
    replaceTermVarna(left.id, left.varnas.lastIndex, listOf(by), sutra)

internal fun DerivationState.followingTerm(left: DerivationTerm): DerivationTerm? =
    terms.dropWhile { it.id != left.id }.drop(1).firstOrNull { it.varnas.isNotEmpty() }

/**
 * 8.3.38 सोऽपदादौ and 8.3.39 इणः षः — before a ku/pu that does not begin a pada, the visarga becomes
 * स्, and ष् after इण्. By the vārttika (पाशकल्पककाम्येष्विति वक्तव्यम्) only before the affixes
 * पाशप्, कल्पप्, क (कप्/कन्) and काम्यच्: पयस्पाशम्, पयस्काम्यति, सर्पिष्काम्यति.
 */
internal val apadadiAffixes = setOf("पाशप्", "कल्पप्", "कप्", "कन्", "काम्यच्")

internal fun DerivationState.visargaBeforeApadadiKupu(): DerivationTerm? = (0 until terms.lastIndex).firstNotNullOfOrNull { index ->
    val left = terms[index]
    val right = terms[index + 1]
    left.takeIf {
        right.kind == TermKind.PRATYAYA && (right.upadesha in apadadiAffixes || "7.3.51" in appliedSutras) && // धानुष्क: the क of 7.3.51

            left.varnas.lastOrNull() == Ayogavaha.VISARGA && right.varnas.firstOrNull() in kupuStops
    }
}

internal fun DerivationState.afterIn(left: DerivationTerm) =
    left.varnas.getOrNull(left.varnas.lastIndex - 1)?.let { Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, it) } == true
