package com.tedd.teddreader.core.ui.reader

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.tedd.teddreader.core.common.model.PageIndex
import com.tedd.teddreader.core.common.model.ReaderStyle
import com.tedd.teddreader.core.common.model.darkReaderStyle
import com.tedd.teddreader.core.designsystem.TeddReaderTheme
import com.tedd.teddreader.core.designsystem.teddReaderBreakpoints
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderTypography
import com.tedd.teddreader.core.ui.component.TeddIcon
import com.tedd.teddreader.core.ui.component.TeddIconButton
import com.tedd.teddreader.core.ui.component.TeddText
import com.tedd.teddreader.core.ui.icon.TeddIcons

/** Android 구현체: 리더 스타일 색상의 [ReaderChromeSurface] 위에 제목 줄과 액션 행을 배치한 상단 바. */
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
    val spacing = teddReaderSpacing()
    val resolvedContentPadding = contentPadding ?: PaddingValues(
        horizontal = spacing.small,
        vertical = spacing.xxSmall,
    )
    val typography = teddReaderTypography()

    ReaderChromeSurface(
        style = style,
        modifier = modifier.fillMaxWidth(),
        contentPadding = resolvedContentPadding,
        windowInsets = windowInsets,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(spacing.small),
        ) {
            if (navigationIcon != null) {
                navigationIcon()
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(spacing.none),
                horizontalAlignment = if (titleAtEnd) Alignment.End else Alignment.Start,
            ) {
                if (!titleLabel.isNullOrBlank()) {
                    TeddText(
                        text = titleLabel,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = if (titleAtEnd) TextAlign.End else TextAlign.Start,
                        modifier = Modifier.fillMaxWidth(),
                        style = typography.readerCaption,
                    )
                }
                TeddText(
                    text = title,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = if (titleAtEnd) TextAlign.End else TextAlign.Start,
                    modifier = Modifier.fillMaxWidth(),
                    style = typography.titleLarge,
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(spacing.xxSmall),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                actions()
            }
        }
    }
}

/** Android 구현체: 본문 위 상단·하단 가장자리에 바를 겹쳐 놓는 [Box]. [background]는 사용하지 않는다. */
@Composable
actual fun ReaderChromeScaffold(
    modifier: Modifier,
    background: Color,
    topBar: @Composable () -> Unit,
    bottomBar: @Composable () -> Unit,
    content: @Composable () -> Unit,
) {
    Box(modifier = modifier) {
        Box(modifier = Modifier.fillMaxSize()) { content() }
        Column(modifier = Modifier.align(Alignment.TopCenter).fillMaxWidth()) { topBar() }
        Column(modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()) { bottomBar() }
    }
}

/** Android 구현체: 리더 스타일 색상의 [ReaderChromeSurface] 위에 진행률과 액션 행을 배치한 하단 바. */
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
    val breakpoints = teddReaderBreakpoints()
    val resolvedContentPadding = contentPadding ?: PaddingValues(
        horizontal = spacing.small,
        vertical = spacing.xxSmall,
    )

    ReaderChromeSurface(
        style = style,
        modifier = modifier.fillMaxWidth(),
        contentPadding = resolvedContentPadding,
        windowInsets = windowInsets,
        dividerAtTop = true,
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            if (maxWidth < breakpoints.compact) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(spacing.small),
                ) {
                    if (progress != null) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterStart,
                        ) {
                            progress.invoke(this)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(
                            spacing.xxSmall,
                            Alignment.End,
                        ),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        actions()
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(spacing.small),
                ) {
                    if (progress != null) {
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.CenterStart,
                        ) {
                            progress.invoke(this)
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(spacing.xxSmall),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        actions()
                    }
                }
            }
        }
    }
}
