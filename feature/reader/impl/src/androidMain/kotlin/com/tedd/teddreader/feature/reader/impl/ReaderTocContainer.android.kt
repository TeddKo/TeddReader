package com.tedd.teddreader.feature.reader.impl

import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.tedd.teddreader.core.ui.component.TeddText

/**
 * Android 구현체: Material 모달 드로어로 목차를 보여준다. 드로어의 스와이프·뒤로 가기·포커스 처리는
 * 플랫폼에 맡기고, [open]이 켜지면 드로어를 열고 꺼지면 닫는다. 사용자가 한 번 열린 드로어를 직접
 * 닫은 경우(열림 확인 후 닫힘 관측)에만 [onDismiss]를 호출해, 열리는 도중의 일시적 Closed 상태가 닫기
 * 요청으로 오인되지 않게 한다. 드로어 제스처는 목차가 열려 있는 동안에만 켠다.
 *
 * @param open 목차를 보여줄지 여부.
 * @param onDismiss 사용자가 드로어를 직접 닫았을 때 호출된다.
 * @param tocContent 드로어 시트 안에 그릴 목차 본문.
 * @param sidebar iOS 전용 목차 모델이며 이 구현체는 쓰지 않는다.
 * @param content 드로어 뒤에 깔리는 리더 콘텐츠.
 */
@Composable
internal actual fun ReaderTocContainer(
    open: Boolean,
    onDismiss: () -> Unit,
    tocContent: @Composable () -> Unit,
    sidebar: ReaderTocSidebarModel,
    content: @Composable () -> Unit,
) {
    val tocDrawerState = rememberDrawerState(DrawerValue.Closed)
    var tocDrawerSeenOpen by remember { mutableStateOf(false) }
    LaunchedEffect(open) {
        if (open) {
            tocDrawerState.open()
        } else {
            tocDrawerSeenOpen = false
            if (tocDrawerState.isOpen) tocDrawerState.close()
        }
    }
    LaunchedEffect(tocDrawerState.currentValue, open) {
        if (open) {
            if (tocDrawerState.currentValue == DrawerValue.Open) {
                tocDrawerSeenOpen = true
            } else if (tocDrawerSeenOpen && tocDrawerState.currentValue == DrawerValue.Closed) {
                tocDrawerSeenOpen = false
                onDismiss()
            }
        }
    }
    ModalNavigationDrawer(
        drawerState = tocDrawerState,
        gesturesEnabled = open,
        drawerContent = {
            if (open) {
                ModalDrawerSheet {
                    tocContent()
                }
            }
        },
        content = content,
    )
}

/**
 * Android 구현체: Material [NavigationDrawerItem]으로 목차 항목을 그린다.
 *
 * @param title 항목에 표시할 제목.
 * @param onClick 항목이 탭되면 호출된다.
 * @param modifier 항목 행에 적용되는 modifier.
 */
@Composable
internal actual fun ReaderTocEntry(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier,
) {
    NavigationDrawerItem(
        label = { TeddText(text = title) },
        selected = false,
        modifier = modifier,
        onClick = onClick,
    )
}
