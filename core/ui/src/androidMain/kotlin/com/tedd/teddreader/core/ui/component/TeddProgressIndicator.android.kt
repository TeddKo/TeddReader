package com.tedd.teddreader.core.ui.component

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Android 구현체: Material 의 [LinearProgressIndicator].
 *
 * @param progress 0에서 1 사이의 진행 정도.
 * @param modifier 진행 표시 루트에 적용되는 modifier.
 */
@Composable
internal actual fun TeddLinearProgress(progress: Float, modifier: Modifier) {
    LinearProgressIndicator(
        progress = { progress },
        modifier = modifier,
    )
}

/** Android 구현체: Material 의 [LoadingIndicator]. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal actual fun TeddActivityIndicator() {
    LoadingIndicator()
}
