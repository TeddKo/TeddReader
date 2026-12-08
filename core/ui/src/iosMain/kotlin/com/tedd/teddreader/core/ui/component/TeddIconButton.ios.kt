package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.sizeIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import io.tedd.cmp.hig.components.action.HigButton
import io.tedd.cmp.hig.components.action.HigButtonStyle

/**
 * iOS 구현체: 배경 없는 HIG 버튼 안의 아이콘. 48dp 최소 터치 크기와 버튼 자체의 접근성 라벨은 Android 와 동일.
 * HIG 버튼은 300ms 앱 전역 연타 차단을 끌 수 없으므로 [allowRapidTaps]가 true이면 [TeddClickableIconButton]으로 렌더링.
 *
 * @param onClick 버튼이 탭될 때 호출된다. [enabled]가 false인 동안에는 호출되지 않는다.
 * @param modifier 버튼 루트에 적용되는 modifier.
 * @param enabled 버튼이 탭에 반응할지 여부.
 * @param contentDescription 버튼의 접근성 라벨. null이거나 공백이면 붙지 않는다.
 * @param allowRapidTaps 연속 탭을 모두 전달해야 하는지 여부.
 * @param content 버튼 안에 표시되는 아이콘.
 */
@Composable
actual fun TeddIconButton(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    contentDescription: String?,
    allowRapidTaps: Boolean,
    content: @Composable () -> Unit,
) {
    if (allowRapidTaps) {
        TeddClickableIconButton(onClick, modifier, enabled, contentDescription, content)
        return
    }
    val touchTarget = teddReaderSpacing().touchTarget
    HigButton(
        onClick = onClick,
        modifier = modifier
            .sizeIn(minWidth = touchTarget, minHeight = touchTarget)
            .then(
                if (contentDescription.isNullOrBlank()) {
                    Modifier
                } else {
                    Modifier.semantics { this.contentDescription = contentDescription }
                },
            ),
        style = HigButtonStyle.Plain,
        enabled = enabled,
    ) {
        content()
    }
}
