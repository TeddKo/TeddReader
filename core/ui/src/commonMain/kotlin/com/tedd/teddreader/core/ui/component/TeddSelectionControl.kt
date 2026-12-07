package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable

/**
 * [TeddSwitchRow]가 행의 끝에 그리는 스위치 그림으로, 상태 표시 전용이다.
 *
 * 탭과 접근성 동작은 행 전체가 [com.tedd.teddreader.core.ui.extension.teddToggleable]로 소유하므로
 * 이 컨트롤은 입력을 받지 않고 [checked]와 [enabled]만 그린다. 그리는 방식만 플랫폼마다 달라
 * Android 는 앱 토큰으로 색을 고정한 Material 스위치를, iOS 는 HIG 토글을 사용한다.
 *
 * @param checked 스위치가 켜져 있는지 여부.
 * @param enabled 스위치가 활성 상태로 그려지는지 여부.
 */
@Composable
internal expect fun TeddSwitchControl(checked: Boolean, enabled: Boolean)

/**
 * [TeddCheckboxRow]가 행의 끝에 그리는 체크박스 그림으로, 상태 표시 전용이다.
 *
 * 입력은 행 전체가 소유하며 이 컨트롤은 [checked]와 [enabled]만 그린다. Android 는 앱 토큰으로 색을
 * 고정한 Material 체크박스를, iOS 는 HIG 원형 체크박스를 사용한다.
 *
 * @param checked 체크박스가 선택되어 있는지 여부.
 * @param enabled 체크박스가 활성 상태로 그려지는지 여부.
 */
@Composable
internal expect fun TeddCheckboxControl(checked: Boolean, enabled: Boolean)

/**
 * [TeddRadioRow]가 행의 끝에 그리는 라디오 버튼 그림으로, 상태 표시 전용이다.
 *
 * 입력은 행 전체가 소유하며 이 컨트롤은 [selected]와 [enabled]만 그린다. Android 는 앱 토큰으로 색을
 * 고정한 Material 라디오 버튼을, iOS 는 HIG 라디오 버튼을 사용한다.
 *
 * @param selected 라디오 버튼이 선택되어 있는지 여부.
 * @param enabled 라디오 버튼이 활성 상태로 그려지는지 여부.
 */
@Composable
internal expect fun TeddRadioControl(selected: Boolean, enabled: Boolean)
