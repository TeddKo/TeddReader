package com.tedd.teddreader.core.ui

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.ui.graphics.Color

/**
 * [com.tedd.teddreader.core.ui.component.TeddText]와 [com.tedd.teddreader.core.ui.component.TeddIcon]이
 * 명시적 색상이 없을 때 상속하는 콘텐츠 색상 local로, 컨테이너 래퍼가 자신의 서피스에 맞는 글자색을
 * 아래 트리에 전달하는 통로다.
 *
 * 플랫폼 컨테이너가 같은 통로로 색상을 발행해야 하므로 플랫폼마다 가리키는 local이 다르다. Android 는
 * Material 의 시트, 메뉴, 다이얼로그가 `LocalContentColor`로 색상을 발행하므로 그 local 을 그대로
 * 사용하고, iOS 는 HIG 컨테이너가 발행하는 HIG 콘텐츠 색상 local 을 사용하여 Material 컴포넌트 없이도
 * 상속이 끊기지 않게 한다.
 */
internal expect val LocalTeddContentColor: ProvidableCompositionLocal<Color>
