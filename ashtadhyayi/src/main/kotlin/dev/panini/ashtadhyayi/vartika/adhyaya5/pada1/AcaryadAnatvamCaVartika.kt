package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 5.1.9: आचार्यभोगीन, without the ण of मातृभोगीण. */
object AcaryadAnatvamCaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.1.9:acaryad-anatvam-ca", text = "आचार्यादणत्वं च",
    hindiExplanation = "आचार्यभोग से ख होने पर न् को ण् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 5, pada = 1, optional = false, kramaValue = 510009,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("5.1.9", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/5/5.1.9.htm")

    internal fun names(state: DerivationState) = VartikaSetting.on && (state.terms.any { it.upadesha == "आचार्यभोग" })

    /** 8.4.39 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 8.4.39.")
}
