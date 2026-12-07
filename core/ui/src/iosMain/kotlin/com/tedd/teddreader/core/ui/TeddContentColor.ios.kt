package com.tedd.teddreader.core.ui

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.ui.graphics.Color
import io.tedd.cmp.hig.components.foundation.LocalHigContentColor

/** iOS 에서는 HIG 컨테이너가 발행하는 [LocalHigContentColor]를 콘텐츠 색상 통로로 사용한다. */
internal actual val LocalTeddContentColor: ProvidableCompositionLocal<Color>
    get() = LocalHigContentColor
