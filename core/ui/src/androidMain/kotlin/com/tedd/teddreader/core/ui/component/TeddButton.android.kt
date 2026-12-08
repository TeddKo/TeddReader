package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderShapes
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderStroke
import com.tedd.teddreader.core.designsystem.teddReaderTypography
import com.tedd.teddreader.core.ui.extension.teddClickable

/** Android 구현체: [teddClickable] 위에 직접 만든 [TeddText] 라벨 버튼으로, [emphasis]마다 배경·테두리·콘텐츠 색상을 고른다. */
@Composable
actual fun TeddButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    emphasis: TeddButtonEmphasis,
    contentPadding: PaddingValues?,
) {
    val spacing = teddReaderSpacing()
    val resolvedContentPadding = contentPadding ?: PaddingValues(
        horizontal = spacing.large,
        vertical = spacing.small,
    )
    val typography = teddReaderTypography()
    val colors = teddReaderColors()
    val shape = teddReaderShapes().medium
    val strokeWidth = teddReaderStroke().hairline

    val backgroundColor: Color
    val contentColor: Color
    val borderColor: Color?

    when (emphasis) {
        TeddButtonEmphasis.Primary -> {
            backgroundColor = if (enabled) colors.primary else colors.onSurface.copy(alpha = 0.1f)
            contentColor = if (enabled) colors.onPrimary else colors.onSurfaceVariant.copy(alpha = 0.38f)
            borderColor = null
        }

        TeddButtonEmphasis.Secondary -> {
            backgroundColor = Color.Transparent
            contentColor = if (enabled) {
                colors.onSurfaceVariant
            } else {
                colors.onSurfaceVariant.copy(alpha = 0.38f)
            }
            borderColor = colors.outlineVariant
        }

        TeddButtonEmphasis.Text -> {
            backgroundColor = Color.Transparent
            contentColor = if (enabled) colors.primary else colors.onSurfaceVariant.copy(alpha = 0.38f)
            borderColor = null
        }

        TeddButtonEmphasis.Destructive -> {
            backgroundColor = Color.Transparent
            contentColor = if (enabled) colors.error else colors.error.copy(alpha = 0.6f)
            borderColor = null
        }
    }

    TeddText(
        text = text,
        modifier = modifier
            .defaultMinSize(minHeight = spacing.touchTarget)
            .background(color = backgroundColor, shape = shape)
            .run { if (borderColor != null) border(BorderStroke(strokeWidth, borderColor), shape) else this }
            .teddClickable(onClick = onClick, shape = shape, enabled = enabled, role = Role.Button)
            .padding(resolvedContentPadding)
            .wrapContentHeight(Alignment.CenterVertically),
        style = typography.labelLarge,
        color = contentColor,
        textAlign = TextAlign.Center,
    )
}

