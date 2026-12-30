package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.175 ऋत्व्यवास्त्व्यवास्त्वमाध्वीहिरण्ययानि च्छन्दसि: ऋत्व्यम्, वास्त्व्यम्, वास्त्वम्, माध्वीर्नः सन्त्वोषधीः, हिरण्ययम्. */
object RtvyavastvyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.175", text = "ऋत्व्यवास्त्व्यवास्त्वमाध्वीहिरण्ययानि च्छन्दसि",
    hindiExplanation = "वेद में ऋत्व्य, वास्त्व्य, वास्त्व, माध्वी, हिरण्यय निपातन हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640175,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.146", "6.4.174", "6.1.78", "6.1.79", "6.4.148"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { (stem, affix) -> when (affix.upadesha) {
        "यत्" -> stem.surface in setOf("ऋतु", "वास्तु")
        "अण्" -> stem.varnas.last() == Svara.U && stem.upadesha in setOf("वस्तु", "मधु")
        "मयट्" -> stem.upadesha == "हिरण्य" && affix.varnas.firstOrNull() == Vyanjana.MA
        else -> false } }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(target(context)).let { if (it.affix.upadesha == "मयट्") context.deleteTermVarnas(it.affix.id, 0, 2, sutra).forbid(it, "6.4.148", sutra) else context.replaceTermVarna(it.stem.id, it.stem.varnas.lastIndex, listOf(Vyanjana.VA), sutra) }, "6.4.175 gives the Vedic word ready-made.")
}
