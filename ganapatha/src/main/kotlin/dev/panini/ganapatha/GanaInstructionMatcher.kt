package dev.panini.ganapatha

/** Interprets the compact pattern-instructions embedded in some Gaṇapāṭha lists. */
object GanaInstructionMatcher {
    /** The kṛt affixes that make a word in म् or an एच् (3.4.9 ff., 3.4.12, 3.4.22). */
    private val krnmejanta = setOf("तुमुँन्", "तुमुन्", "णमुँल्", "णमुल्", "कमुँल्", "कमुल्", "खमुँञ्", "खमुञ्", "से", "सेन्", "असे", "असेन्", "क्से", "कसेन्",
        "अध्यै", "अध्यैन्", "कध्यै", "कध्यैन्", "शध्यै", "शध्यैन्", "तवै", "तवेङ्", "तवेन्", "केन्", "ए").map(GanaNormalizer::normalize).toSet()

    fun matches(instruction: String, text: String): Boolean =
        matches(instruction, GanaInstructionContext(text))

    /**
     * Some instruction entries constrain the pratyaya rather than the visible word.
     * Callers that have a derivation term should supply its upadeśa in [suffixUpadeshas].
     */
    fun matches(instruction: String, context: GanaInstructionContext): Boolean {
        val value = GanaNormalizer.normalize(context.text)
        val suffixes = context.suffixUpadeshas.map { GanaNormalizer.normalize(it) }.toSet()
        return when (GanaNormalizer.normalize(instruction)) {
            "वत्" -> value.endsWith("वत्") && "वति" in suffixes
            "क्तवातोसुन्कसुनः" -> value.matches(Regex(".*(त्वा|तोसुन्|कसुन्)$"))
            "तसिलादयस्तद्धित एधाच्चपर्यन्ताः" -> "तसिल्" in suffixes
            "कृन्मकारसन्ध्यक्षरान्तोऽव्ययीभावश्च" ->
                // कृन्मेजन्तः (1.1.39): a kṛt word that ends in म् or in a sandhyakṣara (ए, ऐ, ओ, औ). The word's own spelling does not show that it is a
                // kṛdanta, so the affix must be stated: कारम्, कर्तुम्, वक्षे; not प्रशाम्, सन्धि or अक्षर.
                suffixes.any { it in krnmejanta }
            "शस्तसी" -> suffixes.any { it == "शस्" || it == "तस्" }
            "कृत्वसुच्" -> value.endsWith("कृत्वस्") || "कृत्वसुच्" in suffixes
            "सुच्" -> value.endsWith("सुच्") || "सुच्" in suffixes
            else -> false
        }
    }
}

data class GanaInstructionContext(
    val text: String,
    val suffixUpadeshas: Set<String> = emptySet(),
)
