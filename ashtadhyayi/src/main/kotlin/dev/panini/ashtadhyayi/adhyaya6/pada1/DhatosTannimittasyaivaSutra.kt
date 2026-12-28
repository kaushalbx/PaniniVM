package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.80 धातोस्तन्निमित्तस्यैव: a limit on 6.1.79. The ओ or औ of a root becomes अव् or आव् before a य-initial affix only when that very affix has made it: लव्यम्,
 * अवश्यलाव्यम्; not उपोयते, औयत, whose vowel comes from elsewhere. 6.1.79 asks [allows].
 */
object DhatosTannimittasyaivaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.80",
    text = "धातोस्तन्निमित्तस्यैव",
    hindiExplanation = "धातु के ओ, औ को अव्, आव् तभी होता है जब वह ओ या औ उसी यकारादि प्रत्यय के कारण बना हो।",
    type = SutraType.PARIBHASHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610080,
    role = SutraRole.Niyama,
    action = SutraAction.NIYAMA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    internal fun allows(context: DerivationState, stem: DerivationTerm): Boolean = stem.kind != TermKind.DHATU || context.substitutions.any {
        it.targetId == stem.id && it.sourceVarnaIndex == stem.varnas.lastIndex && it.sutra in setOf("7.3.84", "7.2.115") }

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.80 limits 6.1.79.")
}
