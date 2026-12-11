package works.squirrel.sound

/**
 * Which settings panels are on screen.
 *
 * The spectrum stays full-bleed under the control bar. Basic and Advanced
 * panels take space only while the settings sheet is open on that page, so
 * [SpectrumControls.SplitRatio] is applied to the whole plot, not to a
 * leftover strip under a permanent control stack.
 */
object ControlChrome {
    enum class SheetPage { SETTINGS, ADVANCED }

    const val SETTINGS_INDEX = 0
    const val ADVANCED_INDEX = 1

    data class Panels(val basic: Boolean, val advanced: Boolean)

    fun pageForTab(index: Int): SheetPage =
        if (index == ADVANCED_INDEX) SheetPage.ADVANCED else SheetPage.SETTINGS

    fun panels(sheetOpen: Boolean, page: SheetPage): Panels {
        if (!sheetOpen) return Panels(basic = false, advanced = false)
        return when (page) {
            SheetPage.SETTINGS -> Panels(basic = true, advanced = false)
            SheetPage.ADVANCED -> Panels(basic = false, advanced = true)
        }
    }
}
