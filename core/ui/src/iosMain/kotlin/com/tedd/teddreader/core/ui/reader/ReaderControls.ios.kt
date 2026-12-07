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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tedd.teddreader.core.common.model.ReaderStyle
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import io.tedd.cmp.hig.components.foundation.HigGlassShape
import io.tedd.cmp.hig.components.foundation.ScrollEdgeStyle
import io.tedd.cmp.hig.components.foundation.VerticalEdge
import io.tedd.cmp.hig.components.foundation.higGlass
import io.tedd.cmp.hig.components.foundation.higScrollEdgeEffect
import io.tedd.cmp.hig.components.navigation.HigNavBarGroup
import io.tedd.cmp.hig.components.navigation.HigNavigationBar
import io.tedd.cmp.hig.components.navigation.TitleDisplayMode

/** 하단 바 글래스 면의 모서리 반경으로, 두 줄 높이에서도 캡슐처럼 부풀지 않게 한다. */
private val BottomBarCornerRadius = 28.dp

/**
 * iOS 구현체: 리더 팔레트로 칠하지 않는 HIG 내비게이션 바와 HIG 스크롤 에지 띠. 챕터 라벨과 끝 정렬 제목은 HIG 바가 지원하지
 * 않아 쓰지 않으며, [style]과 [contentPadding]도 HIG 가 정하므로 사용하지 않는다.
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
    Box(modifier = modifier) {
        Box(Modifier.matchParentSize().higScrollEdgeEffect(VerticalEdge.Top, ScrollEdgeStyle.Hard))
        HigNavigationBar(
            title = title,
            displayMode = TitleDisplayMode.Inline,
            leading = navigationIcon?.let { icon -> { HigNavBarGroup { icon() } } },
            trailing = { HigNavBarGroup { actions() } },
            windowInsets = windowInsets,
        )
    }
}

/**
 * iOS 구현체: 진행률과 액션 행을 HIG 글래스 면 하나에 담은 하단 바와 HIG 스크롤 에지 띠. 리더 팔레트로 칠하지 않으며
 * [style]은 사용하지 않는다.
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

    Box(modifier = modifier.fillMaxWidth()) {
        Box(Modifier.matchParentSize().higScrollEdgeEffect(VerticalEdge.Bottom, ScrollEdgeStyle.Hard))
        Box(
            modifier = Modifier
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
