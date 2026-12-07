package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable

/**
 * [TeddSwitchRow]가 행의 끝에 그리는 스위치 그림.
 *
 * 접근성 동작과 행 전체 탭은 행이 [com.tedd.teddreader.core.ui.extension.teddToggleable]로 소유한다.
 * Android 는 앱 토큰으로 색을 고정한 Material 스위치를 상태 표시 전용으로 그리며 [onCheckedChange]를
 * 쓰지 않는다. iOS 는 HIG 토글이 썸 드래그 전환을 직접 처리해야 하므로 [onCheckedChange]를 그대로
 * 연결하고, 토글의 자체 시맨틱은 비워 행과 하나의 접근성 요소로 유지한다.
 *
 * @param checked 스위치가 켜져 있는지 여부.
 * @param enabled 스위치가 활성 상태로 그려지는지 여부.
 * @param onCheckedChange iOS 에서 스위치 탭 또는 썸 드래그가 새 상태를 확정할 때 호출된다. Android 에서는 무시된다.
 */
@Composable
internal expect fun TeddSwitchControl(checked: Boolean, enabled: Boolean, onCheckedChange: (Boolean) -> Unit)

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
