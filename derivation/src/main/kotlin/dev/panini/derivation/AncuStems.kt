package dev.panini.derivation

/**
 * The क्विन् stems of अञ्चु (3.2.59), built from their first members rather than recognised by their endings, so that
 * प्राच् and प्रत्यच् are known while त्वच् is not. 6.4.24 has dropped the root's nasal: first member + अच्.
 */
internal object AncuStems {
    const val ANCU_ID = "01.0215"

    /** First members: the upasargas, the nouns the Kāśikā joins with अञ्चु, and the substitutes of 6.3.93 (समि) and 6.3.95 (सध्रि). */
    private val purvapadas = listOf("प्र", "परा", "अप", "अव", "नि", "प्रति", "परि", "अधि", "अभि", "अनु", "उद्", "दधि", "मधु", "समि", "सध्रि") +
        // 6.3.92: विष्वद्रि, देवद्रि, तद्रि.
        with(dev.panini.ashtadhyayi.adhyaya6.pada3.VishvagdevayoshCaSutra) { (purvapadas - "अदस्").map(::adri) } +
        // After अदस् the teachers differ on 8.2.80: अमुमुयङ्, अदमुयङ् or अदद्र्यङ्.
        dev.panini.ashtadhyayi.adhyaya8.pada2.AdoAserAsiDoMahSutra.beforeAncu(dev.panini.ashtadhyayi.adhyaya6.pada3.VishvagdevayoshCaSutra.adri("अदस्"))

    private val stems: Map<String, String> =
        purvapadas.associateBy(::join) + ("तिर्यच्" to "तिरस्") // 6.3.94 तिरसस्तिर्यलोपे

    /** 6.1.101 after अ/आ, 6.1.77 after इ/उ; a consonant-final member simply adds अच्. */
    private fun join(purva: String): String = when (purva.last()) {
        'ि' -> purva.dropLast(1) + "्यच्"
        'इ' -> purva.dropLast(1) + "यच्"
        'ु' -> purva.dropLast(1) + "्वच्"
        '्' -> purva.dropLast(1) + "च्"
        'ा' -> purva + "च्"
        else -> purva + "ाच्"
    }

    fun names(stem: String): Boolean = stem in stems

    /** The request with the root and first member of a known अञ्चु stem filled in, unless the caller already said. */
    fun identify(request: SubantaDerivationRequest): SubantaDerivationRequest {
        if (request.sourceDhatuId != null || request.compoundHeadUpadesha != null) return request
        val purvapada = stems[request.pratipadika] ?: return request
        return request.copy(sourceDhatuId = ANCU_ID, purvapadaUpadesha = purvapada)
    }
}
