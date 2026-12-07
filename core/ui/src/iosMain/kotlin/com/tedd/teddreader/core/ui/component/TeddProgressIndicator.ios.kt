package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderColors
import io.tedd.cmp.hig.components.status.HigActivityIndicator
import io.tedd.cmp.hig.components.status.HigActivitySize
import io.tedd.cmp.hig.components.status.HigProgressBar

/**
 * iOS 구현체: HIG 진행 막대. 채움 색은 앱의 primary 를 따르고 막대 두께와 값 보간은 HIG 가 정한다.
 *
 * @param progress 0에서 1 사이의 진행 정도.
 * @param modifier [HigProgressBar]에 적용되는 modifier.
 */
@Composable
internal actual fun TeddLinearProgress(progress: Float, modifier: Modifier) {
    HigProgressBar(progress = progress, modifier = modifier, color = teddReaderColors().primary)
}

/** iOS 구현체: 큰 크기의 HIG 활동 표시기. */
@Composable
internal actual fun TeddActivityIndicator() {
    HigActivityIndicator(size = HigActivitySize.Large)
}
