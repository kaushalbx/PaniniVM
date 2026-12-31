package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.40 गमः क्वौ: before क्वि, गम् loses its nasal: अङ्गगत्, कलिङ्गगत्. The vārttika गमादीनाम् adds संयत् and परीतत् (Kāśikā), so यम् and तन्.
 * The त् is then 6.1.71's.
 *
 * Vārttika: `UCaGamadinamVartika`.
 */
object GamahKvauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.40",
    text = "गमः क्वौ",
    hindiExplanation = "क्वि परे गम् के अनुनासिक का लोप होता है: अङ्गगत्; वार्त्तिक से यम्, तन् का भी: संयत्, परीतत्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640040,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val gamadi = setOf("गमॢँ", "यमँ", "तनुँ")

    private fun root(context: DerivationState): DerivationTerm? = context.rootBeforeKvi()?.takeIf {
        // अग्रेगू, by the vārttika ऊ च गमादीनाम्.
        !(dev.panini.ashtadhyayi.vartika.VartikaSetting.on && context.context.has(dev.panini.derivation.DerivationalEnvironment.KVIP_AGRE_UPAPADA)) &&
        it.varnas.lastOrNull() in setOf(Vyanjana.MA, Vyanjana.NA) &&
            it.sourceDhatuId?.let { id -> dev.panini.dhatupatha.DhatuPatha.find(id)?.upadesha } in gamadi
    }

    override fun matches(context: DerivationState): Boolean = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, sutra),
            "6.4.40 drops the nasal of ${root.surface} before क्वि.")
    }
}
