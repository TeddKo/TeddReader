package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import io.tedd.cmp.hig.components.selection.HigCheckbox
import io.tedd.cmp.hig.components.selection.HigRadioButton
import io.tedd.cmp.hig.components.selection.HigToggle

/**
 * iOS 구현체: 탭과 썸 드래그 전환을 직접 처리하는 HIG 토글. `onCheckedChange`가 null 이면 HIG 토글이
 * 제스처를 달지 않아 썸 드래그가 전환되지 않으므로 콜백을 연결한다. 토글이 소비한 탭은 부모 행의
 * 토글 가능 영역으로 전파되지 않아 한 번만 전환된다. 토글이 스스로 붙이는 시맨틱은 행의 스위치
 * 시맨틱과 겹쳐 VoiceOver 포커스가 둘로 나뉘므로 시맨틱을 비운 컨테이너로 감싼다.
 *
 * @param checked 토글이 켜져 있는지 여부.
 * @param enabled 토글이 활성 상태로 그려지고 입력에 반응하는지 여부.
 * @param onCheckedChange 토글 탭 또는 썸 드래그가 새 상태를 확정할 때 호출된다.
 */
@Composable
internal actual fun TeddSwitchControl(checked: Boolean, enabled: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Box(modifier = Modifier.clearAndSetSemantics { }) {
        HigToggle(checked = checked, onCheckedChange = onCheckedChange, enabled = enabled)
    }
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
