package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/**
 * The स् that begins a verbal form after an upasarga ending in इण् (8.3.57), when the form's root is
 * one of [roots] by Dhātupāṭha upadeśa. With [throughAt] the स् may also stand after the अट् augment (8.3.63
 * प्राक्सितादड्व्यवायेऽपि: अभ्यषुणोत्, न्यषिञ्चत्); the upasarga is then judged by its own final, which yaṇ
 * replaces (नि + अ → न्य). Returns the verb term and the index of the स्.
 */
private fun DerivationState.rootInitialSaIndex(roots: Set<String>, excluding: Set<String> = emptySet(),
    onlyAfter: Set<String>? = null, throughAt: Boolean = false): Pair<String, Int>? =
    (0 until terms.lastIndex).firstNotNullOfOrNull { i ->
        val prefix = terms[i]
        val verb = terms[i + 1]
        if (samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA }) return@firstNotNullOfOrNull null
        if (prefix.upadesha in excluding || (onlyAfter != null && prefix.upadesha !in onlyAfter)) return@firstNotNullOfOrNull null
        val root = verb.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: return@firstNotNullOfOrNull null
        if (root !in roots) return@firstNotNullOfOrNull null
        val last = prefix.varnas.lastOrNull() ?: return@firstNotNullOfOrNull null
        val ownLast = prefix.upadesha.toVarnas().lastOrNull()
        when {
            verb.varnas.firstOrNull() == Vyanjana.SA && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, last) ->
                verb.id to 0
            throughAt && verb.varnas.take(2) == listOf(Svara.A, Vyanjana.SA) && ownLast != null &&
                Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, ownLast) -> verb.id to 1
            else -> null
        }
    }

private fun DerivationState.rootInitialSa(roots: Set<String>, excluding: Set<String> = emptySet(),
    onlyAfter: Set<String>? = null): String? =
    rootInitialSaIndex(roots, excluding, onlyAfter)?.first

/**
 * 8.3.65 उपसर्गात्सुनोतिसुवतिस्यतिस्तौतिस्तोभतिस्थासेनयसेधसिचसञ्जस्वञ्जाम् — after an upasarga ending in इण्,
 * the स् of these roots becomes ष्: अभि + सुनोति → अभिषुणोति, नि + सिञ्चति → निषिञ्चति, अभि + स्तौति → अभिष्टौति
 * (8.4.41). स्था's present तिष्ठति does not begin with स्, so अधितिष्ठति is unchanged. सेनय (a nominal verb)
 * is not modelled.
 */
object UpasargatSunotiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.65", text = "उपसर्गात्सुनोतिसुवतिस्यतिस्तौतिस्तोभतिस्थासेनयसेधसिचसञ्जस्वञ्जाम्",
    hindiExplanation = "इण्-अन्त उपसर्ग से परे सु, सू, सो, स्तु, स्तुभ्, स्था, सेध्, सिच्, सञ्ज्, स्वञ्ज् के सकार को षकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 3, optional = false, kramaValue = 830065,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    internal val roots = setOf("षुञ्", "षूङ्", "षू", "षो", "ष्टुञ्", "ष्टुभुँ", "ष्ठा", "षिधुँ", "षिधँ", "षिचँ", "षन्जँ", "ष्वन्जँ")

    override fun matches(context: DerivationState) = context.rootInitialSaIndex(roots) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(context.rootInitialSaIndex(roots))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
            "8.3.65: the root's स् becomes ष् after an इण्-final upasarga.")
    }
}

/** 8.3.66 सदिरप्रतेः — likewise the स् of सद् (षदॢँ), except after प्रति: निषीदति, but प्रतिसीदति. */
object SadirAprateSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.66", text = "सदिरप्रतेः",
    hindiExplanation = "प्रति को छोड़कर इण्-अन्त उपसर्ग से परे सद् धातु के सकार को षकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 3, optional = false, kramaValue = 830066,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val roots = setOf("षदॢँ")
    override fun matches(context: DerivationState) = context.rootInitialSaIndex(roots, excluding = setOf("प्रति")) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(context.rootInitialSaIndex(roots, excluding = setOf("प्रति")))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
            "8.3.66: the स् of सद् becomes ष् after an upasarga other than प्रति.")
    }
}

/**
 * 8.3.70 परिनिविभ्यः सेवसितसयसिवुसहसुट्स्तुस्वञ्जाम् — after परि, नि, वि the स् of सेव्, सिव्, सह्, स्तु, स्वञ्ज्
 * becomes ष्: परिषेवते, निषेवते, विषहते; so does the सुट् of 6.1.137–6.1.139 after परि: परिष्करोति. सित/सय
 * (nominals) are not modelled. The अट्-intervened forms are 8.3.63 (सेव्) and 8.3.71 (the rest, optional).
 */
object PariniviSevaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.70", text = "परिनिविभ्यः सेवसितसयसिवुसहसुट्स्तुस्वञ्जाम्",
    hindiExplanation = "परि, नि, वि से परे सेव्, सिव्, सह्, स्तु, स्वञ्ज् आदि के सकार को षकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 3, optional = false, kramaValue = 830070,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val roots = setOf("षेवृँ", "षिवुँ", "षहँ", "ष्टुञ्", "ष्वन्जँ")
    private val after = setOf("परि", "नि", "वि")
    // सुट्: the augment स् that 6.1.137–6.1.139 put before कृ.
    private fun sut(state: DerivationState): String? =
        if (state.appliedSutras.none { it in dev.panini.ashtadhyayi.adhyaya6.pada1.sutAgamaSutras }) null
        else (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
            val verb = state.terms[i + 1]
            verb.id.takeIf { state.terms[i].upadesha == "परि" && verb.varnas.take(2) == listOf(Vyanjana.SA, Vyanjana.KA) }
        }
    override fun matches(context: DerivationState) = context.rootInitialSa(roots, onlyAfter = after) != null || sut(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val id = context.rootInitialSa(roots, onlyAfter = after) ?: requireNotNull(sut(context))
        return DerivationChange(context.replaceTermVarna(id, 0, listOf(Vyanjana.SSA), sutra),
            "8.3.70: the root's स् becomes ष् after परि/नि/वि.")
    }
}

private val sivadi = setOf("षिवुँ", "षहँ", "ष्टुञ्", "ष्वन्जँ")
private val pariNiVi = setOf("परि", "नि", "वि")

/**
 * 8.3.63 प्राक्सितादड्व्यवायेऽपि: the ṣatva of 8.3.65–8.3.70 up to सित reaches the स् across the अट् augment (Kāśikā:
 * अभ्यषुणोत्, पर्यषुणोत्, न्यषुणोत्). So 8.3.65 (न्यषिञ्चत्), 8.3.66 (न्यषीदत्, not after प्रति) and सेव् of 8.3.70
 * (पर्यषेवत). The roots 8.3.70 names after सित take 8.3.71 instead.
 */
object PrakSitadAdvyavayeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.63", text = "प्राक्सितादड्व्यवायेऽपि",
    hindiExplanation = "सित शब्द से पहले कहे गए षत्व अट् के व्यवधान में भी होते हैं।",
    type = SutraType.NITYA, chapter = 8, pada = 3, optional = false, kramaValue = 830063,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): Pair<String, Int>? = listOfNotNull(
        state.rootInitialSaIndex(UpasargatSunotiSutra.roots - sivadi, throughAt = true),
        state.rootInitialSaIndex(UpasargatSunotiSutra.roots intersect sivadi, excluding = pariNiVi, throughAt = true),
        state.rootInitialSaIndex(setOf("षदॢँ"), excluding = setOf("प्रति"), throughAt = true),
        state.rootInitialSaIndex(setOf("षेवृँ"), onlyAfter = pariNiVi, throughAt = true),
    ).firstOrNull { it.second == 1 }

    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
            "8.3.63: the root's स् becomes ष् across the अट् augment.")
    }
}

/**
 * 8.3.71 सिवादीनां वाड्व्यवायेऽपि: after परि, नि, वि the स् of सिव्, सह्, स्तु, स्वञ्ज् (named after सित in 8.3.70)
 * becomes ष् across अट् only optionally (पर्यषहत, पर्यसहत).
 */
object SivadinamVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.71", text = "सिवादीनां वाड्व्यवायेऽपि",
    hindiExplanation = "परि, नि, वि से परे सिव् आदि के सकार को अट् के व्यवधान में विकल्प से षकार होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 3, optional = false, kramaValue = 830071,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override val hasAlternatives = true

    private fun target(state: DerivationState): Pair<String, Int>? =
        state.rootInitialSaIndex(sivadi, onlyAfter = pariNiVi, throughAt = true)
            ?.takeIf { (id, index) -> index == 1 && "8.3.71" !in state.terms.single { it.id == id }.establishedBySutras }

    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (id, index) = requireNotNull(target(state))
        return listOf(
            DerivationChange(state.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
                "8.3.71: across अट् the स् becomes ष् (one option)."),
            DerivationChange(state.retainTermVarna(id, index, Vyanjana.SA, sutra),
                "8.3.71: across अट् the स् stays (the other option)."),
        )
    }
}

/** 8.3.77 वेः स्कभ्नातेर्नित्यम् — after वि, the स् of स्कभ् (स्कभिँ) always becomes ष्: विष्कभ्नाति. */
object VehSkabhnatehSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.77", text = "वेः स्कभ्नातेर्नित्यम्",
    hindiExplanation = "वि से परे स्कभ् धातु के सकार को नित्य षकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 3, optional = false, kramaValue = 830077,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val roots = setOf("स्कभिँ", "स्कन्भुँ")
    override fun matches(context: DerivationState) = context.rootInitialSa(roots, onlyAfter = setOf("वि")) != null
    override fun apply(context: DerivationState): DerivationChange {
        val id = requireNotNull(context.rootInitialSa(roots, onlyAfter = setOf("वि")))
        return DerivationChange(context.replaceTermVarna(id, 0, listOf(Vyanjana.SSA), sutra),
            "8.3.77: the स् of स्कभ् becomes ष् after वि.")
    }
}
