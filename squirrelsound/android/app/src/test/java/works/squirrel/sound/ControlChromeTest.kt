package works.squirrel.sound

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ControlChromeTest {
    @Test
    fun closedSheetHidesBothPanels() {
        for (page in ControlChrome.SheetPage.values()) {
            val panels = ControlChrome.panels(sheetOpen = false, page)
            assertFalse(panels.basic)
            assertFalse(panels.advanced)
        }
    }

    @Test
    fun openSheetShowsOnlyTheSelectedPage() {
        val settings = ControlChrome.panels(true, ControlChrome.SheetPage.SETTINGS)
        assertTrue(settings.basic)
        assertFalse(settings.advanced)

        val advanced = ControlChrome.panels(true, ControlChrome.SheetPage.ADVANCED)
        assertFalse(advanced.basic)
        assertTrue(advanced.advanced)
    }

    @Test
    fun tabIndexMapsOntoSheetPages() {
        assertEquals(ControlChrome.SheetPage.SETTINGS, ControlChrome.pageForTab(ControlChrome.SETTINGS_INDEX))
        assertEquals(ControlChrome.SheetPage.ADVANCED, ControlChrome.pageForTab(ControlChrome.ADVANCED_INDEX))
        assertEquals(ControlChrome.SheetPage.SETTINGS, ControlChrome.pageForTab(-1))
    }
}
