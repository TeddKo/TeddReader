package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderShapes
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderTypography

/**
 * Android 구현체: 서피스와 모양을 앱 토큰에 고정한 Material의 [DropdownMenu]. 선언된 섹션은 제목 행과
 * Material 항목 행으로, 섹션 사이는 [TeddDivider]로 그린다.
 *
 * @param expanded 메뉴가 표시 중인지 여부.
 * @param onDismissRequest 사용자가 선택 없이 메뉴를 닫을 때 호출된다.
 * @param modifier 메뉴 서피스에 적용되는 modifier.
 * @param content 메뉴의 섹션과 항목 선언.
 */
@Composable
actual fun BoxScope.TeddDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier,
    content: TeddMenuScope.() -> Unit,
) {
    val spacing = teddReaderSpacing()
    val typography = teddReaderTypography()
    val colors = teddReaderColors()
    val sections = TeddMenuScope().apply(content).sections
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        containerColor = colors.surfaceContainerLow,
        shape = teddReaderShapes().small,
    ) {
        sections.forEachIndexed { index, section ->
            if (index > 0) TeddDivider()
            section.title?.let {
                TeddText(
                    text = it,
                    modifier = Modifier.padding(
                        start = spacing.medium,
                        top = spacing.small,
                        end = spacing.medium,
                        bottom = spacing.xxSmall,
                    ),
                    style = typography.labelSmall,
                    color = colors.onSurfaceVariant,
                )
            }
            section.items.forEach { item ->
                DropdownMenuItem(
                    text = { TeddText(text = item.text, style = typography.settingTitle) },
                    onClick = item.onClick,
                    enabled = item.enabled,
                    leadingIcon = item.leadingIcon,
                )
            }
        }
    }
}
