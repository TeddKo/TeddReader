package com.tedd.teddreader.core.ui.extension

import androidx.compose.foundation.Indication
import androidx.compose.runtime.Composable
import io.tedd.cmp.hig.components.foundation.HigPressIndication

/** iOS 에서는 HIG 눌림 표시를 그대로 사용한다. */
@Composable
internal actual fun teddPressIndication(): Indication = HigPressIndication
