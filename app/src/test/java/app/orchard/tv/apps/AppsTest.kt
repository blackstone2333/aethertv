package app.orchard.tv.apps

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class AppsTest {
    private val context: Context = RuntimeEnvironment.getApplication()
    private val packages = shadowOf(context.packageManager)
    private val shop = ComponentName("com.xiaomi.mitv.shop", "com.xiaomi.mitv.shop.ShopHomeActivity")

    private fun addShop(exported: Boolean = true) {
        val info = packages.addActivityIfNotPresent(shop)
        info.exported = exported
        info.packageName = shop.packageName
        info.name = shop.className
        packages.addOrUpdateActivity(info)
    }

    private fun load() = runBlocking { AppCatalog.load(context) }.map { it.packageName }

    @Test
    fun unlistedShopEntryIsListed() {
        addShop()
        assertTrue("com.xiaomi.mitv.shop" in load())
    }

    @Test
    fun unlistedShopMustBeExported() {
        addShop(exported = false)
        assertFalse("com.xiaomi.mitv.shop" in load())
    }

    @Test
    fun disabledShopIsNotListed() {
        addShop()
        context.packageManager.setComponentEnabledSetting(
            shop, PackageManager.COMPONENT_ENABLED_STATE_DISABLED, PackageManager.DONT_KILL_APP,
        )
        assertFalse("com.xiaomi.mitv.shop" in load())
    }
}
