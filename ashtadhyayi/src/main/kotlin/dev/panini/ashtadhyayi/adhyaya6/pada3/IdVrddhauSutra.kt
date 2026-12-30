package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.3.28 इद्वृद्धौ: आग्निवारुणीमनड्वाहीमालभेत, आग्निमारुतं कर्म; not before विष्णु: आग्नावैष्णवम्. */
object IdVrddhauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.28", text = "इद्वृद्धौ",
    hindiExplanation = "देवताद्वन्द्व में उत्तरपद को वृद्धि होने पर अग्नि के अन्त्य को इ होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 3, optional = false, kramaValue = 630028,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The आ of 6.3.26 or ई of 6.3.27 stands before a later member that is to have vṛddhi. */
    fun governs(stem: List<Varna>) = stem.take(3) == "अग्न्".toVarnas() && stem.getOrNull(3) in setOf(Svara.AA, Svara.II) && stem.drop(4) != "विष्णु".toVarnas()

    /** 7.3.21 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.3.28 acts through 7.3.21.")
}
