package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.67 पूजनात् पूजितमनुदात्तं काष्ठादिभ्यः: in a compound a member praised by one of काष्ठादि is anudātta, so the first keeps its accent: काष्ठाध्यापकः, परमाध्यापकः (Kāśikā). */
object PujanatPujitamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.67",
    text = "पूजनात् पूजितमनुदात्तं काष्ठादिभ्यः",
    hindiExplanation = "पूजनवाची काष्ठादि से परे पूजित उत्तरपद अनुदात्त होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810067,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.context.svaraStep?.samasa?.let { SamasaSense.PUJANA in it.senses && dev.panini.ganapatha.GanaPatha.contains(251, it.first) && it.firstAccents.isNotEmpty() } == true

    override fun apply(context: DerivationState) = DerivationChange(context.placeSvara(requireNotNull(context.context.svaraStep?.samasa).firstAccents.first(), sutra), "8.1.67: the second member is anudātta, and the first keeps its accent.")
}
