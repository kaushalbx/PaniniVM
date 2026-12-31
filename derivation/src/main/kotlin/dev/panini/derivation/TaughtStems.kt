package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.Linga
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

/**
 * Stems that need the root or the affix they were made with in order to decline, and whose making the tradition teaches: सुधी from ध्यै, गोपा from पा,
 * दिश् with क्विन् (3.2.59). Each is named here with its making; a stem that is not named, and could be made in more than one way (धीमत्, धावत्),
 * waits for the caller to say.
 */
internal object TaughtStems {
    private class Making(val dhatuId: String, val affix: String, val lingas: Set<Linga> = Linga.entries.toSet())

    private val named: Map<String, Making> = buildMap {
        fun put(dhatuId: String, affix: String, vararg stems: String, lingas: Set<Linga> = Linga.entries.toSet()) =
            stems.forEach { put(it, Making(dhatuId, affix, lingas)) }
        put("01.1056", "क्विप्", "सुधी", "प्रधी") // 6.4.85, and the Kāśikā on 6.4.82
        put("01.0001", "क्विप्", "स्वभू", "स्वयम्भू", "प्रतिभू", "आत्मभू", "मनोभू") // 6.4.85
        // 3.2.178 with its vārttikas; the vowel of श्रि is long there. Before a vowel they take इयङ् or उवङ् (6.4.77).
        put("01.1044", "क्विप्", "श्री")
        put("01.1056", "क्विप्", "धी")
        put("03.0003", "क्विप्", "ह्री")
        put("03.0002", "क्विप्", "भी")
        put("01.0001", "क्विप्", "भू")
        put("02.0002", "क्विप्", "वृत्रहन्", "ब्रह्महन्", "भ्रूणहन्") // 3.2.87
        put("01.1049", "क्विप्", "ग्रामणी", "सेनानी", "अग्रणी") // 6.4.82
        put("04.0001", "कनिन्", "प्रतिदिवन्") // Uṇādi 1.154; 8.2.77
        put("09.0014", "क्विप्", "खलपू") // 6.4.83
        put("09.0016", "क्विप्", "यवलू")
        // In the feminine गोपा may be made with टाप्.
        put("01.1074", "विच्", "गोपा", "सोमपा", "क्षीरपा", "विश्वपा", lingas = setOf(Linga.PUMS)) // 6.4.140
        put("06.0003", "क्विन्", "दिश्") // 3.2.59
        put("01.1143", "क्विन्", "दृश्", "तादृश्", "यादृश्", "एतादृश्", "ईदृश्", "कीदृश्", "सदृश्") // 3.2.60
        put("01.0956", "क्विप्", "राज्", "सम्राज्", "विराज्", "स्वराज्") // 8.2.36, 8.3.25
        put("09.0033", "क्विप्", "गिर्") // 8.2.76
        put("09.0022", "क्विप्", "पुर्")
        put("01.0654", "क्विप्", "धुर्") // धुर्व् without its व् (6.4.21), 8.2.76
        put("04.0062", "क्विप्", "उपानह्") // 6.3.116, 8.2.34
        put("02.0012", "क्विप्", "आशिस्") // the vārttika आशासः क्वौ on 6.4.34, 8.2.76
        put("02.0070", "क्विप्", "मित्रशिस्", "आर्यशिस्") // the vārttika क्वौ च शास इत्त्वम् on 6.4.34, 8.2.76
        put("01.0286", "क्विप्", "परिव्राज्") // Uṇādi परौ व्रजेः षः पदान्ते
    }

    /**
     * 6.4.11 names नप्तृ and the rest so that no other Uṇādi word in तृ is lengthened. These are those others, and यातृ, which may also be made with तृच्;
     * any other stem in तृ has तृन् or तृच्.
     */
    private val unadi = listOf("पितृ", "मातृ", "भ्रातृ", "दुहितृ", "यातृ", "शंस्तृ", "स्वसृ", "नप्तृ", "नेष्टृ", "त्वष्टृ", "क्षत्तृ", "होतृ", "पोतृ", "प्रशास्तृ")

    private val lengthened = mapOf<Varna, Varna>(Svara.AA to Svara.A, Svara.E to Svara.I, Svara.O to Svara.U)

    /** [stem] in अत् can be the participle in शतृ of a root, alone or with upasargas: धावत्, क्रामत्, विधावत्. */
    private fun participle(stem: String): Boolean {
        val sounds = stem.toVarnas()
        if (sounds.takeLast(2) != listOf(Svara.A, Vyanjana.TA)) return false
        val bodies = generateSequence(listOf(sounds.dropLast(2))) { given -> given.flatMap { body -> upasargas.filter { body.size > it.size && body.take(it.size) == it }.map { body.drop(it.size) } }
            .ifEmpty { null } }.flatten().toSet()
        return bodies.any { body ->
            // The root's vowel may have had guṇa or been lengthened: बोधत्, क्रामत्.
            val at = body.indexOfLast { it is Svara }
            val plain = lengthened[body.getOrNull(at)]?.let { body.take(at) + it + body.drop(at + 1) }
            body in roots || plain != null && plain in roots
        }
    }

    private val upasargas by lazy { dev.panini.core.Upasarga.entries.map { (if (it == dev.panini.core.Upasarga.ANG) "आ" else it.upadesha).toVarnas() } }

    /** The roots that take शतृ straight after them, or after शप् or श. */
    private val roots: Set<List<Varna>> by lazy { dev.panini.dhatupatha.DhatuPatha.all.filter { it.gana in setOf(DhatuGana.BHVADI, DhatuGana.TUDADI, DhatuGana.ADADI) && " " !in it.derivationalSurface &&
        // ददत् and जक्षत् are of doubled roots (7.1.78), and दद् itself is ātmanepada.
        it.pada != dev.panini.core.PadaType.ATMANEPADA && !dev.panini.ashtadhyayi.adhyaya7.pada1.NabhyastacChatuhSutra.isAbhyasta(it.id) }
        .map { it.derivationalSurface.toVarnas().let { root -> if (root.last() == Svara.A) root.dropLast(1) else root } }.filter { it.last() is Vyanjana }.toSet() }

    private fun endsInMat(stem: String) = stem.length > 3 && (stem.endsWith("मत्") || stem.endsWith("वत्"))

    /**
     * The ways a stem that could be made in more than one way may be made: धावत् with शतृ (running) or, as धा + वत्, with मतुप्; भूयस् with ईयसुन् (more), or as
     * it stands, the indeclinable (again). Null is the stem as it stands. A request that says how the stem is made has that one.
     */
    fun makings(request: SubantaDerivationRequest): List<String?> {
        if (request.sourceSuffixUpadeshas.isNotEmpty()) return listOf(request.sourceSuffixUpadeshas.first())
        val stem = request.pratipadika
        return buildList {
            if (participle(stem)) add("शतृँ")
            if (endsInMat(stem)) add("मतुँप्")
            if (stem == "भूयस्") add("ईयसुँन्")
            if (isEmpty() || stem == "भूयस्") add(null)
        }
    }

    /** The request with its making filled in, unless the caller already said how the stem was made. */
    fun identify(request: SubantaDerivationRequest): SubantaDerivationRequest {
        // आशिष् is आशिस् with the ष् it has before a vowel (8.3.60).
        if (request.pratipadika == "आशिष्") return identify(request.copy(pratipadika = "आशिस्", pratipadikaUpadesha = "आशिस्"))
        // पुंस् is taught with म् (Uṇādi पातेर्डुमसुन्), which 7.1.89 needs: पुमान्, स्त्रीपुमान्.
        if (request.pratipadika.endsWith("पुंस्")) return identify(request.copy(pratipadika = request.pratipadika.removeSuffix("ंस्") + "म्स्",
            pratipadikaUpadesha = if (request.pratipadikaUpadesha == "पुंस्") "पुम्स्" else request.pratipadikaUpadesha))
        // वृकभी, the fear of a wolf, is made of the root भी as भी is, and keeps its सु: वृकभीः.
        if (request.compoundHeadUpadesha == "भी" && request.sourceDhatuId == null) return named.getValue("भी").let { request.copy(sourceDhatuId = it.dhatuId, sourceSuffixUpadeshas = setOf(it.affix)) }
        if (request.sourceDhatuId != null || request.sourceSuffixUpadeshas.isNotEmpty() || request.compoundHeadUpadesha != null) return request
        val stem = request.pratipadika
        val making = named[stem]?.takeIf { request.linga in it.lingas }
        return when {
            making != null -> request.copy(sourceDhatuId = making.dhatuId, sourceSuffixUpadeshas = setOf(making.affix))
            stem.length > 2 && stem.endsWith("तृ") && unadi.none { stem.endsWith(it) } -> request.copy(sourceSuffixUpadeshas = setOf("तृच्"))
            // Only ईयसुन् gives stems in ईयस् (5.3.57), and श्रेयस्, ज्यायस् and प्रेयस् are its too (5.3.60, 5.3.61, 6.4.157). भूयस् is also an indeclinable (1.1.37).
            stem.endsWith("ीयस्") || stem in setOf("श्रेयस्", "ज्यायस्", "प्रेयस्") -> request.copy(sourceSuffixUpadeshas = setOf("ईयसुँन्"))
            // A masculine in मत् or वत् that no root gives in शतृ has मतुप्; one in अत् that a root does give has शतृ: धीमान्, पठन्. धावत् could have either and
            // waits for the caller. महत् is a word of its own (Uṇādi).
            request.linga == Linga.PUMS && stem != "महत्" && (participle(stem) != endsInMat(stem)) ->
                request.copy(sourceSuffixUpadeshas = setOf(if (endsInMat(stem)) "मतुँप्" else "शतृँ"))
            else -> request
        }
    }
}
