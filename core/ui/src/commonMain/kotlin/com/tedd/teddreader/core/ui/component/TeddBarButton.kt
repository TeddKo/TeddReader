package com.tedd.teddreader.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

/** [TeddBarActionButton]이 그릴 수 있는 상단 바 액션 아이콘의 종류. */
enum class TeddBarAction {
    Bookmark,
    BookmarkFilled,
    More,
    Delete,
}

/**
 * 상단 바의 뒤로 가기 버튼으로, Android 에서는 [TeddIconButton] 위의 뒤로 가기 아이콘이고 iOS 에서는 HIG
 * 내비게이션 바의 글래스 뒤로 가기 버튼이다.
 *
 * @param onClick 탭했을 때 호출된다.
 * @param contentDescription 접근성 설명.
 * @param modifier 버튼에 적용되는 modifier.
 */
@Composable
expect fun TeddBackButton(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
)

/**
 * 상단 바의 액션 아이콘 버튼으로, Android 에서는 [TeddIconButton] 이고 iOS 에서는 HIG 내비게이션 바 그룹 안의
 * 아이콘 버튼이다.
 *
 * @param action 그릴 아이콘의 종류.
 * @param onClick 탭했을 때 호출된다.
 * @param contentDescription 접근성 설명.
 * @param modifier 버튼에 적용되는 modifier.
 * @param tint Android 아이콘의 색. iOS 는 HIG 가 색을 정하므로 사용하지 않는다.
 */
@Composable
expect fun TeddBarActionButton(
    action: TeddBarAction,
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
    tint: Color = Color.Unspecified,
)
