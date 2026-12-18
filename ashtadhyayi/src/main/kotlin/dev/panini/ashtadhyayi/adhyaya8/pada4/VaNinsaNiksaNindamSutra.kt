package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** The roots of 8.4.33 by upadeśa: णिसिँ (निंस्), णिक्षँ (निक्ष्), णिदिँ (निन्द्). */
internal fun isNinsaNiksaNinda(term: DerivationTerm): Boolean {
    val upadesha = term.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: term.upadesha
    return upadesha in setOf("णिसिँ", "णिक्षँ", "णिदिँ")
}

/** 8.4.33 वा निंसनिक्षनिन्दाम् — for these roots the 8.4.14 ṇatva is optional: प्रणिन्दनम्/प्रनिन्दनम्. */
object VaNinsaNiksaNindamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.33",
    text = "वा निंसनिक्षनिन्दाम्",
    hindiExplanation = "निंस्, निक्ष् और निन्द् धातुओं के न् को उपसर्गस्थ निमित्त से विकल्प से ण् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840033,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): Pair<String, Int>? = (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val verb = state.terms[i + 1]
        if (!isNinsaNiksaNinda(verb)) return@firstNotNullOfOrNull null
        UpasargadAsamasePiSutra.nasalAfterUpasarga(state, state.terms[i], verb, UpasargadAsamasePiSutra.rootNasal(verb))
            ?.let { verb.id to it }
    }
    override val appliesByDefault = false
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (id, index) = requireNotNull(target(state))
        return listOf(
            DerivationChange(state.replaceTermVarna(id, index, listOf(Vyanjana.NNA), sutra),
                "8.4.33: optional ṇatva of the root's न after an upasarga."),
            DerivationChange(state, "8.4.33 declined.", applied = false))
    }
}
