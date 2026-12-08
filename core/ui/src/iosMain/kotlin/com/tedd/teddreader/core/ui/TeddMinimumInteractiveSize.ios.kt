package com.tedd.teddreader.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.designsystem.teddReaderSpacing
import io.tedd.cmp.hig.components.foundation.higTouchTarget

/** iOS 에서는 HIG 터치 타깃 규칙에 앱의 터치 타깃 토큰을 하한으로 넘겨 두 플랫폼의 하한을 같게 유지한다. */
@Composable
internal actual fun Modifier.teddMinimumInteractiveSize(): Modifier = higTouchTarget(teddReaderSpacing().touchTarget)
