package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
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
 * iOS 구현체: 상태 표시 전용([HigCheckbox]의 `onCheckedChange`가 null)으로 그리는 HIG 체크박스. HIG 체크박스가 스스로 붙이는 병합 시맨틱이 행의 선택 시맨틱과 겹쳐 VoiceOver
 * 포커스가 둘로 나뉘므로 시맨틱을 비운 컨테이너로 감싼다.
 *
 * @param checked 체크박스가 선택되어 있는지 여부.
 * @param enabled 체크박스가 활성 상태로 그려지는지 여부.
 */
@Composable
internal actual fun TeddCheckboxControl(checked: Boolean, enabled: Boolean) {
    Box(modifier = Modifier.clearAndSetSemantics { }) {
        HigCheckbox(checked = checked, onCheckedChange = null, enabled = enabled)
    }
}

/**
 * iOS 구현체: 상태 표시 전용([HigRadioButton]의 `onClick`이 null)으로 그리는 HIG 라디오 버튼. 체크박스와 같은 이유로 시맨틱을 비운 컨테이너로 감싼다.
 *
 * @param selected 라디오 버튼이 선택되어 있는지 여부.
 * @param enabled 라디오 버튼이 활성 상태로 그려지는지 여부.
 */
@Composable
internal actual fun TeddRadioControl(selected: Boolean, enabled: Boolean) {
    Box(modifier = Modifier.clearAndSetSemantics { }) {
        HigRadioButton(selected = selected, onClick = null, enabled = enabled)
    }
}
