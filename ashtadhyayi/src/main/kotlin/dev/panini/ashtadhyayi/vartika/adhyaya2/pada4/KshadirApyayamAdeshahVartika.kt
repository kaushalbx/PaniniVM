package dev.panini.ashtadhyayi.vartika.adhyaya2.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.replaceRootWithForm
import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 2.4.54: the substitute of चक्षिङ् before an ārdhadhātuka may also begin with क्श: आक्शाता, आक्शातुम्, beside आख्याता, आख्यातुम्. 2.4.54 asks it. */
object KshadirApyayamAdeshahVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:2.4.54:kshadih", text = "क्शादिरप्ययमादेश इष्यते",
    hindiExplanation = "आर्धधातुक में चक्षिङ् के स्थान पर क्शा आदेश भी इष्ट है।",
    type = SutraType.VIBHASHA, chapter = 2, pada = 4, optional = true, kramaValue = 240054,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override val source = SutraSource.Vartika("2.4.54", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/2/2.4.54.htm")

    internal fun instead(state: DerivationState, root: DerivationTerm): DerivationChange =
        DerivationChange(state.replaceRootWithForm(root, "क्शा", requireNotNull(DhatuPatha.find("02.0055")?.itStatus), "2.4.54"), "$text: क्शा stands for ${root.surface}.")

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$sutra is asked by 2.4.54.")
}
