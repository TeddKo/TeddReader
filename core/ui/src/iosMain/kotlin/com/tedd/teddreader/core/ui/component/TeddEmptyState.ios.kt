package com.tedd.teddreader.core.ui.component

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.tedd.cmp.hig.components.status.HigContentUnavailable

/**
 * iOS 구현체: HIG 콘텐츠 없음 화면. 아이콘은 쓰지 않으며 [contentPadding]은 바깥 여백으로 적용한다.
 *
 * @param title 제목.
 * @param modifier 루트에 적용되는 modifier.
 * @param description 제목 아래 보조 설명. null이면 생략된다.
 * @param contentPadding 지정되면 바깥 여백으로 적용된다.
 * @param action 설명 아래에 놓이는 액션 슬롯.
 */
@Composable
actual fun TeddEmptyState(
    title: String,
    modifier: Modifier,
    description: String?,
    contentPadding: PaddingValues?,
    action: (@Composable ColumnScope.() -> Unit)?,
) {
    HigContentUnavailable(
        title = title,
        modifier = if (contentPadding != null) modifier.padding(contentPadding) else modifier,
        description = description,
        actions = action,
    )
}
