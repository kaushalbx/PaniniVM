package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.8 श्वादेरिञि: श्वाभस्त्रिः, श्वादंष्ट्रिः; by the vārttika श्वागणिकः, श्वायूथिकः. */
object ShvaderInyiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.8", text = "श्वादेरिञि",
    hindiExplanation = "श्वन् से आरम्भ होने वाले अङ्ग को इकारादि तद्धित में औ आगम नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730008,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The compounds of श्वन्, which the द्वारादि list takes in as beginnings; श्वशुर is none. */
    private val words = setOf("श्वभस्त्र", "श्वदंष्ट्र", "श्वदंष्ट्रा", "श्वादंष्ट्र", "श्वादंष्ट्रा", "श्वगण", "श्वयूथ", "श्वहान", "श्वापद")

    fun names(stem: DerivationTerm) = stem.surface in words

    fun forbids(stem: DerivationTerm, affix: DerivationTerm) = names(stem) && affix.varnas.firstOrNull() == Svara.I ||
        dev.panini.ashtadhyayi.vartika.adhyaya7.pada3.TadantasyaCanyatrapiVartika.names(stem)

    /** 7.3.4 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.8 acts through 7.3.4.")
}
