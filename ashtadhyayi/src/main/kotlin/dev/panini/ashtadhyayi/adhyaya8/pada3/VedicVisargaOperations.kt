package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.Vibhakti
import dev.panini.derivation.*
import dev.panini.shiksha.Vyanjana

/*
 * 8.3.49–8.3.54: in the Veda a visarga before ku/pu becomes स्, or ष् after इण् (Kāśikā on 8.3.39: इत उत्तरं स इति, इणः ष इति च वर्तते).
 */

/** What 8.3.49–8.3.54 replace: the plain visarga, its ku/pu forms and the compound rule 8.3.46. */
internal val kupuVisargaRules = setOf("8.3.34", "8.3.37", "8.3.46")

/** The first visarga before ku/pu in a Vedic text that [allowed] accepts and no option has settled. */
internal fun DerivationState.vedicVisarga(allowed: (VisargaBoundary) -> Boolean): VisargaBoundary? =
    if (!context.has(DerivationalEnvironment.CHANDAS)) null else visargaBoundaries(this).firstOrNull {
        it.following.first() in kupuStops && !isBlockedAtBoundary("8.3.49", it.left.id, it.right.id) && allowed(it) }

internal fun DerivationState.vedicSatva(at: VisargaBoundary, sutra: String) = DerivationChange(
    replaceVisarga(at.left, if (afterIn(at.left)) Vyanjana.SSA else Vyanjana.SA, sutra),
    "$sutra replaces the visarga of ${at.left.surface} before ku/pu in the Veda.")

/** The option in which the visarga stays; 8.3.37 then goes on as in speech. */
internal fun DerivationState.vedicVisargaKept(at: VisargaBoundary, sutra: String) = DerivationChange(
    listOf("8.3.46", "8.3.49", "8.3.52", "8.3.53", "8.3.54").fold(this) { state, rule -> state.blockAtBoundary(rule, at.left.id, at.right.id, sutra) },
    "$sutra leaves the visarga of ${at.left.surface} (the other option).", advancesTripadiFrontier = false)

internal fun DerivationTerm.standsIn(vibhakti: Vibhakti) = formedPadaRupa?.vibhakti == vibhakti

internal val idayah = "इडायाः".let(::wordForms)

internal val patyadi: List<Pair<String, Set<List<dev.panini.shiksha.Varna>>>> = listOf(
    "पति" to wordForms("पतिः", "पती", "पतयः", "पतिम्", "पतीन्", "पत्या", "पतिना", "पतिभ्याम्", "पतिभिः", "पत्ये", "पतये", "पतिभ्यः", "पत्युः",
        "पतेः", "पत्योः", "पतीनाम्", "पत्यौ", "पतौ", "पतिषु", "पते"),
    "पयस्" to wordForms("पयः", "पयसी", "पयांसि", "पयसा", "पयोभ्याम्", "पयोभिः", "पयसे", "पयोभ्यः", "पयसः", "पयसोः", "पयसाम्", "पयसि", "पयःसु"),
) + listOf("पुत्र", "पृष्ठ", "पार", "पद", "पोष").map { it to aStemForms(it) }

internal fun DerivationTerm.isPatyadi() = patyadi.any { (stem, forms) -> isFormOf(stem, forms) }
