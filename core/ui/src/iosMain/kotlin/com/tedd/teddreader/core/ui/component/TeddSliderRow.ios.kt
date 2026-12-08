package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderColors
import io.tedd.cmp.hig.components.selection.HigSlider

/**
 * iOS 구현체: 값 범위, 단계, 활성 여부, 드래그 종료 콜백을 그대로 넘기는 HIG 슬라이더. 채움 색은 앱의 primary 를 따르고 thumb 와 track 의
 * 모양, 누름 렌즈, 단계 햅틱은 HIG 슬라이더가 소유한다.
 *
 * @param value 슬라이더의 현재 값. [valueRange] 안에 들어야 한다.
 * @param onValueChange 슬라이더가 드래그되는 동안 새 값과 함께 계속 호출된다.
 * @param valueRange [value]가 가질 수 있는 포함 범위.
 * @param modifier [HigSlider]에 적용되는 modifier.
 * @param steps [valueRange] 양 끝 사이의 이산 단계 수. 0이면 슬라이더는 연속적이다.
 * @param enabled 슬라이더가 드래그에 반응할지 여부.
 * @param onValueChangeFinished 드래그 제스처가 끝난 뒤 한 번 호출된다.
 */
@Composable
actual fun TeddSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    modifier: Modifier,
    steps: Int,
    enabled: Boolean,
    onValueChangeFinished: (() -> Unit)?,
) {
    HigSlider(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        valueRange = valueRange,
        steps = steps,
        enabled = enabled,
        onValueChangeFinished = onValueChangeFinished,
        tint = teddReaderColors().primary,
    )
}
