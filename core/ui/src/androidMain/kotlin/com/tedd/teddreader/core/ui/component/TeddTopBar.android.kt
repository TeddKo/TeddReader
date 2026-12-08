package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderTypography
import com.tedd.teddreader.core.ui.LocalTeddContentColor

/** Android 구현체: 앱 서피스 색 위에 [Row]로 배치한 고정 높이 앱 바. */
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
    val typography = teddReaderTypography()
    val spacing = teddReaderSpacing()
    val colors = teddReaderColors()
    val resolvedContentPadding = contentPadding ?: PaddingValues(
        horizontal = spacing.medium,
        vertical = spacing.small,
    )

    CompositionLocalProvider(LocalTeddContentColor provides teddReaderColors().onSurface) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .background(colors.surface)
                .windowInsetsPadding(windowInsets)
                .heightIn(min = spacing.rowHeight)
                .padding(resolvedContentPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(spacing.small),
        ) {
            navigationIcon?.invoke(this)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(spacing.xxSmall),
            ) {
                TeddText(
                    text = title,
                    style = typography.titleLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (subtitle != null) {
                    TeddText(
                        text = subtitle,
                        style = typography.documentMeta,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            actions()
        }
    }
}
