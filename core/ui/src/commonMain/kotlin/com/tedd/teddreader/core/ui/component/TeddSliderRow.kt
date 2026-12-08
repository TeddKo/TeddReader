package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.tedd.teddreader.core.designsystem.teddReaderColors
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import com.tedd.teddreader.core.designsystem.teddReaderTypography
import com.tedd.teddreader.core.ui.LocalTeddContentColor
import com.tedd.teddreader.core.ui.teddOnSurfaceColor
import com.tedd.teddreader.core.ui.teddSurfaceFill

/**
 * [TeddSlider]에 제목과 선택적 포맷된 값(예: "18sp")으로 라벨을 붙이는 설정 행으로, 이들을 쌓아
 * [TeddSwitchRow]/[TeddRadioRow]와 나란히 [TeddOptionGroup] 안에 바로 놓일 수 있게 하며, 각 호출자가
 * 제목-값 헤더를 직접 다시 만들 필요가 없게 한다.
 *
 * @param title [teddReaderTypography]의 `settingTitle` 스타일로 표시되는 행의 라벨.
 * @param value 슬라이더의 현재 값. [valueRange] 안에 들어야 한다.
 * @param onValueChange 슬라이더가 드래그되는 동안 새 값과 함께 계속 호출된다.
 * @param valueRange [value]가 가질 수 있는 포함 범위.
 * @param modifier 행 루트에 적용되는 modifier.
 * @param valueLabel 행의 후행 가장자리에 표시되는, [value]의 포맷된 표시(예: "18sp"). null이면
 * 생략된다.
 * @param steps [valueRange] 양 끝 사이의 이산 단계 수. 0이면 슬라이더는 연속적이다.
 * @param enabled 슬라이더가 드래그에 반응할지 여부.
 * @param onValueChangeFinished 드래그 제스처가 끝난 뒤 한 번 호출되며, 연속적인 [onValueChange]와는
 * 구별된다 — [onValueChange]에 전달된 값이 여기서 반복되지는 않는다.
 * @param contentPadding 행 가장자리와 콘텐츠 사이의 패딩. null이면 테마의 medium(모든 방향) 값을
 * 사용한다.
 */
@Composable
fun TeddSliderRow(
    title: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    modifier: Modifier = Modifier,
    valueLabel: String? = null,
    steps: Int = 0,
    enabled: Boolean = true,
    onValueChangeFinished: (() -> Unit)? = null,
    contentPadding: PaddingValues? = null,
) {
    val spacing = teddReaderSpacing()
    val resolvedContentPadding = contentPadding ?: PaddingValues(spacing.medium)
    val typography = teddReaderTypography()
    val colors = teddReaderColors()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(teddSurfaceFill(colors.surface))
            .padding(resolvedContentPadding),
    ) {
        CompositionLocalProvider(LocalTeddContentColor provides teddOnSurfaceColor()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TeddText(
                    text = title,
                    modifier = Modifier.weight(1f),
                    style = typography.settingTitle,
                )
                if (valueLabel != null) {
                    TeddText(
                        text = valueLabel,
                        style = typography.labelLarge,
                        color = colors.onSurfaceVariant,
                    )
                }
            }
            TeddSlider(
                value = value,
                onValueChange = onValueChange,
                valueRange = valueRange,
                steps = steps,
                enabled = enabled,
                onValueChangeFinished = onValueChangeFinished,
            )
        }
    }
}

/**
 * 앱의 슬라이더로, 값 범위 위에서 드래그와 키보드 조작으로 값을 고르는 컨트롤이다. [TeddSliderRow]가
 * 제목과 값 라벨을 붙여 설정 행으로 쓰고, 리더 하단 바가 페이지 이동 슬라이더로 직접 쓴다.
 *
 * 그리는 방식은 플랫폼마다 다르다. Android 는 Material 의 [androidx.compose.material3.Slider] 위에,
 * 사용자가 실제로 누르거나 드래그하기 전까지 보이지 않는 thumb 와 평평한 2색 track 을 다시 그려 올린다.
 * iOS 는 HIG 슬라이더를 사용한다. 값 전달 규칙은 두 플랫폼이 같다.
 *
 * @param value 슬라이더의 현재 값. [valueRange] 안에 들어야 한다.
 * @param onValueChange 슬라이더가 드래그되는 동안 새 값과 함께 계속 호출된다.
 * @param valueRange [value]가 가질 수 있는 포함 범위.
 * @param modifier 슬라이더 루트에 적용되는 modifier.
 * @param steps [valueRange] 양 끝 사이의 이산 단계 수. 0이면 슬라이더는 연속적이다.
 * @param enabled 슬라이더가 드래그에 반응할지 여부.
 * @param onValueChangeFinished 드래그 제스처가 끝난 뒤 한 번 호출되며, 연속적인 [onValueChange]와는
 * 구별된다.
 */
@Composable
expect fun TeddSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    modifier: Modifier = Modifier,
    steps: Int = 0,
    enabled: Boolean = true,
    onValueChangeFinished: (() -> Unit)? = null,
)

/** 글자 크기 값과 포맷된 라벨을 갖춘 [TeddSliderRow]를 렌더링하는 Compose 프리뷰. */
@Preview
@Composable
private fun TeddSliderRowPreview() {
    TeddPreviewSurface {
        TeddSliderRow(
            title = "Font size",
            value = 18f,
            valueLabel = "18sp",
            valueRange = 12f..32f,
            onValueChange = {},
        )
    }
}
