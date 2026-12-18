package dev.jmbishop.usad

import androidx.compose.ui.window.ComposeUIViewController
import dev.jmbishop.usad.core.di.initIosKoin
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
    initIosKoin()

    return ComposeUIViewController {
        UsadApp()
    }
}