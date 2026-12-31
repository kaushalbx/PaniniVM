package dev.panini.ashtadhyayi.vartika.adhyaya8.pada2

import dev.panini.dhatupatha.DhatuPatha
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 8.2.35: in the Veda the ह् of हृ and ग्रह् is भ्: ग्रभीता, जभ्रिरे, उद्ग्राभ, निग्राभ, beside the forms with ह्. */
object HrgrahorBhashChandasiVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.2.35:hrgrahoh", text = "हृग्रहोर्भश्छन्दसि हस्येति वक्तव्यम्",
    hindiExplanation = "वेद में हृ और ग्रह् के हकार को भकार होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = true, kramaValue = 820035,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, stage = SutraStage.POST_RUTVA,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.2.35", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.2.35.htm")
    private val roots = DhatuPatha.all.filter { it.upadesha == "हृञ्" || it.upadesha == "ग्रहँ" }.map { it.id }.toSet()
    private fun site(state: DerivationState) = state.takeIf { it.says(DerivationalEnvironment.CHANDAS) }?.terms?.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId in roots && Vyanjana.HA in it.varnas }
    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null
    override fun apply(context: DerivationState) = requireNotNull(site(context)).let { DerivationChange(context.replaceTermVarna(it.id, it.varnas.indexOf(Vyanjana.HA), listOf(Vyanjana.BHA), sutra), "$text: भ् for the ह् of ${it.surface}.") }
    override val appliesByDefault = false
    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
