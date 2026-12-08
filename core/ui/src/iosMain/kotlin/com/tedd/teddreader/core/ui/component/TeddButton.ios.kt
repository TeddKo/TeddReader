package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import io.tedd.cmp.hig.components.action.HigButton
import io.tedd.cmp.hig.components.action.HigButtonRole
import io.tedd.cmp.hig.components.action.HigButtonStyle

/**
 * iOS 구현체: HIG 버튼. [TeddButtonEmphasis.Primary]는 채워진 버튼, [TeddButtonEmphasis.Secondary]는 회색
 * 배경 버튼, [TeddButtonEmphasis.Text]는 배경 없는 버튼, [TeddButtonEmphasis.Destructive]는 파괴 역할의
 * 배경 없는 버튼으로 옮긴다. [contentPadding]이 있으면 HIG 버튼 바깥 여백으로 적용한다. 보이는 캡슐 높이는 HIG 그대로 두고
 * 탭 영역만 48dp 최소 높이로 확보.
 *
 * @param text 버튼 라벨.
 * @param onClick 버튼이 탭될 때 호출된다. [enabled]가 false인 동안에는 호출되지 않는다.
 * @param modifier 버튼 루트에 적용되는 modifier.
 * @param enabled 버튼이 탭에 반응할지 여부.
 * @param emphasis 렌더링할 시각적 처리.
 * @param contentPadding 지정되면 버튼 바깥 여백으로 적용된다.
 */
@Composable
actual fun TeddButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    emphasis: TeddButtonEmphasis,
    contentPadding: PaddingValues?,
) {
    val style = when (emphasis) {
        TeddButtonEmphasis.Primary -> HigButtonStyle.Filled
        TeddButtonEmphasis.Secondary -> HigButtonStyle.Gray
        TeddButtonEmphasis.Text, TeddButtonEmphasis.Destructive -> HigButtonStyle.Plain
    }
    val role = if (emphasis == TeddButtonEmphasis.Destructive) HigButtonRole.Destructive else HigButtonRole.Normal
    HigButton(
        text = text,
        onClick = onClick,
        modifier = (if (contentPadding != null) modifier.padding(contentPadding) else modifier)
            .sizeIn(minHeight = teddReaderSpacing().touchTarget),
        style = style,
        role = role,
        enabled = enabled,
    )
}
