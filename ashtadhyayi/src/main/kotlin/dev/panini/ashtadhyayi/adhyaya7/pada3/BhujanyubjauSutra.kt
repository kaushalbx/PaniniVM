package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.61 भुजन्युब्जौ पाण्युपतापयोः: भुजः पाणिः, न्युब्ज उपतापः; elsewhere भोगः, समुद्गः. */
object BhujanyubjauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.61", text = "भुजन्युब्जौ पाण्युपतापयोः",
    hindiExplanation = "हाथ अर्थ में भुज और रोग अर्थ में न्युब्ज निपातन हैं।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730061,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** Neither the guttural nor guṇa. */
    fun forbids(root: DerivationTerm, context: DerivationState) = root.sourceDhatuId == "07.0017" && context.says(DerivationalEnvironment.PANI_ARTHA) ||
        root.sourceDhatuId == "06.0023" && context.says(DerivationalEnvironment.UPATAPA_ARTHA)

    /** 7.3.52 and 7.3.86 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.61 acts through 7.3.52 and 7.3.86.")
}
