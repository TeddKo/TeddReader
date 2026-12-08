package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderTypography
import com.tedd.teddreader.core.ui.LocalTeddContentColor
import com.tedd.teddreader.core.ui.teddOnSurfaceColor
import com.tedd.teddreader.core.ui.teddSurfaceFill
import com.tedd.teddreader.core.ui.extension.teddToggleable

/**
 * 제목/설명과 후행 스위치 그림([TeddSwitchControl])을 짝짓는 설정 행으로, 스위치 thumb만이 아니라 행
 * 전체가 탭 타깃이다 — 행 자체가 `role = Role.Switch`로 [teddToggleable]을 가지고, 접근성 시맨틱은
 * 행만 소유한다. Android 의 스위치 그림은 입력 없이 상태만 렌더링한다. iOS 의 HIG 토글은 썸 드래그
 * 전환을 위해 자체 제스처를 가지며, 스위치를 탭하거나 드래그하면 토글이 이벤트를 소비해 한 번만
 * 전환되고 그 밖의 행 영역 탭은 행이 전환한다([TeddRadioRow], [TeddCheckboxRow] 참고). 스위치 그림은
 * Android 에서 앱 토큰으로 색을 고정한 Material 스위치이고 iOS 에서 HIG 토글이다.
 *
 * @param title [teddReaderTypography]의 `settingTitle` 스타일로 표시되는 행의 주요 텍스트.
 * @param checked 스위치를 켜진 상태로 그릴지 여부.
 * @param onCheckedChange 행이 탭될 때 새 체크 상태와 함께 호출된다. [enabled]가 false인 동안에는
 * 호출되지 않는다.
 * @param modifier 행 루트에 적용되는 modifier.
 * @param description [title] 아래 흐린 색상으로 표시되는 두 번째 줄. null이면 생략된다.
 * @param enabled 행이 탭에 반응할지 여부. false이면 스위치도 비활성 색상으로 전환된다.
 * @param contentPadding 행 가장자리와 콘텐츠 사이의 패딩. null이면 테마의 screenPadding/small
 * 조합을 사용하여, 행의 가로 인셋이 그 안쪽 4dp에 놓이는 대신 [TeddSection]의 화면 패딩과
 * 맞춰진다.
 */
@Composable
fun TeddSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    description: String? = null,
    enabled: Boolean = true,
    contentPadding: PaddingValues? = null,
) {
    val spacing = teddReaderSpacing()
    val resolvedContentPadding = contentPadding ?: PaddingValues(
        horizontal = spacing.screenPadding,
        vertical = spacing.small,
    )
    val typography = teddReaderTypography()
    val colors = teddReaderColors()

    CompositionLocalProvider(LocalTeddContentColor provides teddOnSurfaceColor()) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .heightIn(min = spacing.rowHeight)
                .background(teddSurfaceFill(colors.surface))
                .teddToggleable(
                    value = checked,
                    onValueChange = onCheckedChange,
                    enabled = enabled,
                    role = Role.Switch,
                )
                .padding(resolvedContentPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(spacing.medium),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                TeddText(text = title, style = typography.settingTitle)
                if (description != null) {
                    TeddText(
                        text = description,
                        style = typography.settingDescription,
                        color = colors.onSurfaceVariant,
                    )
                }
            }
            TeddSwitchControl(checked = checked, enabled = enabled, onCheckedChange = onCheckedChange)
        }
    }
}

/** 제목과 설명을 갖춘 켜진 상태의 [TeddSwitchRow]를 렌더링하는 Compose 프리뷰. */
@Preview
@Composable
private fun TeddSwitchRowPreview() {
    TeddPreviewSurface {
        TeddSwitchRow(
            title = "Keep screen on",
            description = "Prevent the display from sleeping while reading.",
            checked = true,
            onCheckedChange = {},
        )
    }
}
