package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.systemBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.ui.LocalTeddContentColor
import io.tedd.cmp.hig.components.foundation.HigScaffold

/**
 * iOS 구현체: 배경을 앱 배경으로 고정한 HIG 스캐폴드로, 바 아래까지 연장되는 콘텐츠에 바 높이만큼의
 * 패딩을 전달한다. 상단 바는 스스로 상태 바 인셋을 포함하므로 상단 바가 없는 화면의 본문 상단 패딩은 0 이
 * 되는데, Material 스캐폴드처럼 그 경우 [contentWindowInsets]의 상단 인셋이 본문에 전달되도록 둘 중 큰
 * 값을 쓴다. 하단은 HIG 하단 바가 인셋 위에 놓이는 구조라 바 높이에 하단 인셋이 더해진 값을 그대로 전달하며,
 * 바 높이 자체에 인셋을 포함하는 Material 과 같은 값으로 맞출 수는 없다.
 *
 * 스캐폴드 서피스 위의 글자색이 앱 배경의 콘텐츠 색상을 따르도록 콘텐츠 색상을 함께 발행한다.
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
    val insetTop = contentWindowInsets.asPaddingValues().calculateTopPadding()
    CompositionLocalProvider(LocalTeddContentColor provides colors.onBackground) {
        HigScaffold(
            modifier = modifier,
            topBar = topBar,
            bottomBar = bottomBar,
            background = colors.background,
            contentWindowInsets = contentWindowInsets,
        ) { padding ->
            content(
                PaddingValues.Absolute(
                    left = padding.calculateLeftPadding(LocalLayoutDirection.current),
                    top = maxOf(padding.calculateTopPadding(), insetTop),
                    right = padding.calculateRightPadding(LocalLayoutDirection.current),
                    bottom = padding.calculateBottomPadding(),
                ),
            )
        }
    }
}

/** iOS 구현체: 시스템 바 영역([WindowInsets.Companion.systemBars])을 기본 콘텐츠 인셋으로 쓴다. */
@Composable
internal actual fun teddScaffoldWindowInsets(): WindowInsets = WindowInsets.systemBars
