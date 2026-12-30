package dev.panini.derivation

import dev.panini.shiksha.toVarnas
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
    /** The upasargas the caller joins to the form; before some roots they fix its pada (1.3.17–1.3.85): पराजयते. */
    val upasargas: List<String> = emptyList(),
    /** [dhatu] is a noun, and a verb is made of it in this sense (3.1.8–3.1.21): नमस्यति, शब्दायते, मुण्डयति. */
    val nama: DerivationalMeaning? = null,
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
        // So does a सन् or यङ् stem (3.1.68): दित्सति, not like ददाति; शाशय्यते, not like शेते.
        val stemTerm = if (withoutSvarthaNic || !yangLuk && dhatuTerm.gana != null && affixes.any { it == SanadiAffix.SAN || it == SanadiAffix.YANG })
            dhatuTerm.copy(gana = dev.panini.core.DhatuGana.BHVADI,
                itStatus = if (withoutSvarthaNic && dhatuTerm.upadesha?.endsWith("िँ") != true && AnitKarika.names(dhatuTerm.varnas)) dev.panini.shiksha.ItStatus.ANIT else dhatuTerm.itStatus)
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
            upasargas = upasargas,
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

/**
 * The अनिट्कारिकाः that the Kāśikā gives on 7.2.10, by the form of the root. A चुरादि root is seṭ with its णिच्, being of more than
 * one vowel then; without it (आधृषाद्वा) the kārikās decide: योक्ता, रेक्ता, शेष्टा, ज्रेता. Only the roots they name without
 * restriction to a gaṇa are here (not तृप्यति, बुध्यति), and an इदित् root like भजिँ is not the भञ्ज् they name.
 */
private object AnitKarika {
    private val consonantal = ("शक् घस् रभ् यभ् लभ् यम् रम् नम् गम् दिह् दुह् मिह् रुह् वह् नह् दह् लिह् दिश् दृश् दंश् मृश् स्पृश् रिश् रुश् क्रुश् विश् लिश् " +
        "रुध् राध् युध् बन्ध् साध् क्रुध् क्षुध् व्यध् शिष् पिष् त्विष् विष् श्लिष् द्विष् कृष् तप् तिप् आप् वप् स्वप् लिप् लुप् सृप् शप् छुप् क्षिप् " +
        "अद् हद् स्कन्द् भिद् छिद् क्षुद् शद् सद् खिद् तुद् नुद् पच् वच् विच् रिच् रञ्ज् प्रच्छ् निज् सिच् मुच् भज् भञ्ज् भ्रस्ज् त्यज् यज् युज् रुज् सञ्ज् मस्ज् भुज् स्वञ्ज् सृज्")
        .split(" ").map { it.toVarnas() }.toSet()
    private val setVowelFinal = "वृ श्वि डी शी श्रि रु स्नु क्षु यु नु क्ष्णु".split(" ").map { it.toVarnas() }.toSet()

    fun names(root: List<dev.panini.shiksha.Varna>): Boolean = when (val last = root.lastOrNull()) {
        is dev.panini.shiksha.Svara -> root.count { it is dev.panini.shiksha.Svara } == 1 && root !in setVowelFinal &&
            last !in setOf(dev.panini.shiksha.Svara.A, dev.panini.shiksha.Svara.UU, dev.panini.shiksha.Svara.RR)
        else -> root in consonantal
    }
}
