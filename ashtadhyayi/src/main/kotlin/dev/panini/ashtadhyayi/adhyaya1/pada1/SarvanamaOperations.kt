package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.*
import dev.panini.ganapatha.GanaPatha
import dev.panini.shiksha.Samjna

/** A compound that ends in a word of सर्वादि is a sarvanāma as that word is (परमसर्वस्मै), unless 1.1.29–1.1.31 refuse it. Its last member is what the request names. */
internal fun DerivationTerm.endsInSarvadi() = kind == TermKind.PRATIPADIKA && compoundHeadUpadesha?.let { GanaPatha.isEligibleMember(1, it, lexicalUses) } == true

/** The stem that is to have जस्, whose option 1.1.32–1.1.36 give; it is named before the affix comes. */
internal fun DerivationState.stemBeforeJas(): DerivationTerm? = terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA }?.takeIf {
    effectiveContext.rupa.let { rupa -> rupa.vibhakti == Vibhakti.PRATHAMA && rupa.vacana == Vacana.BAHUVACANA } }

/** One of these has left the word a plain noun before जस्, so 7.1.17 does not act. */
internal val sarvanamaBarredBeforeJas = setOf("1.1.34", "1.1.35", "1.1.36")
