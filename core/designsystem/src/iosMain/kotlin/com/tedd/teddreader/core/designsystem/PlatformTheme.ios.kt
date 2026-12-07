package com.tedd.teddreader.core.designsystem

import androidx.compose.runtime.Composable
import io.tedd.cmp.hig.components.foundation.HigTheme

/**
 * iOS 에서 [content]를 HIG 테마 루트로 감싸 HIG 컴포넌트가 시스템 팔레트와 글래스 환경을 읽게 합니다.
 *
 * 앱 고유 색상은 [TeddReaderTheme]이 안쪽에서 그대로 제공하므로 HIG 팔레트는 HIG 컴포넌트에만
 * 영향을 줍니다. 시스템 설정 대신 앱의 다크 모드 결정을 따르도록 [darkTheme]을 명시적으로 넘깁니다.
 * 리더 핀치 확대가 두 번째 포인터를 받아야 하므로 HIG 테마의 창 전체 멀티터치 차단은 끕니다.
 *
 * @param darkTheme 앱 크롬이 다크 모드인지 여부입니다.
 * @param content HIG 테마 아래에서 컴포지션할 콘텐츠입니다.
 */
@Composable
internal actual fun PlatformTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    HigTheme(darkTheme = darkTheme, blockMultiTouch = false, content = content)
}
