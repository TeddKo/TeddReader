package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.tedd.cmp.hig.components.navigation.HigNavBarGroup
import io.tedd.cmp.hig.components.navigation.HigNavigationBar
import io.tedd.cmp.hig.components.navigation.TitleDisplayMode

/**
 * iOS 구현체: 앱 배경을 칠하지 않는 HIG 내비게이션 바를 인라인 제목으로 사용하고, 선행·후행 콘텐츠는 각각
 * 글래스 그룹 하나에 담는다. 바 배경과 콘텐츠 색은 HIG 쪽이 정하므로 [contentPadding]은 사용하지 않는다.
 *
 * @param title 바의 제목.
 * @param modifier 바 루트에 적용되는 modifier.
 * @param subtitle 제목 아래 보조 줄. null이면 생략된다.
 * @param navigationIcon 바의 시작 부분 콘텐츠. null이면 생략된다.
 * @param windowInsets 바가 비켜야 할 시스템 영역.
 * @param contentPadding iOS 에서는 사용하지 않는다.
 * @param actions 바의 끝 부분 콘텐츠.
 */
@Composable
actual fun TeddTopBar(
    title: String,
    modifier: Modifier,
    subtitle: String?,
    navigationIcon: (@Composable RowScope.() -> Unit)?,
    windowInsets: WindowInsets,
    contentPadding: PaddingValues?,
    actions: @Composable RowScope.() -> Unit,
) {
    HigNavigationBar(
        title = title,
        modifier = modifier,
        displayMode = TitleDisplayMode.Inline,
        subtitle = subtitle,
        leading = navigationIcon?.let { icon -> { HigNavBarGroup { icon() } } },
        trailing = { HigNavBarGroup { actions() } },
        windowInsets = windowInsets,
    )
}
