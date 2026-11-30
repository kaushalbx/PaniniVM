package dev.panini.derivation.lexicon

import dev.panini.core.LingaSemanticClass
import dev.panini.derivation.KrdantaEngine
import dev.panini.derivation.KrdantaSourceStem

/**
 * Action nouns (भावे) whose kṛt formation is stated and derived forward by the kṛdanta engine: the stem is
 * admitted only when the derivation of root, upasargas and affix yields it, and then the Liṅgānuśāsana assigns
 * the gender from the affix (36 घञबन्तः, 9 क्तिन्नन्तः). Nothing is read from the spelling.
 */
data class KrdantaFormation(
    val stem: String,
    val dhatu: String,
    val pratyaya: String,
    val upasargas: List<String> = emptyList(),
    /** The sūtra that introduces the affix in this sense. */
    val vidhi: String,
)

object KrdantaLingaAttestations {
    val formations: List<KrdantaFormation> = listOf(
        KrdantaFormation("योग", "युज्", "घञ्", vidhi = "3.3.18"),          // 7.3.52 चजोः कु
        KrdantaFormation("घात", "हन्", "घञ्", vidhi = "3.3.18"),           // 7.3.32, 7.3.54
        KrdantaFormation("वर्ग", "वृज्", "घञ्", vidhi = "3.3.18"),          // 7.3.86 guṇa, 7.3.52
        KrdantaFormation("विभाग", "भज्", "घञ्", listOf("वि"), "3.3.18"),
        KrdantaFormation("निवेश", "विश्", "घञ्", listOf("नि"), "3.3.18"),
        KrdantaFormation("सङ्ग्रह", "ग्रह्", "अप्", listOf("सम्"), "3.3.58"),
        KrdantaFormation("सम्भव", "भू", "अप्", listOf("सम्"), "3.3.57"),
        KrdantaFormation("आवृत्ति", "वृत्", "क्तिन्", listOf("आङ्"), "3.3.94"),
    )

    private val byStem: Map<String, KrdantaFormation> by lazy {
        val engine = KrdantaEngine()
        formations.associateBy { it.stem }.filter { (stem, formation) ->
            val derived = runCatching {
                engine.deriveSourceStem(formation.dhatu, formation.pratyaya, upasargas = formation.upasargas)
            }.getOrNull()
            derived is KrdantaSourceStem.Productive && derived.surface == stem
        }
    }

    /** The formation of [stem] when its stated derivation reproduces it; null otherwise. */
    fun find(stem: String): KrdantaFormation? = byStem[stem.trim()]

    val semanticClasses: Set<LingaSemanticClass> = setOf(LingaSemanticClass.BHAVA)
}
