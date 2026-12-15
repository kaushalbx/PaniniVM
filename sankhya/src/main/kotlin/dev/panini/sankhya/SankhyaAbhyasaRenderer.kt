package dev.panini.sankhya

object SankhyaAbhyasaMarkers {
    fun isMarker(surface: String): Boolean = markerFor(surface) != null

    fun isFrequency(surface: String): Boolean =
        markerFor(surface) == Marker.KRTVASUC || markerFor(surface) == Marker.SUC

    /** धा (5.3.42) and शस् (5.4.43): how a whole is divided, not how often an action runs. */
    fun isPortion(surface: String): Boolean = markerFor(surface) == Marker.DHA || markerFor(surface) == Marker.SHAS

    fun numericStems(stems: List<String>): List<String> = stems.filterNot(::isMarker)

    fun numericFrequencyStems(stems: List<String>): List<String> = stems.filterNot(::isFrequency)

    internal fun markerFor(surface: String): Marker? = when (surface) {
        "कृत्वः", "कृत्वस", "कृत्वा", "कृत्वसुच्" -> Marker.KRTVASUC
        "सुच्" -> Marker.SUC
        "धा" -> Marker.DHA
        "शस्" -> Marker.SHAS
        else -> null
    }

    internal enum class Marker { KRTVASUC, SUC, DHA, SHAS }
}

/** Renders frequency and distribution numerals from their grammatical source marker. */
class SankhyaAbhyasaRenderer(
    private val generator: SankhyaGenerator = SankhyaGenerator(),
) {
    fun numericStems(stems: List<String>): List<String> =
        SankhyaAbhyasaMarkers.numericStems(stems)

    fun render(marker: String, count: Long): String = when (SankhyaAbhyasaMarkers.markerFor(marker)) {
        SankhyaAbhyasaMarkers.Marker.KRTVASUC -> generator.frequency(count).final.surface
        SankhyaAbhyasaMarkers.Marker.SUC -> generator.frequency(count, useSuc = true).final.surface
        SankhyaAbhyasaMarkers.Marker.DHA -> generator.distribution(count).final.surface
        SankhyaAbhyasaMarkers.Marker.SHAS -> generator.groups(count).final.surface
        null -> generator.frequency(count).final.surface
    }
}
