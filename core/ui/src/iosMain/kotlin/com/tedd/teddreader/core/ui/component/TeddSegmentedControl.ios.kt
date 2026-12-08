package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.tedd.cmp.hig.components.selection.HigSegmentedControl

/**
 * iOS 구현체: 라벨을 텍스트 세그먼트로 선언해 그대로 넘기는 HIG 분할 컨트롤. 선택 필의 모양, 드래그
 * 선택, 햅틱, 세그먼트별 접근성 시맨틱은 HIG 컨트롤이 소유한다.
 *
 * @param labels 세그먼트에 표시할 라벨 목록. 2개 이상이어야 한다.
 * @param selectedIndex 현재 선택된 세그먼트의 인덱스.
 * @param onSelect 세그먼트가 선택되면 그 인덱스와 함께 호출된다.
 * @param modifier [HigSegmentedControl]에 적용되는 modifier.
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
    HigSegmentedControl(
        selectedIndex = selectedIndex,
        onSelect = onSelect,
        modifier = modifier,
        enabled = enabled,
    ) {
        labels.forEach { segment(it) }
    }
}
