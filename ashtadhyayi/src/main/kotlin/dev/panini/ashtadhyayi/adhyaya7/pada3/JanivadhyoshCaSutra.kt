package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.35 जनिवध्योश्च: जन् and वध् take no vṛddhi before चिण् or a ñit or ṇit kṛt affix: अजनि, जनकः, अवधि, वधकः, वधः.
 */
object JanivadhyoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.35",
    text = "जनिवध्योश्च",
    hindiExplanation = "जन् और वध् को चिण् तथा ञित्-णित् कृत् परे वृद्धि नहीं होती: अजनि, जनकः, वधकः।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730035,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    fun forbids(root: DerivationTerm, affix: DerivationTerm) = root.surface in setOf("जन्", "वध्") && beforeCinOrKrt(affix)

    /** It acts through 7.2.116, which asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.35 forbids the vṛddhi.")
}
