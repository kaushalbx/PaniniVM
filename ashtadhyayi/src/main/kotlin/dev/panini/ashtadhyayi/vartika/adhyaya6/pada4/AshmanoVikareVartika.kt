package dev.panini.ashtadhyayi.vartika.adhyaya6.pada4

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 6.4.144: आश्म, made of stone; in other senses आश्मन. */
object AshmanoVikareVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.4.144:ashmano-vikare", text = "अश्मनो विकार उपसंख्यानम्",
    hindiExplanation = "विकार अर्थ में अश्मन् की टि का लोप होता है।",
    type = SutraType.PARIBHASHA, chapter = 6, pada = 4, optional = false, kramaValue = 640144,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("6.4.144", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.4.144.htm")

    /** 6.4.167 may not keep the stem, and its टि goes. */
    internal fun drops(stem: DerivationTerm, state: DerivationState) = VartikaSetting.on && ((stem.surface == "अश्मन्" || stem.surface == "आश्मन्") && state.context.requestedMeaning == DerivationalMeaning.VIKARA)

    /** 6.4.167 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 6.4.167.")
}
