package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Android 구현체: [TeddPillChip] 그대로의 알약 칩. */
@Composable
actual fun TeddChip(
    text: String,
    onClick: (() -> Unit)?,
    modifier: Modifier,
    enabled: Boolean,
    selected: Boolean,
    contentPadding: PaddingValues?,
) = TeddPillChip(text, onClick, modifier, enabled, selected, contentPadding)
