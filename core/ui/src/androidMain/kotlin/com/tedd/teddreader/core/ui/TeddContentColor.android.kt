package com.tedd.teddreader.core.ui

import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.ui.graphics.Color

/** Android 에서는 Material 컨테이너가 발행하는 `LocalContentColor`를 그대로 콘텐츠 색상 통로로 사용한다. */
internal actual val LocalTeddContentColor: ProvidableCompositionLocal<Color>
    get() = LocalContentColor
