package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import io.tedd.cmp.hig.components.input.ClearButtonMode
import io.tedd.cmp.hig.components.input.HigTextEditor
import io.tedd.cmp.hig.components.input.HigTextField
import io.tedd.cmp.hig.components.input.HigTextFieldStyle

/**
 * iOS 구현체: [minLines]나 [maxLines]가 2 이상이면 테두리 있는 HIG 텍스트 에디터, 한 줄로 고정되면
 * 테두리 있는 HIG 텍스트 필드. 입력은 [rememberBoundTextFieldState]로 호출부의 값과 동기화한다. HIG 입력에는
 * 떠오르는 라벨이 없으므로 비어 있는 동안의 안내 문구는 [placeholder]를 우선하고 없을 때만 [label]을
 * 쓰며, [label]은 항상 접근성 설명으로 노출한다.
 *
 * @param value 필드의 현재 텍스트.
 * @param onValueChange 사용자가 필드를 편집할 때마다 새 텍스트와 함께 호출된다.
 * @param modifier `fillMaxWidth()`와 48dp 최소 높이가 적용된 뒤, 필드에 적용되는 modifier.
 * @param label 접근성 설명으로 쓰이는 라벨이며 [placeholder]가 없으면 안내 문구로도 쓰인다. null이면 생략된다.
 * @param placeholder [value]가 비어 있는 동안 표시되는 텍스트.
 * @param enabled 필드가 입력을 받을지 여부.
 * @param minLines 보이는 텍스트 줄의 최소 개수.
 * @param maxLines 필드가 내부적으로 스크롤되기 전, 보이는 텍스트 줄의 최대 개수. 1이면 한 줄 필드로 그린다.
 */
@Composable
actual fun TeddTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier,
    label: String?,
    placeholder: String?,
    enabled: Boolean,
    minLines: Int,
    maxLines: Int,
) {
    val state = rememberBoundTextFieldState(value, onValueChange)
    val hint = placeholder ?: label
    val fieldModifier = modifier
        .fillMaxWidth()
        .defaultMinSize(minHeight = teddReaderSpacing().touchTarget)
        .run { if (label != null) semantics { contentDescription = label } else this }

    if (minLines > 1 || maxLines > 1) {
        HigTextEditor(
            state = state,
            modifier = fieldModifier,
            placeholder = hint,
            minLines = minLines,
            maxLines = maxLines.coerceAtLeast(minLines),
            style = HigTextFieldStyle.RoundedBorder,
            enabled = enabled,
        )
    } else {
        HigTextField(
            state = state,
            modifier = fieldModifier,
            placeholder = hint,
            style = HigTextFieldStyle.RoundedBorder,
            enabled = enabled,
        )
    }
}

/**
 * iOS 구현체: IME 검색 액션에 연결된 테두리 있는 한 줄 HIG 텍스트 필드. 지우기 버튼은
 * [com.tedd.teddreader.core.ui.component.TeddSearchField]가 해석한 [trailingContent]가 맡으므로 HIG
 * 자체 지우기 버튼은 끈다.
 *
 * @param value 필드의 현재 텍스트.
 * @param onValueChange 사용자가 필드를 편집할 때마다 새 텍스트와 함께 호출된다.
 * @param modifier `fillMaxWidth()`와 48dp 최소 높이가 적용된 뒤 필드에 적용되는 modifier.
 * @param placeholder [value]가 비어 있을 때 표시되는 텍스트.
 * @param enabled 필드가 입력을 받을지 여부.
 * @param onSearch IME의 검색 액션이 트리거될 때 호출된다.
 * @param leadingContent 필드의 시작 부분에 표시되는 콘텐츠.
 * @param trailingContent 필드의 끝 부분에 표시되는 콘텐츠.
 */
@Composable
internal actual fun TeddSearchInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier,
    placeholder: String,
    enabled: Boolean,
    onSearch: (() -> Unit)?,
    leadingContent: (@Composable () -> Unit)?,
    trailingContent: (@Composable () -> Unit)?,
) {
    val state = rememberBoundTextFieldState(value, onValueChange)

    HigTextField(
        state = state,
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = teddReaderSpacing().touchTarget),
        placeholder = placeholder,
        style = HigTextFieldStyle.RoundedBorder,
        enabled = enabled,
        clearButton = ClearButtonMode.Never,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        onSubmit = { onSearch?.invoke() },
        leading = leadingContent,
        trailing = trailingContent,
    )
}
