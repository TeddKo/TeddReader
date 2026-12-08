package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderTypography

/**
 * Android 구현체: Material 의 [SingleChoiceSegmentedButtonRow]와 [SegmentedButton]에 앱 색상 토큰을
 * 고정한 분할 컨트롤. 선택된 세그먼트는 브랜드 primary 계열 컨테이너와 테두리로, 나머지는 표면색과
 * outline 테두리로 그려 라이트/다크/세피아 팔레트에서 모두 읽힌다. 세그먼트는 단일 선택 행이
 * 제공하는 라디오 버튼 역할과 selected 시맨틱을 갖는다. 선택 표시 체크 아이콘은 짧은 라벨 폭을
 * 지키기 위해 비운다.
 *
 * @param labels 세그먼트에 표시할 라벨 목록. 2개 이상이어야 한다.
 * @param selectedIndex 현재 선택된 세그먼트의 인덱스.
 * @param onSelect 세그먼트가 선택되면 그 인덱스와 함께 호출된다.
 * @param modifier 행 루트에 적용되는 modifier.
 * @param enabled 컨트롤이 입력에 반응할지 여부.
 */
@Composable
actual fun TeddSegmentedControl(
    labels: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier,
    enabled: Boolean,
) {
    val colors = teddReaderColors()
    val typography = teddReaderTypography()
    SingleChoiceSegmentedButtonRow(modifier = modifier.fillMaxWidth()) {
        labels.forEachIndexed { index, label ->
            SegmentedButton(
                selected = index == selectedIndex,
                onClick = { onSelect(index) },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = labels.size),
                enabled = enabled,
                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = colors.primaryContainer,
                    activeContentColor = colors.onPrimaryContainer,
                    activeBorderColor = colors.primary,
                    inactiveContainerColor = colors.surface,
                    inactiveContentColor = colors.onSurface,
                    inactiveBorderColor = colors.outline,
                ),
                icon = {},
                label = { TeddText(text = label, style = typography.labelLarge, color = LocalContentColor.current, maxLines = 1) },
            )
        }
    }
}
