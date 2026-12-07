package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import io.tedd.cmp.hig.components.selection.HigCheckbox
import io.tedd.cmp.hig.components.selection.HigRadioButton
import io.tedd.cmp.hig.components.selection.HigToggle

/**
 * iOS 구현체: 상태 표시 전용([HigToggle]의 `onCheckedChange`가 null)으로 그리는 HIG 토글.
 *
 * @param checked 토글이 켜져 있는지 여부.
 * @param enabled 토글이 활성 상태로 그려지는지 여부.
 */
@Composable
internal actual fun TeddSwitchControl(checked: Boolean, enabled: Boolean) {
    HigToggle(checked = checked, onCheckedChange = null, enabled = enabled)
}

/**
 * iOS 구현체: 상태 표시 전용([HigCheckbox]의 `onCheckedChange`가 null)으로 그리는 HIG 체크박스.
 *
 * @param checked 체크박스가 선택되어 있는지 여부.
 * @param enabled 체크박스가 활성 상태로 그려지는지 여부.
 */
@Composable
internal actual fun TeddCheckboxControl(checked: Boolean, enabled: Boolean) {
    HigCheckbox(checked = checked, onCheckedChange = null, enabled = enabled)
}

/**
 * iOS 구현체: 상태 표시 전용([HigRadioButton]의 `onClick`이 null)으로 그리는 HIG 라디오 버튼.
 *
 * @param selected 라디오 버튼이 선택되어 있는지 여부.
 * @param enabled 라디오 버튼이 활성 상태로 그려지는지 여부.
 */
@Composable
internal actual fun TeddRadioControl(selected: Boolean, enabled: Boolean) {
    HigRadioButton(selected = selected, onClick = null, enabled = enabled)
}
