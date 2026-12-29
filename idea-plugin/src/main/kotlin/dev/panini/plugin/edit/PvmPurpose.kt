package dev.panini.plugin.edit

import dev.panini.core.Lakara
import dev.panini.vyakaranam.ast.AvyayaKridantaDerivation
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada

/** A purpose clause to put before a command: [before] and [after] stand around the word still to be written, which is [value] at first. */
internal data class Purpose(val meaning: String, val before: String, val value: String, val after: String) {
    val text: String get() = before + value + after
}

/** The purposes a command can state and have checked once it is done (§19.19). */
internal object PvmPurpose {
    private const val FOR = " डुकृञ् + तुमुँन् "

    /** The purposes for the command at [offset], and where they are put. None if it is no command, or states a purpose already. */
    fun of(document: ProgramDocument, offset: Int): Pair<Int, List<Purpose>>? {
        val words = document.wordsAround(offset)
        val verb = words.filterIsInstance<TingantaPada>().singleOrNull()?.takeIf { it.lakara == Lakara.LOT } ?: return null
        if (words.any { ((it as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation)?.krtAffix == dev.panini.core.KrtAffix.TUMUN }) return null
        val nouns = words.filterIsInstance<SubantaPada>().filter { (it.pratipadika as? MulaPratipadika)?.vikaras?.isEmpty() == true }
        val thing = nouns.firstOrNull { it.sup.text == "ङि" } ?: nouns.firstOrNull { it.sup.text == "अम्" } ?: return null
        val name = thing.pratipadika.sourceText
        return (words.first().range ?: return null).startOffset.takeIf { verb.range != null }?.let { it to listOf(
            Purpose("to make $name equal to …", "$name + अम् ", "दशन्", " + भिस् सम + अम्$FOR"),
            Purpose("to make $name more than …", "$name + अम् ", "दशन्", " + भ्यस् अधिक + अम्$FOR"),
            Purpose("to make $name less than …", "$name + अम् ", "दशन्", " + भ्यस् न्यून + अम्$FOR"),
            Purpose("to bring $name into the state …", "$name + अम् ", "पिहित", " + अम्$FOR"),
            Purpose("to give $name so many members", "$name + अम् ", "त्रि", " + तयप् + अम्$FOR"),
            Purpose("to have … in $name", "$name + ङि ", "त्रि", " + शस्$FOR"),
        ) }
    }
}
