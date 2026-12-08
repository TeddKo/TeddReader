package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import com.tedd.teddreader.core.ui.teddMinimumInteractiveSize
import io.tedd.cmp.hig.components.action.HigButton
import io.tedd.cmp.hig.components.action.HigButtonSize
import io.tedd.cmp.hig.components.action.HigButtonStyle

/**
 * iOS 구현체: 탭 가능한 칩은 작은 HIG 캡슐 버튼(선택 시 틴트, 비선택 시 회색), 탭 불가능한 칩은 [TeddPillChip]
 * 알약. HIG 버튼 크기가 여백을 정하므로 탭 가능한 칩에는 [contentPadding]이 반영되지 않음.
 *
 * @param text 칩 라벨.
 * @param onClick 칩이 탭될 때 호출된다. null이면 정적인 알약으로 렌더링된다.
 * @param modifier 칩 루트에 적용되는 modifier.
 * @param enabled 칩이 탭에 반응할지 여부.
 * @param selected 선택 상태. 스타일과 접근성 selected 상태에 함께 반영된다.
 * @param contentPadding 탭 불가능한 칩의 라벨 여백.
 */
@Composable
actual fun TeddChip(
    text: String,
    onClick: (() -> Unit)?,
    modifier: Modifier,
    enabled: Boolean,
    selected: Boolean,
    contentPadding: PaddingValues?,
) {
    if (onClick == null) {
        TeddPillChip(text, null, modifier, enabled, selected, contentPadding)
        return
    }
    HigButton(
        text = text,
        onClick = onClick,
        modifier = modifier
            .teddMinimumInteractiveSize()
            .semantics { this.selected = selected },
        style = if (selected) HigButtonStyle.Tinted else HigButtonStyle.Gray,
        size = HigButtonSize.Small,
        enabled = enabled,
    )
}
