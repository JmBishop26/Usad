package dev.jmbishop.usad.core.appinfo

import platform.Foundation.NSBundle

class IosAppInfoProvider : AppInfoProvider {

    override fun getAppVersion(): String {
        val bundle = NSBundle.mainBundle

        val versionName = bundle.objectForInfoDictionaryKey(
            "CFBundleShortVersionString"
        ) as? String ?: "Unknown"

        val buildNumber = bundle.objectForInfoDictionaryKey(
            "CFBundleVersion"
        ) as? String ?: "Unknown"

        return "$versionName ($buildNumber)"
    }
}