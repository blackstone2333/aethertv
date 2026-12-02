package app.orchard.tv.system

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TclSourceNameTest {
    @Test
    fun middlewareNamesAreStable() {
        assertEquals("HDMI1", tclSourceName(SourceKind.Hdmi, "HDMI 1"))
        assertEquals("HDMI2", tclSourceName(SourceKind.Hdmi, "HDMI2"))
        assertEquals("DTV", tclSourceName(SourceKind.Tuner, "TV"))
        assertEquals("AV1", tclSourceName(SourceKind.Av, "AV"))
    }

    @Test
    fun unknownInputHasNoMiddlewareName() {
        assertNull(tclSourceName(SourceKind.Hdmi, "Game console"))
        assertNull(tclSourceName(SourceKind.Hdmi, "Game 1"))
        assertNull(tclSourceName(SourceKind.Other, "Other"))
    }
}
