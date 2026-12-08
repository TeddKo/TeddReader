package com.tedd.teddreader.core.ui.extension

import androidx.compose.foundation.Indication
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import com.tedd.teddreader.core.designsystem.teddReaderColors

/** Android 에서는 앱 토큰의 리플 색상으로 Material 리플을 그린다. */
@Composable
internal actual fun teddPressIndication(): Indication = ripple(color = teddReaderColors().ripple)
