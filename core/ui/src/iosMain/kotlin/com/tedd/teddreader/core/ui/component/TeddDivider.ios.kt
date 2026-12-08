package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import io.tedd.cmp.hig.components.foundation.HigDivider

/**
 * iOS 구현체: HIG 구분선. 두께와 색상은 HIG 가 헤어라인과 구분선 색상으로 고정하므로 [thickness]와
 * [color]는 반영하지 않는다.
 *
 * @param modifier 구분선에 적용되는 modifier.
 * @param thickness 호출부 시그니처 유지를 위한 값이며 반영하지 않는다.
 * @param color 호출부 시그니처 유지를 위한 값이며 반영하지 않는다.
 */
@Composable
actual fun TeddDivider(
    modifier: Modifier,
    thickness: Dp,
    color: Color,
) {
    HigDivider(modifier = modifier)
}
