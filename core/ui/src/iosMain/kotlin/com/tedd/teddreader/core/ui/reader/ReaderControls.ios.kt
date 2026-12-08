package com.tedd.teddreader.core.ui.reader

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.foundation.ScrollState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tedd.teddreader.core.common.model.ReaderStyle
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.ui.LocalTeddContentColor
import io.tedd.cmp.hig.components.foundation.HigGlassShape
import io.tedd.cmp.hig.components.foundation.HigTheme
import io.tedd.cmp.hig.components.foundation.HigScaffold
import io.tedd.cmp.hig.components.foundation.ReportScroll
import io.tedd.cmp.hig.components.foundation.higGlass
import io.tedd.cmp.hig.components.navigation.HigNavBarGroup
import io.tedd.cmp.hig.components.navigation.HigNavigationBar
import io.tedd.cmp.hig.components.navigation.TitleDisplayMode

/** 하단 바 글래스 면의 모서리 반경으로, 두 줄 높이에서도 캡슐처럼 부풀지 않게 한다. */
private val BottomBarCornerRadius = 28.dp

/**
 * iOS 구현체: HIG 스캐폴드의 상·하단 바 슬롯에 두 바를 놓아 라이브러리의 스크롤 에지 효과를 바 뒤에 깐다.
 * 리더 페이지는 스크롤러가 아니라 에지 효과가 켜질 기준이 없으므로, 맨 위가 아닌 상태로 고정한
 * [ScrollState]를 스크롤러로 등록해 상단 에지가 바가 보이는 동안 항상 나타나게 한다.
 */
@Composable
actual fun ReaderChromeScaffold(
    modifier: Modifier,
    background: Color,
    topBar: @Composable () -> Unit,
    bottomBar: @Composable () -> Unit,
    content: @Composable () -> Unit,
) {
    HigScaffold(
        modifier = modifier,
        topBar = topBar,
        bottomBar = bottomBar,
        background = background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
    ) {
        ReportScroll(remember { ScrollState(1) })
        content()
    }
}

/**
 * iOS 구현체: 리더 팔레트로 칠하지 않는 HIG 내비게이션 바. 뒤로 가기는 글래스 원 하나로 그대로 두고 액션은
 * 글래스 그룹 하나에 담는다. 챕터 라벨과 끝 정렬 제목은 HIG 바가 지원하지 않아 쓰지 않으며, [style]과
 * [contentPadding]도 HIG 가 정하므로 사용하지 않는다. 글래스 위 아이콘과 글자는 HIG 라벨 색을 따른다.
 */
@Composable
actual fun ReaderTopControls(
    title: String,
    style: ReaderStyle,
    modifier: Modifier,
    titleLabel: String?,
    navigationIcon: (@Composable () -> Unit)?,
    windowInsets: WindowInsets,
    contentPadding: PaddingValues?,
    actions: @Composable RowScope.() -> Unit,
    titleAtEnd: Boolean,
) {
    CompositionLocalProvider(LocalTeddContentColor provides HigTheme.colors.label) {
        HigNavigationBar(
            title = title,
            modifier = modifier,
            displayMode = TitleDisplayMode.Inline,
            leading = navigationIcon?.let { icon -> { icon() } },
            trailing = { HigNavBarGroup { actions() } },
            windowInsets = windowInsets,
        )
    }
}

/**
 * iOS 구현체: 진행률과 액션 행을 HIG 글래스 면 하나에 담은 하단 바. 리더 팔레트로 칠하지 않으며
 * [style]은 사용하지 않는다. 글래스 위 아이콘과 글자는 HIG 라벨 색을 따른다.
 */
@Composable
actual fun ReaderBottomControls(
    style: ReaderStyle,
    modifier: Modifier,
    progress: (@Composable BoxScope.() -> Unit)?,
    windowInsets: WindowInsets,
    contentPadding: PaddingValues?,
    actions: @Composable RowScope.() -> Unit,
) {
    val spacing = teddReaderSpacing()
    val resolvedContentPadding = contentPadding ?: PaddingValues(
        horizontal = spacing.small,
        vertical = spacing.xxSmall,
    )

    CompositionLocalProvider(LocalTeddContentColor provides HigTheme.colors.label) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .windowInsetsPadding(windowInsets)
                .padding(horizontal = spacing.medium)
                .higGlass(HigGlassShape.Rounded(BottomBarCornerRadius))
                .padding(resolvedContentPadding),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(spacing.xxSmall),
            ) {
                if (progress != null) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                        progress.invoke(this)
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(spacing.xxSmall, Alignment.End),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    actions()
                }
            }
        }
    }
}
