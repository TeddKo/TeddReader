package com.tedd.teddreader.core.ui

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.ui.graphics.Color
import io.tedd.cmp.hig.components.foundation.LocalHigContentColor

/**
 * iOS 에서는 HIG 컨테이너가 발행하는 [LocalHigContentColor]를 콘텐츠 색상 통로로 사용한다.
 *
 * 이 로컬은 라이브러리가 소유한 정적 로컬이라 앱이 [androidx.compose.runtime.compositionLocalOf]로 바꿀 수
 * 없다. 값이 런타임에 바뀌어도(다크 모드 전환) 정적 로컬은 제공자 아래 전체를 다시 컴포지션하는데, 테마
 * 전환은 어차피 화면 전체가 다시 그려지는 드문 사건이라 이 비용을 받아들인다.
 */
internal actual val LocalTeddContentColor: ProvidableCompositionLocal<Color>
    get() = LocalHigContentColor
