package com.tedd.teddreader.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * 그려지는 크기를 건드리지 않고 상호작용 노드가 터치 하한까지 레이아웃 공간을 확보하게 하는 플랫폼 분기점.
 *
 * 탭 가능한 칩처럼 시각적으로는 작아야 하지만 손가락이 닿을 영역은 하한 이상이어야 하는 요소가 사용한다.
 * Android 는 Material 의 최소 상호작용 크기 규칙을, iOS 는 같은 하한을 앱의 터치 타깃 토큰으로
 * 적용하는 HIG 터치 타깃 규칙을 따른다.
 *
 * @receiver 터치 하한을 확보할 상호작용 노드의 modifier 체인.
 * @return 측정 크기가 하한에 못 미치면 하한까지 키우고 내용을 가운데 두는 modifier.
 */
@Composable
internal expect fun Modifier.teddMinimumInteractiveSize(): Modifier
