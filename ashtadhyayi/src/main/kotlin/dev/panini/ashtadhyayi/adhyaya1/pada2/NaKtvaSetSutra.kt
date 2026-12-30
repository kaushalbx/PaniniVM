package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.18 न क्त्वा सेट्: देवित्वा, वर्तित्वा; but कृत्वा, हृत्वा. */
object NaKtvaSetSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.18", text = "न क्त्वा सेट्",
    hindiExplanation = "इट् सहित क्त्वा कित् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 2, optional = false, kramaValue = 120018,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    // After samprasāraṇa the root is still the one that 1.2.7 and 1.2.8 name: उदित्वा, गृहीत्वा.
    fun forbids(context: DerivationState, root: DerivationTerm?, affix: DerivationTerm) = affix.matchesAffix(KrtAffix.KTVA) && context.isSet(affix) &&
        affix.establishedBySutras.none(vaKit::contains) && (root == null || !MrdamrdagudhaSutra.names(root) && !RudavidaSutra.namesForKtva(root))

    /** the rules that ask for a kit affix asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.18 acts through the rules that ask for a kit affix.")
}
