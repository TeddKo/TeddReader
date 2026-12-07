package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderShapes
import com.tedd.teddreader.core.designsystem.teddReaderTypography

/**
 * Android 구현체: 서피스와 모양을 앱 토큰에 고정한 Material의 [DropdownMenu].
 *
 * @param expanded 메뉴가 표시 중인지 여부.
 * @param onDismissRequest 사용자가 선택 없이 메뉴를 닫을 때 호출된다.
 * @param modifier 메뉴 서피스에 적용되는 modifier.
 * @param content 메뉴의 행들.
 */
@Composable
actual fun BoxScope.TeddDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        containerColor = teddReaderColors().surfaceContainerLow,
        shape = teddReaderShapes().small,
        content = content,
    )
}

/**
 * Android 구현체: 라벨을 `settingTitle` 스타일로 고정한 Material의 [DropdownMenuItem].
 *
 * @param text 항목의 라벨.
 * @param onClick 항목이 탭될 때 호출된다.
 * @param modifier 내부 [DropdownMenuItem]에 적용되는 modifier.
 * @param enabled 항목이 탭에 반응할지 여부.
 * @param leadingIcon 라벨 앞에 표시되는 콘텐츠.
 * @param trailingIcon 라벨 뒤에 표시되는 콘텐츠.
 */
@Composable
actual fun TeddDropdownMenuItem(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    leadingIcon: (@Composable () -> Unit)?,
    trailingIcon: (@Composable () -> Unit)?,
) {
    val typography = teddReaderTypography()
    DropdownMenuItem(
        text = { TeddText(text = text, style = typography.settingTitle) },
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
    )
}
