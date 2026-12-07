package com.tedd.teddreader.core.ui.component

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import com.tedd.teddreader.core.designsystem.teddReaderColors

/**
 * Android 구현체: 색을 주변 Material 스킴 대신 앱 토큰에 고정한 [Switch]. 행이 입력을 소유하므로
 * `onCheckedChange`는 null 이다.
 *
 * @param checked 스위치가 켜져 있는지 여부.
 * @param enabled 스위치가 활성 상태로 그려지는지 여부.
 * @param onCheckedChange 행이 입력을 소유하므로 쓰이지 않는다.
 */
@Composable
internal actual fun TeddSwitchControl(checked: Boolean, enabled: Boolean, onCheckedChange: (Boolean) -> Unit) {
    val colors = teddReaderColors()
    Switch(
        checked = checked,
        onCheckedChange = null,
        enabled = enabled,
        colors = SwitchDefaults.colors(
            checkedThumbColor = colors.onPrimary,
            checkedTrackColor = colors.primary,
            checkedBorderColor = colors.primary,
            uncheckedThumbColor = colors.outline,
            uncheckedTrackColor = colors.surfaceContainerHighest,
            uncheckedBorderColor = colors.outline,
        ),
    )
}

/**
 * Android 구현체: 색을 주변 Material 스킴 대신 앱 토큰에 고정한 [Checkbox]. 행이 입력을 소유하므로
 * `onCheckedChange`는 null 이다.
 *
 * @param checked 체크박스가 선택되어 있는지 여부.
 * @param enabled 체크박스가 활성 상태로 그려지는지 여부.
 */
@Composable
internal actual fun TeddCheckboxControl(checked: Boolean, enabled: Boolean) {
    val colors = teddReaderColors()
    Checkbox(
        checked = checked,
        onCheckedChange = null,
        enabled = enabled,
        colors = CheckboxDefaults.colors(
            checkedColor = colors.primary,
            uncheckedColor = colors.onSurfaceVariant,
            checkmarkColor = colors.onPrimary,
        ),
    )
}

/**
 * Android 구현체: 색을 주변 Material 스킴 대신 앱 토큰에 고정한 [RadioButton]. 행이 입력을 소유하므로
 * `onClick`은 null 이다.
 *
 * @param selected 라디오 버튼이 선택되어 있는지 여부.
 * @param enabled 라디오 버튼이 활성 상태로 그려지는지 여부.
 */
@Composable
internal actual fun TeddRadioControl(selected: Boolean, enabled: Boolean) {
    val colors = teddReaderColors()
    RadioButton(
        selected = selected,
        onClick = null,
        enabled = enabled,
        colors = RadioButtonDefaults.colors(
            selectedColor = colors.primary,
            unselectedColor = colors.onSurfaceVariant,
        ),
    )
}
