package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.3 न न्द्राः संयोगादयः: in the second syllable that 6.1.2 doubles, a न्, द् or र् that begins a conjunct is not
 * doubled: उन्दिदिषति, अर्चिचिषति; अड्डिडिषति; but ईचिक्षिषते (Kāśikā). 6.1.2 reads [doubled] when it makes the abhyāsa.
 *
 * Vārttikas: `IrshyatesTrtiyasyaVartika`, `YatheshtamNamadhatushuVartika`.
 */
object NaNdrahSamyogadayahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.3",
    text = "न न्द्राः संयोगादयः",
    hindiExplanation = "द्वितीय एकाच् में संयोग के आदि न्, द्, र् का द्वित्व नहीं होता, जैसे उन्दिदिषति, अर्चिचिषति।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610003,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val ndra: Set<Varna> = setOf(Vyanjana.NA, Vyanjana.DA, Vyanjana.RA,
        // The ञ् of अञ्ज् is a न् in the upadeśa (अन्जूँ); 8.4.58 made it ञ्: अञ्जिजिषति (Kāśikā on 7.2.74).
        Vyanjana.NYA, Vyanjana.NGA,
        // So is the ण् of अण्ट् (अटिँ) and the म् of अम्ब् (अबिँ), उम्भ् (उन्भँ): अण्टिटिषते, अम्बिबिषते.
        Vyanjana.NNA, Vyanjana.MA,
        // The न् of अंह् that 8.3.24 has changed: आञ्जिहत्.
        dev.panini.shiksha.Ayogavaha.ANUSVARA)

    /** The consonants of the second syllable that are doubled: those before a following consonant, if न्/द्/र्, are not. */
    fun doubled(consonants: List<Varna>, upadesha: String? = null): List<Varna> {
        dev.panini.ashtadhyayi.vartika.adhyaya6.pada1.IrshyatesTrtiyasyaVartika.doubled(consonants, upadesha)?.let { return it }
        var rest = consonants
        // अट्टँ is दोपध as well, by the Siddhāntakaumudī: आट्टिटत्.
        // अड्डँ is दोपध: its first ड् is a द् changed by ष्टुत्व (अड्डिडिषति). बकारस्याप्ययं प्रतिषेधः (vārttika): उब्जिजिषति.
        if (upadesha in setOf("अड्डँ", "उब्जँ", "अट्टँ") && rest.size > 1) return rest.drop(1)
        while (rest.size > 1 && rest.first() in ndra) rest = rest.drop(1)
        return rest
    }

    /** It acts only through 6.1.2, which records it when it leaves a sound out. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.3 acts within 6.1.2.")
}
