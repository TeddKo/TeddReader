package com.tedd.teddreader.core.designsystem

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import io.tedd.cmp.hig.components.foundation.HigTheme
import io.tedd.cmp.hig.components.foundation.LocalHigContentColor
import io.tedd.cmp.hig.tokens.color.DynamicColor

/**
 * iOS 에서 [content]를 HIG 테마 루트로 감싸 HIG 컴포넌트가 시스템 팔레트와 글래스 환경을 읽게 합니다.
 *
 * 앱 고유 색상은 [TeddReaderTheme]이 안쪽에서 그대로 제공하므로 HIG 팔레트는 HIG 컴포넌트에만
 * 영향을 줍니다. 시스템 설정 대신 앱의 다크 모드 결정을 따르도록 [darkTheme]을 명시적으로 넘깁니다.
 * 리더 핀치 확대가 두 번째 포인터를 받아야 하므로 HIG 테마의 창 전체 멀티터치 차단은 끕니다.
 *
 * HIG 콘텐츠 색상은 앱 배경의 글자색으로 다시 발행합니다. 화면 프레임 밖에 놓이는 텍스트와 아이콘이
 * 읽는 이 색상이 HIG 의 시스템 라벨 색이 아니라 앱 팔레트의 글자색을 따라야 하며, 각 컨테이너는 자신의
 * 콘텐츠 색상으로 계속 재정의합니다.
 *
 * HIG 강조색은 앱 브랜드 기본색으로 지정합니다. 라디오·체크박스·분할 컨트롤 등 강조색을 읽는 HIG
 * 컴포넌트가 시스템 파란색이 아니라 Android 와 같은 브랜드 색으로 선택 상태를 그립니다.
 *
 * @param darkTheme 앱 크롬이 다크 모드인지 여부입니다.
 * @param content HIG 테마 아래에서 컴포지션할 콘텐츠입니다.
 */
@Composable
internal actual fun PlatformTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    val appColors = if (darkTheme) DarkTeddReaderColors else LightTeddReaderColors

    val accent = DynamicColor(light = LightTeddReaderColors.primary, dark = DarkTeddReaderColors.primary)

    HigTheme(darkTheme = darkTheme, accent = accent, blockMultiTouch = false) {
        CompositionLocalProvider(LocalHigContentColor provides appColors.onBackground, content = content)
    }
}
