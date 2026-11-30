package app.orchard.tv.update

import android.content.Intent
import app.orchard.tv.system.HomeStatus
import org.junit.Assert.assertEquals
import org.junit.Test

class UpdatesTest {
    @Test
    fun installerReturnsToHomeOnlyWhenAerialIsDefaultHome() {
        assertEquals(
            Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_TASK_ON_HOME,
            Updates.installerFlags(HomeStatus.Default),
        )
        assertEquals(Intent.FLAG_ACTIVITY_NEW_TASK, Updates.installerFlags(HomeStatus.Guarded))
        assertEquals(Intent.FLAG_ACTIVITY_NEW_TASK, Updates.installerFlags(HomeStatus.NotDefault))
    }
}
