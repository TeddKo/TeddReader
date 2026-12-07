package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import io.tedd.cmp.hig.components.action.HigBackButton
import io.tedd.cmp.hig.components.navigation.HigNavBarButton
import io.tedd.cmp.hig.icons.HigIcons

/** iOS 구현체: HIG 내비게이션 바의 글래스 뒤로 가기 버튼. */
@Composable
actual fun TeddBackButton(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier,
) {
    HigBackButton(onClick = onClick, modifier = modifier, contentDescription = contentDescription)
}

/** iOS 구현체: HIG 내비게이션 바 그룹 안의 아이콘 버튼으로, 색은 HIG 가 정하므로 [tint]를 사용하지 않는다. */
@Composable
actual fun TeddBarActionButton(
    action: TeddBarAction,
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier,
    tint: Color,
) {
    HigNavBarButton(
        icon = when (action) {
            TeddBarAction.Bookmark -> HigIcons.Bookmark
            TeddBarAction.BookmarkFilled -> HigIcons.BookmarkFilled
            TeddBarAction.More -> HigIcons.More
            TeddBarAction.Delete -> HigIcons.Delete
        },
        contentDescription = contentDescription,
        onClick = onClick,
        modifier = modifier,
    )
}
