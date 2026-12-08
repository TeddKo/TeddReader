package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderColors

/**
 * Android 구현체: 배경과 콘텐츠 색상을 앱 토큰으로 고정한 Material의 [Scaffold].
 *
 * @param modifier 스캐폴드에 적용된다.
 * @param topBar 화면의 상단 바.
 * @param bottomBar 화면의 하단 바.
 * @param contentWindowInsets [content]에 패딩으로 전달할 창 인셋.
 * @param content 화면 본문. 바들이 남긴 인셋을 전달받는다.
 */
@Composable
actual fun TeddScaffold(
    modifier: Modifier,
    topBar: @Composable () -> Unit,
    bottomBar: @Composable () -> Unit,
    contentWindowInsets: WindowInsets,
    content: @Composable (PaddingValues) -> Unit,
) {
    val colors = teddReaderColors()
    Scaffold(
        modifier = modifier,
        containerColor = colors.background,
        contentColor = colors.onBackground,
        topBar = topBar,
        bottomBar = bottomBar,
        contentWindowInsets = contentWindowInsets,
        content = content,
    )
}

/** Android 구현체: Material 스캐폴드의 기본 콘텐츠 인셋 [ScaffoldDefaults.contentWindowInsets]. */
@Composable
internal actual fun teddScaffoldWindowInsets(): WindowInsets = ScaffoldDefaults.contentWindowInsets

/** Android 구현체: 상태 바의 상단 인셋. */
@Composable
internal actual fun teddTopBarWindowInsets(): WindowInsets = WindowInsets.statusBars.only(WindowInsetsSides.Top)
