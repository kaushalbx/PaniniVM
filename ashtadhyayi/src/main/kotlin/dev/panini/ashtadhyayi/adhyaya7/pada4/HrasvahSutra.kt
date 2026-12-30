package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toHrasva
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.4.59: ह्रस्वः. */
object HrasvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.59", text = "ह्रस्वः",
    hindiExplanation = "अभ्यास में स्थित स्वर का ह्रस्व आदेश होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740059,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (!("6.1.7" !in context.appliedSutras)) return false
        // 7.4.94 दीर्घो लघोः is the later, specific lengthening: अचीकरत्.
        if ("7.4.94" in context.appliedSutras) return false
        // So is the ई of 7.4.4: अपीप्यत्.
        if ("7.4.97" in context.appliedSutras) return false // अजीगणत्
        if ("7.4.4" in context.appliedSutras) return false
        // The ऐ of ऐयः is the आट् joined to the abhyāsa (6.1.90), not the abhyāsa's own vowel.
        if (context.terms.any { it.sourceDhatuId == "03.0017" } && "6.1.90" in context.appliedSutras) return false
        // So is 7.4.70 अत आदेः for the initial अ of a लिट् abhyāsa: आस, आनर्छ.
        if ("7.4.70" in context.appliedSutras || "7.4.69" in context.appliedSutras) return false
        // And 7.4.82 गुणो यङ्लुकोः, 7.4.83 दीर्घोऽकितः in यङ्: बोभूयते, पापच्यते.
        if (listOf("7.4.75", "7.4.82", "7.4.83", "7.4.84", "7.4.85", "7.4.86", "7.4.87", "7.4.90", "7.4.91", "7.4.92").any { it in context.appliedSutras }) return false
        // 3.1.6 दीर्घश्चाभ्यासस्य lengthens the इ that 7.4.79 has made: मीमांसते.
        if ("7.4.79" in context.appliedSutras && context.terms.any { it.upadesha == "सन्" && it.createdBySutra == "3.1.6" }) return false
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return false
        return context.samjnas.any { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA } &&
            abhyasa.varnas.any { it in SHORTENABLE_ABHYASA_VOWELS }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        val replacements = abhyasa.varnas.indices.filter { abhyasa.varnas[it] in SHORTENABLE_ABHYASA_VOWELS }
            // 1.1.48 एच इग्घ्रस्वादेशे: the short substitute of ए, ऐ is इ and of ओ, औ is उ (सिषेवे).
            .associateWith { when (val vowel = abhyasa.varnas[it] as Svara) {
                Svara.E, Svara.AI -> Svara.I; Svara.O, Svara.AU -> Svara.U; else -> vowel.toHrasva() } }
        return DerivationChange(
            context.replaceTermVarnaOccurrences(abhyasa.id, replacements, sutra),
            "7.4.59 shortens the vowel of the abhyāsa ${abhyasa.surface}.",
        )
    }

    private val SHORTENABLE_ABHYASA_VOWELS = setOf(Svara.AA, Svara.II, Svara.UU, Svara.RR, Svara.E, Svara.AI, Svara.O, Svara.AU)
}
