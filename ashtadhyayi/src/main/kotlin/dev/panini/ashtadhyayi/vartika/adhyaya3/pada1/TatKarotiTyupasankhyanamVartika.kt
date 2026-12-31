package dev.panini.ashtadhyayi.vartika.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya3.pada1.*
import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*

/** Vārttika on 3.1.26: सूत्रयति, he makes a sūtra; and of telling (6.4.155 with its vārttika): पटयति, he calls him clever. The nouns that 3.1.15–3.1.25 name keep their own affix. */
object TatKarotiTyupasankhyanamVartika : NamadhatuSutra(
    "vartika:3.1.26:tat-karoti", "तत्करोतीत्युपसंख्यानं सूत्रयतीत्याद्यर्थम्",
    "'वह करता है', 'वह कहता है' अर्थ में नाम से णिच् होता है: सूत्रयति, पटयति।",
    DerivationalMeaning.NAMA_KARANA, "णिच्",
) {
    override fun takes(stem: String, context: DerivationState) = VartikaSetting.on && own.none { it.matches(context) }

    private val own by lazy { listOf<dev.panini.sutra.Sutra<DerivationState, DerivationChange>>(NamovarivashcitrangahKyacSutra, ShabdavairakalahabhraSutra, PucchabhandacivarannNingSutra, MundamishraNicSutra, CuradibhyoNicSutra) }
}
