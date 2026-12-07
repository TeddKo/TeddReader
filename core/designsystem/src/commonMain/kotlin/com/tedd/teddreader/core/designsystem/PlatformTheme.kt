package com.tedd.teddreader.core.designsystem

import androidx.compose.runtime.Composable

/**
 * 플랫폼 고유 테마 루트를 [TeddReaderTheme] 바깥에 한 겹 설치하는 플랫폼 분기점입니다.
 *
 * 앱 고유 토큰과 Material 테마는 두 플랫폼이 동일하게 [TeddReaderTheme]에서 제공하므로, 플랫폼마다
 * 달라지는 부분만 이 선언이 맡습니다. Android 는 추가 테마 없이 콘텐츠를 그대로 통과시키고, iOS 는
 * HIG 컴포넌트가 올바른 색·활자·글래스 환경을 읽도록 HIG 테마 루트로 감쌉니다.
 *
 * @param darkTheme 앱 크롬이 다크 모드인지 여부이며 [TeddReaderTheme]의 결정과 동일한 값을 전달합니다.
 * @param content 플랫폼 테마 아래에서 컴포지션할 콘텐츠입니다.
 */
@Composable
internal expect fun PlatformTheme(darkTheme: Boolean, content: @Composable () -> Unit)
