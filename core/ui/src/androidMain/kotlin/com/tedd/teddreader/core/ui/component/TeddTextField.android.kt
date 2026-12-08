package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderShapes
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderTypography

/**
 * Android 구현체: 모양 스케일, 활자 스타일, 서피스 컨테이너 색상을 앱 토큰에 고정한 Material의
 * [OutlinedTextField].
 *
 * @param value 필드의 현재 텍스트.
 * @param onValueChange 사용자가 필드를 편집할 때마다 새 텍스트와 함께 호출된다.
 * @param modifier `fillMaxWidth()`와 48dp 최소 높이가 적용된 뒤, 필드에 적용되는 modifier.
 * @param label 필드 콘텐츠 위에 표시되는 떠 있는 라벨. null이면 생략된다.
 * @param placeholder [value]가 비어 있을 때 표시되는 텍스트. null이면 생략된다.
 * @param enabled 필드가 입력을 받을지 여부.
 * @param minLines 보이는 텍스트 줄의 최소 개수.
 * @param maxLines 필드가 내부적으로 스크롤되기 전, 보이는 텍스트 줄의 최대 개수.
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
    val colors = teddReaderColors()
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = teddReaderSpacing().touchTarget),
        label = label?.let { { TeddText(text = it) } },
        placeholder = placeholder?.let { { TeddText(text = it) } },
        enabled = enabled,
        minLines = minLines,
        maxLines = maxLines,
        shape = teddReaderShapes().medium,
        textStyle = teddReaderTypography().bodyLarge,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = colors.surface,
            unfocusedContainerColor = colors.surface,
            disabledContainerColor = colors.surfaceContainerLow,
        ),
    )
}

/**
 * Android 구현체: IME 검색 액션에 연결된 한 줄짜리 Material [OutlinedTextField]로, [TeddTextField]와
 * 같은 모양, 활자, 컨테이너 색상 고정을 사용한다.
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
    val colors = teddReaderColors()
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = teddReaderSpacing().touchTarget),
        placeholder = { TeddText(text = placeholder) },
        leadingIcon = leadingContent,
        trailingIcon = trailingContent,
        singleLine = true,
        enabled = enabled,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearch?.invoke() }),
        shape = teddReaderShapes().medium,
        textStyle = teddReaderTypography().bodyLarge,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = colors.surface,
            unfocusedContainerColor = colors.surface,
            disabledContainerColor = colors.surfaceContainerLow,
        ),
    )
}
