package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.tedd.teddreader.core.ui.icon.TeddIcons

/** Android 구현체: [TeddIconButton] 안의 뒤로 가기 아이콘. */
@Composable
actual fun TeddBackButton(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier,
) {
    TeddIconButton(onClick = onClick, contentDescription = contentDescription, modifier = modifier) {
        TeddIcon(imageVector = TeddIcons.Back, contentDescription = null)
    }
}

/** Android 구현체: [TeddIconButton] 안에 [action]에 대응하는 아이콘을 [tint] 색으로 그린다. */
@Composable
actual fun TeddBarActionButton(
    action: TeddBarAction,
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier,
    tint: Color,
) {
    TeddIconButton(onClick = onClick, contentDescription = contentDescription, modifier = modifier) {
        TeddIcon(
            imageVector = when (action) {
                TeddBarAction.Bookmark -> TeddIcons.BookmarkOutline
                TeddBarAction.BookmarkFilled -> TeddIcons.BookmarkFilled
                TeddBarAction.More -> TeddIcons.MoreVert
                TeddBarAction.Delete -> TeddIcons.Delete
            },
            contentDescription = null,
            tint = tint,
        )
    }
}
