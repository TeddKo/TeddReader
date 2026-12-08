package com.tedd.teddreader.feature.reader.impl

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.systemBars
import androidx.compose.runtime.Composable

/**
 * iOS의 해법은 평범하게 visibility를 반영하는 `WindowInsets.systemBars`이다 — 상태 바와 홈 인디케이터가 현재
 * 실제로 보이는 만큼의 영역만 추적하며, Android actual(자체 문서 참고)이 `systemBarsIgnoringVisibility`에게
 * 요구하는 "숨겨져 있어도 바의 크기를 그대로 보고한다"는 동작은 갖지 않는다.
 */
@Composable
internal actual fun readerSystemBarsInsets(): WindowInsets = WindowInsets.systemBars

/**
 * iOS 구현체: safe area 의 좌우 인셋. iPhone Duo 안쪽 화면처럼 상태 표시줄이 끝 가장자리의 세로 열을
 * 차지하는 경우 그 폭만큼 페이지와 컨트롤을 비켜, 상단 바 끝 버튼이 상태 표시줄 밑에 깔리지 않는다.
 */
@Composable
internal actual fun readerHorizontalSafeInsets(): WindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal)
