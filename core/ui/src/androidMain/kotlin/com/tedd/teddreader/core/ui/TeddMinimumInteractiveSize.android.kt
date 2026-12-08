package com.tedd.teddreader.core.ui

import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Android 에서는 Material 의 `minimumInteractiveComponentSize` 규칙을 그대로 적용한다. */
@Composable
internal actual fun Modifier.teddMinimumInteractiveSize(): Modifier = minimumInteractiveComponentSize()
