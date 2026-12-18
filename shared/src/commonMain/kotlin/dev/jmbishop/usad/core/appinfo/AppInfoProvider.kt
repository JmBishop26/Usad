package dev.jmbishop.usad.core.appinfo

interface AppInfoProvider {
    fun getAppVersion(): String
}