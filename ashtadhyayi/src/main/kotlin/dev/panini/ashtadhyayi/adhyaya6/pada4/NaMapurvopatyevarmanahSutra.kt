package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.170 न मपूर्वोऽपत्येऽवर्मणः: सौषामः, चान्द्रसामः; but सौत्वनः, चाक्रवर्मणः.
 *
 * Vārttika: `HitanamnoVaVartika`.
 */
object NaMapurvopatyevarmanahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.170", text = "न मपूर्वोऽपत्येऽवर्मणः",
    hindiExplanation = "अपत्य अर्थ में मपूर्व अन्, वर्मन् को छोड़, प्रकृति से नहीं रहता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640170,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val apatya = setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA)

    /** 6.4.167 may not keep the stem, and its टि goes by 6.4.144. */
    internal fun forbids(at: TaddhitaJunction, state: DerivationState) = state.context.requestedMeaning in apatya && at.stem.varnas.takeLast(3) == listOf(Vyanjana.MA) + an && at.stem.varnas.takeLast(5) != "वर्मन्".toVarnas().takeLast(5) && at.stem.upadesha != "ब्रह्मन्"

    /** 6.4.167 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.170 acts through 6.4.167.")
}
