package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow

/**
 * 값과 변경 콜백으로 입력을 소유하는 호출부와, [TextFieldState]를 입력 원천으로 요구하는 HIG 텍스트
 * 입력 사이를 잇는 양방향 바인딩.
 *
 * 호출부가 [value]를 바꾸면(예: 입력 초기화) 상태의 텍스트를 그 값으로 맞추고 커서를 끝에 두며, 사용자가
 * 상태를 편집하면 [value]와 다른 텍스트에 대해서만 [onValueChange]를 호출한다. 두 방향이 같은 텍스트에서
 * 서로를 다시 트리거하지 않도록 매번 현재 값과 비교한다.
 *
 * 호출부가 한 프레임 늦게 값을 되돌려주는 동안 사용자가 더 입력하면 늦게 도착한 이전 값이 상태를 덮어쓸
 * 수 있다. 값을 같은 프레임에 되돌려주는 동기 소유자를 전제로 이 한계를 받아들이며, 비동기 변환이 끼는
 * 입력에는 쓰지 않는다.
 *
 * @param value 호출부가 소유한 현재 텍스트.
 * @param onValueChange 사용자의 편집이 [value]와 다른 텍스트를 만들었을 때 새 텍스트와 함께 호출된다.
 * @return [value]와 동기화되는, 컴포지션 동안 유지되는 [TextFieldState].
 */
@Composable
internal fun rememberBoundTextFieldState(value: String, onValueChange: (String) -> Unit): TextFieldState {
    val state = rememberTextFieldState(value)
    val latestValue by rememberUpdatedState(value)
    val latestOnValueChange by rememberUpdatedState(onValueChange)

    LaunchedEffect(value) {
        if (state.text.toString() != value) state.setTextAndPlaceCursorAtEnd(value)
    }
    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }.collect { text ->
            if (text != latestValue) latestOnValueChange(text)
        }
    }
    return state
}
