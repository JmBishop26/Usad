package dev.jmbishop.usad.core.ui.components

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.gif.AnimatedImageDecoder
import coil3.gif.GifDecoder
import usad.shared.generated.resources.Res.getUri

@Composable
actual fun UsadGifImage(
    resource: String,
    modifier: Modifier,
    contentDescription: String?,
) {
    val context = LocalPlatformContext.current

    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                if (Build.VERSION.SDK_INT >= 28) add(AnimatedImageDecoder.Factory())
                else add(GifDecoder.Factory())
            }
            .build()
    }

    AsyncImage(
        model = getUri(resource),
        imageLoader = imageLoader,
        contentDescription = contentDescription,
        modifier = modifier
    )
}