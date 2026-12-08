package com.tedd.teddreader.core.ui.extension

import androidx.compose.foundation.Indication
import androidx.compose.runtime.Composable

/**
 * [teddClickable], [teddToggleable], [teddSelectable]이 눌림을 표시하는 indication을 플랫폼마다 다르게
 * 제공하는 분기점.
 *
 * Android 는 앱 토큰의 리플 색상으로 물결 효과를 그리고, iOS 는 물결 대신 눌린 동안 노드 경계 안에
 * 회색 면을 까는 HIG 눌림 표시를 사용한다. 두 경우 모두 호출부가 먼저 모양으로 클립한 뒤 이
 * indication을 붙이므로 표시는 눈에 보이는 모양 안에 머문다.
 *
 * @return 상호작용 modifier 에 넘길 눌림 indication.
 */
@Composable
internal expect fun teddPressIndication(): Indication
