package dev.panini.derivation

import dev.panini.core.Kala
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import dev.panini.core.SanadiAffix
import dev.panini.dhatupatha.Dhatu

data class TingantaDerivationRequest(
    val dhatu: String,
    val vacana: Vacana = Vacana.EKAVACANA,
    val purusha: Purusha = Purusha.PRATHAMA,
    val lakara: Lakara = Lakara.LAT,
    val letAugment: LetAugment = LetAugment.AAT,
    val letFormation: LetFormation = LetFormation.PRESENT_STEM,
    val letEOption: LetEOption = LetEOption.E,
    val pada: PadaType? = null,
    val sanadiPratyayas: List<String> = emptyList(),
    val gana: dev.panini.core.DhatuGana? = null,
    /** For लिङ्: the benedictive āśīrliṅ (3.3.173) instead of vidhiliṅ (3.3.161). */
    val ashis: Boolean = false,
    /** कर्मणि or भावे: यक् (3.1.67) and ātmanepada (1.3.13) in the sārvadhātuka lakāras. */
    val prayoga: Prayoga = Prayoga.KARTARI,
    /** The form is Vedic (छन्दस्), as the speaker states: 7.4.64 करीकृष्यते. Never read from the form. */
    val chandas: Boolean = false,
    /** यङ्लुक् (2.4.74): the यङ् asked for in [sanadiPratyayas] goes by luk: लालपीति, चर्कर्ति. */
    val yangLuk: Boolean = false,
    /** Senses the speaker states (6.4.123 हिंसा, 2.4.46 बोधन); never inferred. */
    val environments: Set<DerivationalEnvironment> = emptySet(),
    /**
     * A चुरादि root that the Dhātupāṭha's gaṇasūtras आस्वदः सकर्मकात् and आधृषाद्वा let go without its svārthika णिच्
     * is conjugated with शप् like a भ्वादि root: बर्हति beside बर्हयति. Chosen by the caller, never read from the form.
     */
    val withoutSvarthaNic: Boolean = false,
) {
    /** Typed input order, retaining unknown entries until validation diagnoses them. */
    val sanadiAffixes: List<SanadiAffix?> get() = sanadiPratyayas.map(SanadiAffix::fromUpadesha)

    fun initialState(): DerivationState = initialState(
        DerivationTerm("dhatu", dhatu, TermKind.DHATU),
    )

    /** Builds a state from the authoritative Dhātupāṭha entry, including iṭ-status. */
    fun initialState(dhatu: Dhatu): DerivationState = initialState(
        DerivationTerm.fromDhatu(dhatu),
    )

    private fun initialState(dhatuTerm: DerivationTerm): DerivationState {
        val affixes = sanadiAffixes
        require(affixes.all { it in setOf(SanadiAffix.NIC, SanadiAffix.SAN, SanadiAffix.YANG) }) {
            "Unsupported sanādi pratyaya: ${sanadiPratyayas.joinToString()}"
        }
        require(affixes.distinct().size == affixes.size) {
            "A sanādi affix may be introduced only once in one tiṅanta request."
        }
        // A ṇic stem conjugates with śap whatever the root's own gaṇa. Curādi keeps its gaṇa because its ṇic is svārthika.
        val stemTerm = if (withoutSvarthaNic) dhatuTerm.copy(gana = dev.panini.core.DhatuGana.BHVADI)
            else if (dev.panini.core.SanadiAffix.NIC in affixes && dhatuTerm.gana != null &&
            dhatuTerm.gana != dev.panini.core.DhatuGana.CURADI) dhatuTerm.copy(gana = dev.panini.core.DhatuGana.BHVADI)
            // यक् makes an अ-final stem whatever the gaṇa, so the endings are those after शप्: क्रीयन्ते, अद्यन्ते.
            else if (prayoga in setOf(Prayoga.KARMANI, Prayoga.BHAVE) && dhatuTerm.gana != null && dhatuTerm.gana != dev.panini.core.DhatuGana.CURADI)
                dhatuTerm.copy(gana = dev.panini.core.DhatuGana.BHVADI)
            else dhatuTerm
        return DerivationState(
        listOf(stemTerm),
        context = DerivationalContext(
            requestedMeaning = if (ashis) { require(lakara == Lakara.LING) { "Āśīḥ is a sense of लिङ् only." }; DerivationalMeaning.ASHIS } else null,
            requestedSanadi = affixes.map { requireNotNull(it).upadesha }.toSet(),
            kala = when (lakara) {
                Lakara.LRT, Lakara.LRNG, Lakara.LUT -> Kala.BHAVISYAT
                Lakara.LANG, Lakara.LIT, Lakara.LUNG -> Kala.BHUTA
                else -> Kala.VARTAMANA
            },
            rupa = Rupa(purusha = purusha, prayoga = prayoga, vacana = vacana, lakara = lakara, pada = pada),
            letAugment = letAugment,
            letFormation = letFormation,
            letEOption = letEOption,
            environments = when (lakara) {
                Lakara.LRT, Lakara.LIT, Lakara.LRNG, Lakara.LUT -> setOf(DerivationalEnvironment.ARDHADHATUKA)
                else -> emptySet()
            } + (if (chandas) setOf(DerivationalEnvironment.CHANDAS) else emptySet()) + environments,
        ),
        )
    }
}
