package com.tedd.teddreader.core.designsystem

import androidx.compose.runtime.Composable

/**
 * Android 는 Material 테마만 사용하므로 별도 플랫폼 테마 없이 [content]를 그대로 컴포지션합니다.
 *
 * @param darkTheme Android 에서는 사용하지 않는 다크 모드 여부입니다.
 * @param content 그대로 컴포지션할 콘텐츠입니다.
 */
@Composable
internal actual fun PlatformTheme(darkTheme: Boolean, content: @Composable () -> Unit) = content()
