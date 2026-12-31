package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 6.1.3: ईर्ष्यियिषति. Some take the third syllable and say ईर्ष्यिषिषति. */
object IrshyatesTrtiyasyaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.1.3:irshyates-trtiyasya", text = "ईर्ष्यतेस्तृतीयस्य द्वे भवत इति वक्तव्यम्",
    hindiExplanation = "ईर्ष्य् के तीसरे व्यञ्जन का द्वित्व होता है।",
    type = SutraType.PARIBHASHA, chapter = 6, pada = 1, optional = false, kramaValue = 610003,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("6.1.3", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.1.3.htm")

    /** Of र्, ष् and य् the last alone is doubled. */
    internal fun doubled(consonants: List<Varna>, upadesha: String?) = if (!VartikaSetting.on) null else consonants.takeLast(1).takeIf { upadesha == "ईर्ष्यँ" }

    /** 6.1.3 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 6.1.3.")
}
