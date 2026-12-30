package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.38 लिटि वयो यः: the य् of वय् (2.4.41) has no samprasāraṇa in लिट्, so the व् takes it: उवाय, ऊयतुः. */
object LitiVayoYahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.38", text = "लिटि वयो यः",
    hindiExplanation = "लिट् में वय् के यकार को सम्प्रसारण नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 1, optional = false, kramaValue = 610038,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun governs(root: DerivationTerm) = root.sourceDhatuId == "01.1161" && root.varnas.lastOrNull() == Vyanjana.YA

    /** 6.1.17 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.38 acts through 6.1.17.")
}
