package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Android 구현체: [TeddClickableIconButton] 그대로의 원형 리플 아이콘 탭 타깃. 연타 차단이 없어 [allowRapidTaps]와 무관. */
@Composable
actual fun TeddIconButton(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    contentDescription: String?,
    allowRapidTaps: Boolean,
    content: @Composable () -> Unit,
) = TeddClickableIconButton(onClick, modifier, enabled, contentDescription, content)
