package dev.jmbishop.usad.core.appinfo

import android.content.Context
import androidx.core.content.pm.PackageInfoCompat

class AndroidAppInfoProvider(
    private val context: Context
) : AppInfoProvider {

    override fun getAppVersion(): String {
        val packageInfo = context.packageManager.getPackageInfo(
            context.packageName,
            0
        )

        val versionName = packageInfo.versionName ?: "Unknown"
        val buildNumber = PackageInfoCompat.getLongVersionCode(packageInfo)

        return "$versionName ($buildNumber)"
    }
}