package dev.panini.derivation

/** Typed entry point for a taddhita derivation. */
data class TaddhitaDerivationRequest(
    val pratipadika: String,
    val meaning: DerivationalMeaning,
    val environments: Set<DerivationalEnvironment> = emptySet(),
    /** The affix the stem itself ends in, when it is derived (गार्ग्य in यञ्); 6.4.151 reads it. */
    val sourceSuffixUpadeshas: Set<String> = emptySet(),
) {
    init { require(pratipadika.isNotBlank()) { "A prātipadika is required." } }

    fun initialState(): DerivationState = DerivationState(
        terms = listOf(DerivationTerm("pratipadika", pratipadika, TermKind.PRATIPADIKA, sourceSuffixUpadeshas = sourceSuffixUpadeshas)),
        context = DerivationalContext(requestedMeaning = meaning, environments = environments),
    )
}
