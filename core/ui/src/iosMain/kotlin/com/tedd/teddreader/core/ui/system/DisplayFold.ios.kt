package com.tedd.teddreader.core.ui.system

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import io.tedd.cmp.hig.components.adaptive.HigFoldState
import io.tedd.cmp.hig.components.adaptive.HigPosture
import io.tedd.cmp.hig.components.adaptive.rememberHigFoldState

/**
 * [rememberDisplayFold]의 iOS 구현체. 호스트 앱이 등록한 teddcmphig 폴드 브리지(iOS 27.1 이상의
 * `UIHingeInteraction`·`reservedRegions`)가 보고하는 [HigFoldState]를 [LocalDensity]로 dp 변환하여
 * [DisplayFold]로 매핑한다.
 *
 * @return 힌지 영역이 보고되지 않는 기기이거나 브리지가 등록되지 않았으면 null. 그렇지 않으면 변환된 [DisplayFold].
 */
@Composable
actual fun rememberDisplayFold(): DisplayFold? {
    val state = rememberHigFoldState()
    val density = LocalDensity.current.density
    return displayFoldFrom(state, density)
}

/**
 * [HigFoldState]를 [DisplayFold]로 변환한다. 콘텐츠가 둘로 나뉘는 division 영역만 폴드 경계로 취하며
 * 분리 폴드로 본다. occlusion 영역은 상태 표시줄 캡슐·카메라처럼 화면 일부를 가리는 시스템 요소라
 * 폴드로 보지 않고, 그 회피는 safe area 인셋의 몫이다. 영역의 높이가 너비 이상이면 수직 폴드로 본다.
 *
 * @param state 윈도우 좌표(px)로 표현된 폴드 상태.
 * @param density px를 dp로 바꾸는 화면 밀도 배율.
 * @return division 영역이 없거나 자세가 [HigPosture.Closed]이면 null. 그렇지 않으면 dp 단위 [DisplayFold].
 */
internal fun displayFoldFrom(state: HigFoldState, density: Float): DisplayFold? {
    if (state.posture == HigPosture.Closed) return null
    val region = state.divisions.firstOrNull() ?: return null
    val isVertical = region.height >= region.width
    return DisplayFold(
        startDp = (if (isVertical) region.left else region.top) / density,
        endDp = (if (isVertical) region.right else region.bottom) / density,
        isVertical = isVertical,
        isSeparating = true,
    )
}
